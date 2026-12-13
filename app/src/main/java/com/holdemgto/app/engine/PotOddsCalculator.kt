package com.holdemgto.app.engine

import kotlin.math.abs

/**
 * 팟 오즈 계산 (순수 Kotlin — Android/Desktop/JVM 테스트 공통).
 *
 * 기준 정의:
 *  - [potBeforeBet]: 상대 베팅이 들어오기 전 팟 (내가 콜하면 최종 팟은 potBeforeBet + bet + betToCall)
 *  - [betToCall]: 콜해야 하는 금액. 단일 베팅 상황에서는 상대 벳 금액과 동일하다.
 *
 * 필요 에퀴티 = betToCall / (potBeforeBet + betToCall*2) * 100   (콜 후 최종 팟 대비 콜 금액 비율)
 * 팟 오즈 표기(x : 1) = (potBeforeBet + betToCall) / betToCall    (얻는 팟 : 거는 금액)
 * 콜 EV (단순화, 1회 콜 기준) = equity*(potBeforeBet+betToCall) - (1-equity)*betToCall
 * MDF = potBeforeBet / (potBeforeBet + betToCall) * 100
 */
enum class DrawStreet(
    val label: String,
    val cardsToCome: Int,
    /** 이미 본 카드 수 = 내 홀카드 2 + 보드 (플랍 3 / 턴 4) */
    val knownCards: Int
) {
    FLOP("플랍 (2장 남음)", cardsToCome = 2, knownCards = 5),
    TURN("턴 (1장 남음)", cardsToCome = 1, knownCards = 6)
}

enum class PotOddsVerdict(val label: String) {
    CALL("콜 가능 (+EV)"),
    FOLD("폴드 고려 (-EV)"),
    BORDERLINE("경계"),
    NO_BET("벳 없음 (체크 가능)")
}

data class PotOddsResult(
    val potBeforeBet: Double,
    val betToCall: Double,
    val equityPct: Double,
    val requiredEquityPct: Double,
    /** "x : 1" 표기의 x. 콜 금액이 0이면 null */
    val potOddsToOne: Double?,
    val mdfPct: Double,
    /** 콜 1회 기준 단순 EV (칩 단위). 미래 스트릿 베팅/실현율은 미반영 */
    val callEv: Double,
    val verdict: PotOddsVerdict
)

object PotOddsCalculator {

    /** 판정 경계 허용 오차 (%p). 이 범위 안이면 경계로 본다. */
    const val BORDERLINE_EPSILON_PCT = 0.5

    fun requiredEquityPct(potBeforeBet: Double, betToCall: Double): Double {
        val pot = potBeforeBet.coerceAtLeast(0.0)
        val bet = betToCall.coerceAtLeast(0.0)
        if (bet <= 0.0) return 0.0
        val finalPot = pot + bet * 2.0
        if (finalPot <= 0.0) return 0.0
        return bet / finalPot * 100.0
    }

    fun potOddsToOne(potBeforeBet: Double, betToCall: Double): Double? {
        val pot = potBeforeBet.coerceAtLeast(0.0)
        val bet = betToCall.coerceAtLeast(0.0)
        if (bet <= 0.0) return null
        return (pot + bet) / bet
    }

    fun mdfPct(potBeforeBet: Double, betToCall: Double): Double {
        val pot = potBeforeBet.coerceAtLeast(0.0)
        val bet = betToCall.coerceAtLeast(0.0)
        if (bet <= 0.0) return 100.0
        if (pot + bet <= 0.0) return 0.0
        return pot / (pot + bet) * 100.0
    }

    fun callEv(potBeforeBet: Double, betToCall: Double, equityPct: Double): Double {
        val pot = potBeforeBet.coerceAtLeast(0.0)
        val bet = betToCall.coerceAtLeast(0.0)
        val eq = equityPct.coerceIn(0.0, 100.0) / 100.0
        return eq * (pot + bet) - (1.0 - eq) * bet
    }

    fun verdict(potBeforeBet: Double, betToCall: Double, equityPct: Double): PotOddsVerdict {
        if (betToCall.coerceAtLeast(0.0) <= 0.0) return PotOddsVerdict.NO_BET
        val required = requiredEquityPct(potBeforeBet, betToCall)
        val diff = equityPct.coerceIn(0.0, 100.0) - required
        return when {
            abs(diff) <= BORDERLINE_EPSILON_PCT -> PotOddsVerdict.BORDERLINE
            diff > 0.0 -> PotOddsVerdict.CALL
            else -> PotOddsVerdict.FOLD
        }
    }

    fun calculate(potBeforeBet: Double, betToCall: Double, equityPct: Double): PotOddsResult {
        val pot = potBeforeBet.coerceAtLeast(0.0)
        val bet = betToCall.coerceAtLeast(0.0)
        val eq = equityPct.coerceIn(0.0, 100.0)
        return PotOddsResult(
            potBeforeBet = pot,
            betToCall = bet,
            equityPct = eq,
            requiredEquityPct = requiredEquityPct(pot, bet),
            potOddsToOne = potOddsToOne(pot, bet),
            mdfPct = mdfPct(pot, bet),
            callEv = callEv(pot, bet, eq),
            verdict = verdict(pot, bet, eq)
        )
    }

    /**
     * 아웃으로 완성 확률을 정확히 계산한다.
     * 남은 덱 = 52 - 이미 본 카드. 그중 아웃이 아닌 카드만 계속 뽑아 완성 실패 확률을 구한다.
     * P(완성) = 1 - C(remaining-outs, cardsToCome) / C(remaining, cardsToCome)
     */
    fun drawProbabilityPct(outs: Int, street: DrawStreet, deckSize: Int = 52): Double {
        val safeOuts = outs.coerceIn(0, deckSize - street.knownCards)
        if (safeOuts <= 0) return 0.0
        val remaining = deckSize - street.knownCards
        val nonOuts = remaining - safeOuts
        val toCome = street.cardsToCome
        if (nonOuts < toCome) return 100.0
        val miss = combination(nonOuts.toDouble(), toCome) / combination(remaining.toDouble(), toCome)
        return (1.0 - miss).coerceIn(0.0, 1.0) * 100.0
    }

    /** 2·4의 규칙 근사: 플랍 ×4, 턴 ×2 (아웃 수가 많을수록 정확도가 떨어진다). */
    fun ruleOf24Pct(outs: Int, street: DrawStreet): Double {
        val multiplier = if (street.cardsToCome >= 2) 4.0 else 2.0
        return (outs.coerceAtLeast(0) * multiplier).coerceAtMost(100.0)
    }

    /** 작은 n,k 전용 조합 계산 (k<=2인 드로우 확률에 사용). */
    internal fun combination(n: Double, k: Int): Double {
        if (k < 0 || n < k) return 0.0
        var result = 1.0
        for (i in 1..k) {
            result = result * (n - k + i) / i
        }
        return result
    }
}
