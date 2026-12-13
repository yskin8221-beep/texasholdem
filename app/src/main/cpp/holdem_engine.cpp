#include <jni.h>
#include <algorithm>
#include <chrono>
#include <cmath>
#include <cstdint>
#include <mutex>
#include <vector>

namespace {

int STRAIGHT_LUT[8192];
std::once_flag LUT_INIT_FLAG;

void init_luts() {
    std::call_once(LUT_INIT_FLAG, []() {
        for (int mask = 0; mask < 8192; ++mask) {
            int found = -1;
            for (int r = 12; r >= 4; --r) {
                int w = 0x1F << (r - 4);
                if ((mask & w) == w) {
                    found = r;
                    break;
                }
            }
            if (found == -1 && (mask & 0x100F) == 0x100F) {
                found = 3; // Wheel A-2-3-4-5
            }
            STRAIGHT_LUT[mask] = found;
        }
    });
}

inline int top_n_mask_score(int mask, int n) {
    int score = 0;
    int picked = 0;
    for (int r = 12; r >= 0; --r) {
        if (mask & (1 << r)) {
            score = (score << 4) | r;
            if (++picked == n) break;
        }
    }
    return score;
}

inline int evaluate_cards_fast(const int* cards, int count) {
    uint8_t rank_counts[13] = {0};
    uint8_t suit_counts[4] = {0};
    uint16_t suit_masks[4] = {0};
    uint16_t all_mask = 0;

    for (int i = 0; i < count; ++i) {
        int c = cards[i];
        int r = c >> 2;
        int s = c & 3;
        rank_counts[r]++;
        suit_counts[s]++;
        suit_masks[s] |= static_cast<uint16_t>(1u << r);
        all_mask |= static_cast<uint16_t>(1u << r);
    }

    int flush_suit = -1;
    for (int s = 0; s < 4; ++s) {
        if (suit_counts[s] >= 5) {
            flush_suit = s;
            break;
        }
    }

    if (flush_suit != -1) {
        int sf_high = STRAIGHT_LUT[suit_masks[flush_suit]];
        if (sf_high != -1) {
            return (8 << 20) | sf_high;
        }
    }

    int quad = -1, trips1 = -1, trips2 = -1, pair1 = -1, pair2 = -1;
    for (int r = 12; r >= 0; --r) {
        uint8_t cnt = rank_counts[r];
        if (cnt == 4) {
            if (quad == -1) quad = r;
        } else if (cnt == 3) {
            if (trips1 == -1) trips1 = r;
            else if (trips2 == -1) trips2 = r;
        } else if (cnt == 2) {
            if (pair1 == -1) pair1 = r;
            else if (pair2 == -1) pair2 = r;
        }
    }

    if (quad != -1) {
        int kicker = 0;
        for (int r = 12; r >= 0; --r) {
            if (r != quad && rank_counts[r] >= 1) {
                kicker = r;
                break;
            }
        }
        return (7 << 20) | (quad << 4) | kicker;
    }

    if (trips1 != -1 && (trips2 != -1 || pair1 != -1)) {
        int fh_pair = std::max(trips2, pair1);
        return (6 << 20) | (trips1 << 4) | fh_pair;
    }

    if (flush_suit != -1) {
        return (5 << 20) | top_n_mask_score(suit_masks[flush_suit], 5);
    }

    int st_high = STRAIGHT_LUT[all_mask];
    if (st_high != -1) {
        return (4 << 20) | st_high;
    }

    if (trips1 != -1) {
        int k1 = -1, k2 = -1;
        for (int r = 12; r >= 0; --r) {
            if (r != trips1 && rank_counts[r] >= 1) {
                if (k1 == -1) k1 = r;
                else {
                    k2 = r;
                    break;
                }
            }
        }
        return (3 << 20) | (trips1 << 8) | (k1 << 4) | k2;
    }

    if (pair1 != -1 && pair2 != -1) {
        int kicker = 0;
        for (int r = 12; r >= 0; --r) {
            if (r != pair1 && r != pair2 && rank_counts[r] >= 1) {
                kicker = r;
                break;
            }
        }
        return (2 << 20) | (pair1 << 8) | (pair2 << 4) | kicker;
    }

    if (pair1 != -1) {
        int k1 = -1, k2 = -1, k3 = -1;
        for (int r = 12; r >= 0; --r) {
            if (r != pair1 && rank_counts[r] >= 1) {
                if (k1 == -1) k1 = r;
                else if (k2 == -1) k2 = r;
                else {
                    k3 = r;
                    break;
                }
            }
        }
        return (1 << 20) | (pair1 << 12) | (k1 << 8) | (k2 << 4) | k3;
    }

    return top_n_mask_score(all_mask, 5);
}

inline uint64_t xorshift64star(uint64_t& state) {
    state ^= state >> 12;
    state ^= state << 25;
    state ^= state >> 27;
    return state * 0x2545F4914F6CDD1DULL;
}

inline void regret_match(const double* regret, double* strat, int n_actions) {
    double sum = 0.0;
    for (int a = 0; a < n_actions; ++a) {
        double r = regret[a] > 0.0 ? regret[a] : 0.0;
        strat[a] = r;
        sum += r;
    }
    if (sum > 1e-12) {
        double inv = 1.0 / sum;
        for (int a = 0; a < n_actions; ++a) strat[a] *= inv;
    } else {
        double uni = 1.0 / static_cast<double>(n_actions);
        for (int a = 0; a < n_actions; ++a) strat[a] = uni;
    }
}

} // namespace

extern "C" {

JNIEXPORT jint JNICALL
Java_com_holdemgto_app_engine_HoldemNativeBridge_nativeEvaluate7(
    JNIEnv* env,
    jobject /* thiz */,
    jintArray cards_arr
) {
    init_luts();
    jint buf[7];
    jsize len = env->GetArrayLength(cards_arr);
    if (len < 5 || len > 7) return 0;
    env->GetIntArrayRegion(cards_arr, 0, len, buf);
    return evaluate_cards_fast(buf, len);
}

JNIEXPORT jdoubleArray JNICALL
Java_com_holdemgto_app_engine_HoldemNativeBridge_nativeSimulateEquity(
    JNIEnv* env,
    jobject /* thiz */,
    jintArray hero_combos_arr,
    jintArray villain_combos_arr,
    jintArray board_arr,
    jint trials,
    jlong seed
) {
    init_luts();
    auto t_start = std::chrono::steady_clock::now();

    jsize hero_len = env->GetArrayLength(hero_combos_arr);
    jsize vil_len = env->GetArrayLength(villain_combos_arr);
    jsize board_len = env->GetArrayLength(board_arr);

    std::vector<jint> hero_raw(hero_len);
    std::vector<jint> vil_raw(vil_len);
    std::vector<jint> board_raw(board_len);
    if (hero_len > 0) env->GetIntArrayRegion(hero_combos_arr, 0, hero_len, hero_raw.data());
    if (vil_len > 0) env->GetIntArrayRegion(villain_combos_arr, 0, vil_len, vil_raw.data());
    if (board_len > 0) env->GetIntArrayRegion(board_arr, 0, board_len, board_raw.data());

    uint64_t board_mask = 0ULL;
    for (int i = 0; i < board_len; ++i) {
        board_mask |= (1ULL << board_raw[i]);
    }

    struct Combo { int c1, c2; uint64_t mask; };
    std::vector<Combo> h_combos;
    std::vector<Combo> v_combos;

    for (int i = 0; i + 1 < hero_len; i += 2) {
        uint64_t m = (1ULL << hero_raw[i]) | (1ULL << hero_raw[i + 1]);
        if ((m & board_mask) == 0ULL && hero_raw[i] != hero_raw[i + 1]) {
            h_combos.push_back({hero_raw[i], hero_raw[i + 1], m});
        }
    }
    for (int i = 0; i + 1 < vil_len; i += 2) {
        uint64_t m = (1ULL << vil_raw[i]) | (1ULL << vil_raw[i + 1]);
        if ((m & board_mask) == 0ULL && vil_raw[i] != vil_raw[i + 1]) {
            v_combos.push_back({vil_raw[i], vil_raw[i + 1], m});
        }
    }

    jdouble out[15] = {0.0};
    if (h_combos.empty() || v_combos.empty() || trials <= 0) {
        jdoubleArray res = env->NewDoubleArray(15);
        env->SetDoubleArrayRegion(res, 0, 15, out);
        return res;
    }

    // Prebuild non-colliding pairs when product is small for zero-bias sampling
    std::vector<std::pair<int, int>> valid_pairs;
    const size_t prod = h_combos.size() * v_combos.size();
    bool use_pair_table = (prod <= 40000);
    if (use_pair_table) {
        valid_pairs.reserve(prod);
        for (size_t hi = 0; hi < h_combos.size(); ++hi) {
            for (size_t vi = 0; vi < v_combos.size(); ++vi) {
                if ((h_combos[hi].mask & v_combos[vi].mask) == 0ULL) {
                    valid_pairs.emplace_back(static_cast<int>(hi), static_cast<int>(vi));
                }
            }
        }
        if (valid_pairs.empty()) {
            jdoubleArray res = env->NewDoubleArray(15);
            env->SetDoubleArrayRegion(res, 0, 15, out);
            return res;
        }
    }

    uint64_t rng = seed != 0 ? static_cast<uint64_t>(seed) : 0x9E3779B97F4A7C15ULL;
    int needed_board = 5 - static_cast<int>(board_len);
    int h7[7];
    int v7[7];
    for (int i = 0; i < board_len; ++i) {
        h7[2 + i] = board_raw[i];
        v7[2 + i] = board_raw[i];
    }

    uint64_t wins = 0, ties = 0, losses = 0, valid_trials = 0;
    uint64_t cat_counts[9] = {0};

    for (int t = 0; t < trials; ++t) {
        int hi = 0, vi = 0;
        if (use_pair_table) {
            auto p = valid_pairs[xorshift64star(rng) % valid_pairs.size()];
            hi = p.first;
            vi = p.second;
        } else {
            bool found = false;
            for (int attempt = 0; attempt < 32; ++attempt) {
                hi = static_cast<int>(xorshift64star(rng) % h_combos.size());
                vi = static_cast<int>(xorshift64star(rng) % v_combos.size());
                if ((h_combos[hi].mask & v_combos[vi].mask) == 0ULL) {
                    found = true;
                    break;
                }
            }
            if (!found) continue;
        }

        const Combo& hc = h_combos[hi];
        const Combo& vc = v_combos[vi];
        h7[0] = hc.c1; h7[1] = hc.c2;
        v7[0] = vc.c1; v7[1] = vc.c2;

        uint64_t used = board_mask | hc.mask | vc.mask;
        for (int d = 0; d < needed_board; ++d) {
            int c;
            do {
                c = static_cast<int>(xorshift64star(rng) % 52ULL);
            } while (used & (1ULL << c));
            used |= (1ULL << c);
            int slot = 2 + board_len + d;
            h7[slot] = c;
            v7[slot] = c;
        }

        int hs = evaluate_cards_fast(h7, 7);
        int vs = evaluate_cards_fast(v7, 7);
        int cat = hs >> 20;
        if (cat >= 0 && cat < 9) cat_counts[cat]++;

        if (hs > vs) wins++;
        else if (hs == vs) ties++;
        else losses++;
        valid_trials++;
    }

    auto t_end = std::chrono::steady_clock::now();
    double elapsed_ms = std::chrono::duration<double, std::milli>(t_end - t_start).count();

    if (valid_trials > 0) {
        double tot = static_cast<double>(valid_trials);
        out[0] = (wins / tot) * 100.0;
        out[1] = (ties / tot) * 100.0;
        out[2] = (losses / tot) * 100.0;
        out[3] = ((wins + ties * 0.5) / tot) * 100.0;
        out[4] = tot;
        out[5] = elapsed_ms;
        for (int c = 0; c < 9; ++c) {
            out[6 + c] = (cat_counts[c] / tot) * 100.0;
        }
    }

    jdoubleArray res = env->NewDoubleArray(15);
    env->SetDoubleArrayRegion(res, 0, 15, out);
    return res;
}

/**
 * Vectorized River CFR+ Solver (Heads-Up OOP vs IP, 1 bet size + optional raise):
 * Returns double[]:
 *   [0] elapsedMs
 *   [1] oopRangeEv (in BB)
 *   [2] ipRangeEv (in BB)
 *   [3] nOop
 *   [4] nIp
 *   Followed by nOop * 3 doubles: (checkFreq, betFreq, oopEv)
 *   Followed by nIp * 6 doubles: (vsCheck_CheckFreq, vsCheck_BetFreq, vsBet_FoldFreq, vsBet_CallFreq, vsBet_RaiseFreq, ipEv)
 */
JNIEXPORT jdoubleArray JNICALL
Java_com_holdemgto_app_engine_HoldemNativeBridge_nativeSolveRiverCfr(
    JNIEnv* env,
    jobject /* thiz */,
    jintArray board_arr,
    jintArray oop_combos_arr,
    jintArray ip_combos_arr,
    jdouble pot_size,
    jdouble effective_stack,
    jdouble bet_fraction,
    jint iterations
) {
    init_luts();
    auto t_start = std::chrono::steady_clock::now();

    jint board[5];
    if (env->GetArrayLength(board_arr) != 5) {
        jdoubleArray empty = env->NewDoubleArray(5);
        return empty;
    }
    env->GetIntArrayRegion(board_arr, 0, 5, board);
    uint64_t board_mask = 0ULL;
    for (int i = 0; i < 5; ++i) board_mask |= (1ULL << board[i]);

    jsize oop_len = env->GetArrayLength(oop_combos_arr);
    jsize ip_len = env->GetArrayLength(ip_combos_arr);
    std::vector<jint> oop_raw(oop_len), ip_raw(ip_len);
    if (oop_len > 0) env->GetIntArrayRegion(oop_combos_arr, 0, oop_len, oop_raw.data());
    if (ip_len > 0) env->GetIntArrayRegion(ip_combos_arr, 0, ip_len, ip_raw.data());

    struct HandInfo { int c1, c2; uint64_t mask; int strength; };
    std::vector<HandInfo> oop, ip;
    int seven[7];
    for (int i = 0; i < 5; ++i) seven[2 + i] = board[i];

    for (int i = 0; i + 1 < oop_len; i += 2) {
        uint64_t m = (1ULL << oop_raw[i]) | (1ULL << oop_raw[i + 1]);
        if ((m & board_mask) == 0ULL && oop_raw[i] != oop_raw[i + 1]) {
            seven[0] = oop_raw[i]; seven[1] = oop_raw[i + 1];
            oop.push_back({oop_raw[i], oop_raw[i + 1], m, evaluate_cards_fast(seven, 7)});
        }
    }
    for (int i = 0; i + 1 < ip_len; i += 2) {
        uint64_t m = (1ULL << ip_raw[i]) | (1ULL << ip_raw[i + 1]);
        if ((m & board_mask) == 0ULL && ip_raw[i] != ip_raw[i + 1]) {
            seven[0] = ip_raw[i]; seven[1] = ip_raw[i + 1];
            ip.push_back({ip_raw[i], ip_raw[i + 1], m, evaluate_cards_fast(seven, 7)});
        }
    }

    const int n_oop = static_cast<int>(oop.size());
    const int n_ip = static_cast<int>(ip.size());
    if (n_oop == 0 || n_ip == 0) {
        jdouble header[5] = {0.0, 0.0, 0.0, 0.0, 0.0};
        jdoubleArray res = env->NewDoubleArray(5);
        env->SetDoubleArrayRegion(res, 0, 5, header);
        return res;
    }

    // Build compatibility and showdown outcome matrix (+0.5 win, 0 tie, -0.5 lose relative to pot/2)
    // Using zero-sum payoffs from OOP's perspective relative to pot split:
    // Actually let's use exact chip payoff relative to initial pot P (0 = fold at root, P = win whole pot):
    // Terminal showdown for total investment X each:
    //   OOP wins -> +P + X? Wait: in a symmetric pot P (each put P/2 before river):
    //   If we measure River EV (chips won from the river pot P + opponent's river bets):
    //   - Showdown after both invest b: OOP gets (P + 2b) if win, (P/2 + b) if tie, 0 if lose; minus b invested =
    //       win: P + b, tie: P/2, lose: -b.
    //   - OOP folds after investing b_oop vs IP bet b_ip: OOP gets -b_oop, IP gets P + b_oop.
    //   - IP folds after investing b_ip vs OOP bet b_oop: OOP gets P + b_ip, IP gets -b_ip.
    // Note: oopEv + ipEv = P always (constant-sum game)!
    const double P = pot_size;
    const double B = std::min(effective_stack, std::max(1.0, P * bet_fraction));
    const double R = std::min(effective_stack, B * 2.5);
    const bool allow_raise = (R > B * 1.15);
    const int n_vs_bet = allow_raise ? 3 : 2; // 0: Fold, 1: Call, 2: Raise

    std::vector<std::vector<int>> oop_valid(n_oop), ip_valid(n_ip);
    std::vector<int8_t> cmp_mat(n_oop * n_ip, 0);
    int total_pairs = 0;
    for (int i = 0; i < n_oop; ++i) {
        for (int j = 0; j < n_ip; ++j) {
            if ((oop[i].mask & ip[j].mask) == 0ULL) {
                oop_valid[i].push_back(j);
                ip_valid[j].push_back(i);
                int8_t w = (oop[i].strength > ip[j].strength) ? 1 : (oop[i].strength < ip[j].strength ? -1 : 0);
                cmp_mat[i * n_ip + j] = w;
                total_pairs++;
            }
        }
    }

    if (total_pairs == 0) {
        jdouble header[5] = {0.0, 0.0, 0.0, 0.0, 0.0};
        jdoubleArray res = env->NewDoubleArray(5);
        env->SetDoubleArrayRegion(res, 0, 5, header);
        return res;
    }

    // Regrets and cumulative strategy sums
    // OOP Node 0 (Root: Check, Bet) -> size 2 * n_oop
    // OOP Node 3 (vs IP Bet: Fold, Call, Raise) -> size 3 * n_oop
    // OOP Node 4 (vs IP Raise after OOP Bet: Fold, Call) -> size 2 * n_oop
    // IP Node 1 (vs OOP Check: Check, Bet) -> size 2 * n_ip
    // IP Node 2 (vs OOP Bet: Fold, Call, Raise) -> size 3 * n_ip
    // IP Node 5 (vs OOP Check-Raise: Fold, Call) -> size 2 * n_ip
    std::vector<double> r_oop0(n_oop * 2, 0.0), s_oop0(n_oop * 2, 0.0);
    std::vector<double> r_oop3(n_oop * 3, 0.0), s_oop3(n_oop * 3, 0.0);
    std::vector<double> r_oop4(n_oop * 2, 0.0), s_oop4(n_oop * 2, 0.0);

    std::vector<double> r_ip1(n_ip * 2, 0.0), s_ip1(n_ip * 2, 0.0);
    std::vector<double> r_ip2(n_ip * 3, 0.0), s_ip2(n_ip * 3, 0.0);
    std::vector<double> r_ip5(n_ip * 2, 0.0), s_ip5(n_ip * 2, 0.0);

    // Current strategies
    std::vector<double> st_oop0(n_oop * 2), st_oop3(n_oop * 3), st_oop4(n_oop * 2);
    std::vector<double> st_ip1(n_ip * 2), st_ip2(n_ip * 3), st_ip5(n_ip * 2);

    const double inv_pairs = 1.0 / static_cast<double>(total_pairs);
    const int iters = std::max(100, iterations);

    for (int t = 1; t <= iters; ++t) {
        double weight = static_cast<double>(t);

        // Compute strategies for all infosets
        for (int i = 0; i < n_oop; ++i) {
            regret_match(&r_oop0[i * 2], &st_oop0[i * 2], 2);
            regret_match(&r_oop3[i * 3], &st_oop3[i * 3], n_vs_bet);
            regret_match(&r_oop4[i * 2], &st_oop4[i * 2], 2);
        }
        for (int j = 0; j < n_ip; ++j) {
            regret_match(&r_ip1[j * 2], &st_ip1[j * 2], 2);
            regret_match(&r_ip2[j * 3], &st_ip2[j * 3], n_vs_bet);
            regret_match(&r_ip5[j * 2], &st_ip5[j * 2], 2);
        }

        // 1) Update OOP regrets (against current IP strategy)
        for (int i = 0; i < n_oop; ++i) {
            double ev_check = 0.0, ev_bet = 0.0;
            double ev_n3_fold = 0.0, ev_n3_call = 0.0, ev_n3_raise = 0.0;
            double reach_n3 = 0.0;
            double ev_n4_fold = 0.0, ev_n4_call = 0.0;
            double reach_n4 = 0.0;

            for (int j : oop_valid[i]) {
                int8_t cmp = cmp_mat[i * n_ip + j];
                double sd_0 = (cmp > 0) ? P : (cmp == 0 ? 0.5 * P : 0.0);
                double sd_B = (cmp > 0) ? (P + B) : (cmp == 0 ? 0.5 * P : -B);
                double sd_R = (cmp > 0) ? (P + R) : (cmp == 0 ? 0.5 * P : -R);

                // Branch Check -> IP Node 1
                double ip_chk = st_ip1[j * 2 + 0];
                double ip_bet = st_ip1[j * 2 + 1];

                // OOP Node 3 EVs (facing IP Bet B)
                double n3_fold = 0.0;
                double n3_call = sd_B;
                double n3_raise = allow_raise ? (st_ip5[j * 2 + 0] * (P + B) + st_ip5[j * 2 + 1] * sd_R) : sd_B;
                double n3_val = st_oop3[i * 3 + 0] * n3_fold + st_oop3[i * 3 + 1] * n3_call +
                                (allow_raise ? st_oop3[i * 3 + 2] * n3_raise : 0.0);

                ev_check += inv_pairs * (ip_chk * sd_0 + ip_bet * n3_val);
                ev_n3_fold += inv_pairs * ip_bet * n3_fold;
                ev_n3_call += inv_pairs * ip_bet * n3_call;
                ev_n3_raise += inv_pairs * ip_bet * n3_raise;
                reach_n3 += inv_pairs * ip_bet;

                // Branch Bet -> IP Node 2
                double ip2_f = st_ip2[j * 3 + 0];
                double ip2_c = st_ip2[j * 3 + 1];
                double ip2_r = allow_raise ? st_ip2[j * 3 + 2] : 0.0;

                double n4_fold = -B;
                double n4_call = sd_R;
                double n4_val = st_oop4[i * 2 + 0] * n4_fold + st_oop4[i * 2 + 1] * n4_call;

                ev_bet += inv_pairs * (ip2_f * P + ip2_c * sd_B + ip2_r * n4_val);
                ev_n4_fold += inv_pairs * ip2_r * n4_fold;
                ev_n4_call += inv_pairs * ip2_r * n4_call;
                reach_n4 += inv_pairs * ip2_r;
            }

            // Root Node 0 update
            double p0_c = st_oop0[i * 2 + 0], p0_b = st_oop0[i * 2 + 1];
            double v0 = p0_c * ev_check + p0_b * ev_bet;
            r_oop0[i * 2 + 0] = std::max(0.0, r_oop0[i * 2 + 0] + (ev_check - v0));
            r_oop0[i * 2 + 1] = std::max(0.0, r_oop0[i * 2 + 1] + (ev_bet - v0));
            s_oop0[i * 2 + 0] += weight * p0_c;
            s_oop0[i * 2 + 1] += weight * p0_b;

            // Node 3 update (reach OOP = p0_c)
            double v3 = st_oop3[i * 3 + 0] * ev_n3_fold + st_oop3[i * 3 + 1] * ev_n3_call +
                        (allow_raise ? st_oop3[i * 3 + 2] * ev_n3_raise : 0.0);
            r_oop3[i * 3 + 0] = std::max(0.0, r_oop3[i * 3 + 0] + (ev_n3_fold - v3));
            r_oop3[i * 3 + 1] = std::max(0.0, r_oop3[i * 3 + 1] + (ev_n3_call - v3));
            if (allow_raise) {
                r_oop3[i * 3 + 2] = std::max(0.0, r_oop3[i * 3 + 2] + (ev_n3_raise - v3));
                s_oop3[i * 3 + 2] += weight * p0_c * st_oop3[i * 3 + 2];
            }
            s_oop3[i * 3 + 0] += weight * p0_c * st_oop3[i * 3 + 0];
            s_oop3[i * 3 + 1] += weight * p0_c * st_oop3[i * 3 + 1];

            // Node 4 update (reach OOP = p0_b)
            if (allow_raise && reach_n4 > 0.0) {
                double v4 = st_oop4[i * 2 + 0] * ev_n4_fold + st_oop4[i * 2 + 1] * ev_n4_call;
                r_oop4[i * 2 + 0] = std::max(0.0, r_oop4[i * 2 + 0] + (ev_n4_fold - v4));
                r_oop4[i * 2 + 1] = std::max(0.0, r_oop4[i * 2 + 1] + (ev_n4_call - v4));
                s_oop4[i * 2 + 0] += weight * p0_b * st_oop4[i * 2 + 0];
                s_oop4[i * 2 + 1] += weight * p0_b * st_oop4[i * 2 + 1];
            }
        }

        // Refresh OOP strategies for CFR+ alternating update
        for (int i = 0; i < n_oop; ++i) {
            regret_match(&r_oop0[i * 2], &st_oop0[i * 2], 2);
            regret_match(&r_oop3[i * 3], &st_oop3[i * 3], n_vs_bet);
            regret_match(&r_oop4[i * 2], &st_oop4[i * 2], 2);
        }

        // 2) Update IP regrets (against refreshed OOP strategy)
        for (int j = 0; j < n_ip; ++j) {
            double ev1_chk = 0.0, ev1_bet = 0.0, reach1 = 0.0;
            double ev2_f = 0.0, ev2_c = 0.0, ev2_r = 0.0, reach2 = 0.0;
            double ev5_f = 0.0, ev5_c = 0.0, reach5 = 0.0;

            for (int i : ip_valid[j]) {
                int8_t cmp = cmp_mat[i * n_ip + j];
                // From IP's perspective: IP wins if cmp < 0
                double ip_sd_0 = (cmp < 0) ? P : (cmp == 0 ? 0.5 * P : 0.0);
                double ip_sd_B = (cmp < 0) ? (P + B) : (cmp == 0 ? 0.5 * P : -B);
                double ip_sd_R = (cmp < 0) ? (P + R) : (cmp == 0 ? 0.5 * P : -R);

                double oop_chk = st_oop0[i * 2 + 0];
                double oop_bet = st_oop0[i * 2 + 1];

                // Node 1 (facing OOP Check)
                ev1_chk += inv_pairs * oop_chk * ip_sd_0;
                double n5_val = st_ip5[j * 2 + 0] * (-B) + st_ip5[j * 2 + 1] * ip_sd_R;
                double vs_ip_bet = st_oop3[i * 3 + 0] * P + st_oop3[i * 3 + 1] * ip_sd_B +
                                   (allow_raise ? st_oop3[i * 3 + 2] * n5_val : 0.0);
                ev1_bet += inv_pairs * oop_chk * vs_ip_bet;
                reach1 += inv_pairs * oop_chk;

                // Node 5 (facing OOP Check-Raise)
                if (allow_raise) {
                    double r5 = oop_chk * st_oop3[i * 3 + 2];
                    ev5_f += inv_pairs * r5 * (-B);
                    ev5_c += inv_pairs * r5 * ip_sd_R;
                    reach5 += inv_pairs * r5;
                }

                // Node 2 (facing OOP Bet B)
                ev2_f += inv_pairs * oop_bet * 0.0;
                ev2_c += inv_pairs * oop_bet * ip_sd_B;
                if (allow_raise) {
                    double vs_ip_raise = st_oop4[i * 2 + 0] * (P + B) + st_oop4[i * 2 + 1] * ip_sd_R;
                    ev2_r += inv_pairs * oop_bet * vs_ip_raise;
                }
                reach2 += inv_pairs * oop_bet;
            }

            if (reach1 > 0.0) {
                double p1_c = st_ip1[j * 2 + 0], p1_b = st_ip1[j * 2 + 1];
                double v1 = p1_c * ev1_chk + p1_b * ev1_bet;
                r_ip1[j * 2 + 0] = std::max(0.0, r_ip1[j * 2 + 0] + (ev1_chk - v1));
                r_ip1[j * 2 + 1] = std::max(0.0, r_ip1[j * 2 + 1] + (ev1_bet - v1));
                s_ip1[j * 2 + 0] += weight * p1_c;
                s_ip1[j * 2 + 1] += weight * p1_b;
            }

            if (reach2 > 0.0) {
                double p2_f = st_ip2[j * 3 + 0], p2_c = st_ip2[j * 3 + 1], p2_r = allow_raise ? st_ip2[j * 3 + 2] : 0.0;
                double v2 = p2_f * ev2_f + p2_c * ev2_c + p2_r * ev2_r;
                r_ip2[j * 3 + 0] = std::max(0.0, r_ip2[j * 3 + 0] + (ev2_f - v2));
                r_ip2[j * 3 + 1] = std::max(0.0, r_ip2[j * 3 + 1] + (ev2_c - v2));
                s_ip2[j * 3 + 0] += weight * p2_f;
                s_ip2[j * 3 + 1] += weight * p2_c;
                if (allow_raise) {
                    r_ip2[j * 3 + 2] = std::max(0.0, r_ip2[j * 3 + 2] + (ev2_r - v2));
                    s_ip2[j * 3 + 2] += weight * p2_r;
                }
            }

            if (allow_raise && reach5 > 0.0) {
                double p5_f = st_ip5[j * 2 + 0], p5_c = st_ip5[j * 2 + 1];
                double v5 = p5_f * ev5_f + p5_c * ev5_c;
                r_ip5[j * 2 + 0] = std::max(0.0, r_ip5[j * 2 + 0] + (ev5_f - v5));
                r_ip5[j * 2 + 1] = std::max(0.0, r_ip5[j * 2 + 1] + (ev5_c - v5));
                s_ip5[j * 2 + 0] += weight * p5_f;
                s_ip5[j * 2 + 1] += weight * p5_c;
            }
        }
    }

    // Normalize average strategies into st_*
    auto normalize_avg = [](const std::vector<double>& sum_v, std::vector<double>& avg_v, int count, int acts) {
        for (int idx = 0; idx < count; ++idx) {
            double tot = 0.0;
            for (int a = 0; a < acts; ++a) tot += sum_v[idx * acts + a];
            if (tot > 1e-12) {
                for (int a = 0; a < acts; ++a) avg_v[idx * acts + a] = sum_v[idx * acts + a] / tot;
            } else {
                for (int a = 0; a < acts; ++a) avg_v[idx * acts + a] = 1.0 / acts;
            }
        }
    };

    normalize_avg(s_oop0, st_oop0, n_oop, 2);
    normalize_avg(s_oop3, st_oop3, n_oop, n_vs_bet);
    normalize_avg(s_oop4, st_oop4, n_oop, 2);
    normalize_avg(s_ip1, st_ip1, n_ip, 2);
    normalize_avg(s_ip2, st_ip2, n_ip, n_vs_bet);
    normalize_avg(s_ip5, st_ip5, n_ip, 2);

    // Evaluate final combo EVs under average strategy profile
    std::vector<double> oop_ev(n_oop, 0.0), ip_ev(n_ip, 0.0);
    double total_oop_ev = 0.0;

    for (int i = 0; i < n_oop; ++i) {
        if (oop_valid[i].empty()) continue;
        double w_i = 1.0 / static_cast<double>(oop_valid[i].size());
        double combo_ev = 0.0;
        for (int j : oop_valid[i]) {
            int8_t cmp = cmp_mat[i * n_ip + j];
            double sd_0 = (cmp > 0) ? P : (cmp == 0 ? 0.5 * P : 0.0);
            double sd_B = (cmp > 0) ? (P + B) : (cmp == 0 ? 0.5 * P : -B);
            double sd_R = (cmp > 0) ? (P + R) : (cmp == 0 ? 0.5 * P : -R);

            double n5 = st_ip5[j * 2 + 0] * (P + B) + st_ip5[j * 2 + 1] * sd_R;
            double n3 = st_oop3[i * 3 + 0] * 0.0 + st_oop3[i * 3 + 1] * sd_B +
                        (allow_raise ? st_oop3[i * 3 + 2] * n5 : 0.0);
            double br_chk = st_ip1[j * 2 + 0] * sd_0 + st_ip1[j * 2 + 1] * n3;

            double n4 = st_oop4[i * 2 + 0] * (-B) + st_oop4[i * 2 + 1] * sd_R;
            double br_bet = st_ip2[j * 3 + 0] * P + st_ip2[j * 3 + 1] * sd_B +
                            (allow_raise ? st_ip2[j * 3 + 2] * n4 : 0.0);

            double pair_ev = st_oop0[i * 2 + 0] * br_chk + st_oop0[i * 2 + 1] * br_bet;
            combo_ev += w_i * pair_ev;
            ip_ev[j] += (P - pair_ev) / static_cast<double>(ip_valid[j].size());
            total_oop_ev += inv_pairs * pair_ev;
        }
        oop_ev[i] = combo_ev;
    }

    double total_ip_ev = P - total_oop_ev;
    auto t_end = std::chrono::steady_clock::now();
    double elapsed_ms = std::chrono::duration<double, std::milli>(t_end - t_start).count();

    int out_size = 5 + n_oop * 3 + n_ip * 6;
    std::vector<jdouble> out(out_size, 0.0);
    out[0] = elapsed_ms;
    out[1] = total_oop_ev;
    out[2] = total_ip_ev;
    out[3] = static_cast<double>(n_oop);
    out[4] = static_cast<double>(n_ip);

    int ptr = 5;
    for (int i = 0; i < n_oop; ++i) {
        out[ptr++] = st_oop0[i * 2 + 0];
        out[ptr++] = st_oop0[i * 2 + 1];
        out[ptr++] = oop_ev[i];
    }
    for (int j = 0; j < n_ip; ++j) {
        out[ptr++] = st_ip1[j * 2 + 0];
        out[ptr++] = st_ip1[j * 2 + 1];
        out[ptr++] = st_ip2[j * 3 + 0];
        out[ptr++] = st_ip2[j * 3 + 1];
        out[ptr++] = allow_raise ? st_ip2[j * 3 + 2] : 0.0;
        out[ptr++] = ip_ev[j];
    }

    jdoubleArray res = env->NewDoubleArray(out_size);
    env->SetDoubleArrayRegion(res, 0, out_size, out.data());
    return res;
}

} // extern "C"
