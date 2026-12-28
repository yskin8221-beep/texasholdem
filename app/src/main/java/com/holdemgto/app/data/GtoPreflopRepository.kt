package com.holdemgto.app.data

import com.holdemgto.app.model.ActionFreq
import com.holdemgto.app.model.HandCell
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import com.holdemgto.app.model.RangeSummary
import com.holdemgto.app.model.Rank

object GtoPreflopRepository {

    val SUPPORTED_STACKS = listOf(100, 50, 25)
    private val ranks = Rank.DESCENDING // A, K, Q, ..., 2

    // 셀마다 새로 만들지 않는 상수 셋 (매트릭스 생성 시 수천 번 재사용)
    private val PREMIUM_LABELS = setOf("AA", "KK", "QQ", "AKs", "AKo")
    private val WHEEL_BLUFF_LABELS = setOf("A5s", "A4s", "A3s", "A2s")

    // 동일 조건 매트릭스 재사용 캐시 (시나리오/포지션/상대/스택/언어 조합은 유한하다)
    private val matrixCacheLock = Any()
    private val matrixCache = mutableMapOf<String, List<HandCell>>()

    fun validVillainPositions(scenario: PreflopScenario, hero: Position): List<Position> {
        return when (scenario) {
            PreflopScenario.RFI -> emptyList()
            PreflopScenario.VS_RFI -> Position.entries.filter { it.order < hero.order }
            PreflopScenario.VS_3BET -> Position.entries.filter { it.order > hero.order }
        }
    }

    fun getDefaultHero(scenario: PreflopScenario): Position = when (scenario) {
        PreflopScenario.RFI -> Position.BTN
        PreflopScenario.VS_RFI -> Position.BB
        PreflopScenario.VS_3BET -> Position.CO
    }

    fun getDefaultVillain(scenario: PreflopScenario, hero: Position): Position? {
        val valid = validVillainPositions(scenario, hero)
        return when (scenario) {
            PreflopScenario.RFI -> null
            PreflopScenario.VS_RFI -> valid.lastOrNull()
            PreflopScenario.VS_3BET -> valid.firstOrNull()
        }
    }

    fun getMatrix(
        scenario: PreflopScenario,
        hero: Position,
        villain: Position? = null,
        stackBb: Int = 100,
        language: AppLanguage = AppLanguage.KO
    ): List<HandCell> {
        val effectiveVillain = villain ?: getDefaultVillain(scenario, hero)
        val cacheKey = "$scenario|$hero|${effectiveVillain?.name}|$stackBb|$language"
        synchronized(matrixCacheLock) { matrixCache[cacheKey]?.let { return it } }
        val cells = ArrayList<HandCell>(169)
        for (row in 0 until 13) {
            for (col in 0 until 13) {
                val r1 = ranks[row]
                val r2 = ranks[col]
                val (high, low, type, label) = when {
                    row == col -> Quad(r1, r2, HandType.PAIR, "${r1.symbol}${r2.symbol}")
                    row < col -> Quad(r1, r2, HandType.SUITED, "${r1.symbol}${r2.symbol}s")
                    else -> Quad(r2, r1, HandType.OFFSUIT, "${r2.symbol}${r1.symbol}o")
                }
                val baseFreq = computeFreq(scenario, hero, effectiveVillain, label, high, low, type)
                val freq = adjustForStack(baseFreq, stackBb, scenario, label, high, low, type)
                val note = buildNote(scenario, hero, effectiveVillain, stackBb, label, type, freq, AppStrings.forLanguage(language))
                cells.add(HandCell(row, col, label, high, low, type, freq, note))
            }
        }
        synchronized(matrixCacheLock) {
            if (matrixCache.size >= 64) matrixCache.clear()
            matrixCache[cacheKey] = cells
        }
        return cells
    }

    private fun adjustForStack(
        base: ActionFreq,
        stackBb: Int,
        scenario: PreflopScenario,
        label: String,
        high: Rank,
        low: Rank,
        type: HandType
    ): ActionFreq {
        if (stackBb >= 90 || base.vpip < 0.01f) return base
        val shortFactor = if (stackBb <= 25) 1.0f else 0.5f // 1.0 at 25bb, 0.5 at 50bb

        var r = base.raise
        var c = base.call

        // Short stacks: small pairs & suited connectors lose implied odds; high-card broadways / Ax shift from call -> raise/shove
        val isSmallPair = type == HandType.PAIR && high.value <= 5
        val isLowSuitedConn = type == HandType.SUITED && high.value <= 9 && (high.value - low.value) <= 2
        val isBroadway = high.value >= 10 && low.value >= 10
        val isAx = high == Rank.ACE && low.value >= 8

        when {
            isSmallPair || isLowSuitedConn -> {
                if (scenario != PreflopScenario.RFI) {
                    c *= (1f - 0.55f * shortFactor)
                    r *= (1f - 0.35f * shortFactor)
                } else {
                    r *= (1f - 0.25f * shortFactor)
                }
            }
            isBroadway || isAx -> {
                if (scenario != PreflopScenario.RFI && c > 0.1f) {
                    val shift = c * 0.40f * shortFactor
                    c -= shift
                    r = (r + shift).coerceAtMost(1f)
                }
            }
        }

        return ActionFreq.normalized(r, c)
    }

    fun summarize(cells: List<HandCell>): RangeSummary {
        var totalCombos = 0.0
        var vpipCombos = 0.0
        var raiseCombos = 0.0
        var callCombos = 0.0
        for (c in cells) {
            totalCombos += c.combos
            vpipCombos += c.combos * c.freq.vpip
            raiseCombos += c.combos * c.freq.raise
            callCombos += c.combos * c.freq.call
        }
        return RangeSummary(
            vpipPct = (vpipCombos / totalCombos) * 100.0,
            raisePct = (raiseCombos / totalCombos) * 100.0,
            callPct = (callCombos / totalCombos) * 100.0,
            totalPlayableCombos = vpipCombos
        )
    }

    fun searchMatchingLabels(query: String, cells: List<HandCell>): Set<String> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptySet()

        return cells.filter { cell ->
            val lbl = cell.label.lowercase()
            when {
                q == "pair" || q == "pairs" || q == "페어" || q == "pp" ->
                    cell.handType == HandType.PAIR
                q == "suited" || q == "수딧" || q == "s" ->
                    cell.handType == HandType.SUITED
                q == "offsuit" || q == "오프수딧" || q == "o" ->
                    cell.handType == HandType.OFFSUIT
                q == "broadway" || q == "브로드웨이" || q == "bw" ->
                    cell.highRank.value >= 10 && cell.lowRank.value >= 10
                q == "connector" || q == "connectors" || q == "커넥터" || q == "sc" ->
                    cell.handType == HandType.SUITED && (cell.highRank.value - cell.lowRank.value == 1)
                q == "ax" || q == "에이스" ->
                    cell.highRank == Rank.ACE
                q == "kx" ->
                    cell.highRank == Rank.KING
                q == "play" || q == "playable" || q == "vpip" ->
                    cell.freq.vpip >= 0.05f
                q == "mixed" || q == "믹스" || q == "혼합" ->
                    cell.freq.isMixed
                else -> lbl.contains(q)
            }
        }.map { it.label }.toSet()
    }

    private data class Quad(
        val high: Rank,
        val low: Rank,
        val type: HandType,
        val label: String
    )

    private fun computeFreq(
        scenario: PreflopScenario,
        hero: Position,
        villain: Position?,
        label: String,
        high: Rank,
        low: Rank,
        type: HandType
    ): ActionFreq {
        return when (scenario) {
            PreflopScenario.RFI -> rfiFreq(hero, label, high, low, type)
            PreflopScenario.VS_RFI -> vsRfiFreq(hero, villain ?: Position.UTG, label, high, low, type)
            PreflopScenario.VS_3BET -> vs3BetFreq(hero, villain ?: Position.BTN, label, high, low, type)
        }
    }

    private fun rfiFreq(
        hero: Position,
        label: String,
        high: Rank,
        low: Rank,
        type: HandType
    ): ActionFreq {
        if (hero == Position.BB) {
            return ActionFreq.FOLD // BB never RFI
        }
        val r = when (hero) {
            Position.UTG -> when {
                type == HandType.PAIR && high.value >= 6 -> 1.0f
                label == "55" -> 0.55f
                label == "44" -> 0.25f
                label in setOf("AKs", "AQs", "AJs", "ATs", "KQs", "KJs", "QJs", "JTs", "T9s") -> 1.0f
                label in setOf("A5s", "A4s") -> 0.80f
                label in setOf("A9s", "A8s", "KTs", "QTs", "98s") -> 0.70f
                label in setOf("A3s", "K9s", "J9s", "87s", "76s") -> 0.35f
                label in setOf("AKo", "AQo") -> 1.0f
                label == "AJo" -> 0.65f
                label == "KQo" -> 0.80f
                label == "ATo" -> 0.20f
                else -> 0.0f
            }
            Position.HJ -> when {
                type == HandType.PAIR && high.value >= 5 -> 1.0f
                label in setOf("44", "33") -> 0.55f
                label == "22" -> 0.25f
                type == HandType.SUITED && high == Rank.ACE && low.value >= 7 -> 1.0f
                label in setOf("A5s", "A4s", "A3s") -> 1.0f
                label in setOf("A6s", "A2s") -> 0.65f
                label in setOf("KQs", "KJs", "KTs", "QJs", "QTs", "JTs", "T9s", "98s", "87s") -> 1.0f
                label in setOf("K9s", "Q9s", "J9s", "76s", "65s") -> 0.65f
                label in setOf("K8s", "T8s", "54s") -> 0.30f
                label in setOf("AKo", "AQo", "AJo", "KQo") -> 1.0f
                label in setOf("ATo", "KJo") -> 0.60f
                label == "QJo" -> 0.25f
                else -> 0.0f
            }
            Position.CO -> when {
                type == HandType.PAIR && high.value >= 3 -> 1.0f
                label == "22" -> 0.75f
                type == HandType.SUITED && high == Rank.ACE -> 1.0f
                type == HandType.SUITED && high == Rank.KING && low.value >= 6 -> 1.0f
                label in setOf("K5s", "K4s") -> 0.55f
                type == HandType.SUITED && high == Rank.QUEEN && low.value >= 8 -> 1.0f
                label in setOf("Q7s", "Q6s") -> 0.40f
                type == HandType.SUITED && high == Rank.JACK && low.value >= 8 -> 1.0f
                label in setOf("T9s", "T8s", "98s", "97s", "87s", "76s", "65s", "54s") -> 1.0f
                label in setOf("J7s", "86s", "75s", "64s") -> 0.45f
                label in setOf("AKo", "AQo", "AJo", "ATo", "KQo", "KJo", "QJo") -> 1.0f
                label in setOf("A9o", "KTo", "QTo", "JTo") -> 0.60f
                label == "A8o" -> 0.25f
                else -> 0.0f
            }
            Position.BTN -> when {
                type == HandType.PAIR -> 1.0f
                type == HandType.SUITED && high.value >= 12 -> 1.0f // Ax, Kx, Qx suited
                type == HandType.SUITED && high == Rank.JACK && low.value >= 4 -> 1.0f
                type == HandType.SUITED && high == Rank.TEN && low.value >= 6 -> 1.0f
                type == HandType.SUITED && high.value in 5..9 && (high.value - low.value) <= 3 -> 1.0f
                type == HandType.SUITED && (high.value - low.value) <= 2 -> 0.65f
                type == HandType.SUITED -> 0.25f
                type == HandType.OFFSUIT && high == Rank.ACE && low.value >= 4 -> 1.0f
                label in setOf("A3o", "A2o") -> 0.65f
                type == HandType.OFFSUIT && high == Rank.KING && low.value >= 8 -> 1.0f
                label == "K7o" -> 0.45f
                type == HandType.OFFSUIT && high == Rank.QUEEN && low.value >= 9 -> 1.0f
                type == HandType.OFFSUIT && high == Rank.JACK && low.value >= 9 -> 1.0f
                label in setOf("T9o", "T8o", "98o") -> 0.85f
                label in setOf("87o", "76o") -> 0.35f
                else -> 0.0f
            }
            Position.SB -> when {
                type == HandType.PAIR -> 1.0f
                type == HandType.SUITED && high.value >= 13 -> 1.0f
                type == HandType.SUITED && high == Rank.QUEEN && low.value >= 4 -> 1.0f
                type == HandType.SUITED && high == Rank.JACK && low.value >= 6 -> 1.0f
                type == HandType.SUITED && high == Rank.TEN && low.value >= 6 -> 1.0f
                type == HandType.SUITED && (high.value - low.value) <= 2 && high.value >= 5 -> 1.0f
                type == HandType.SUITED && high.value >= 7 -> 0.40f
                type == HandType.OFFSUIT && high == Rank.ACE && low.value >= 5 -> 1.0f
                label in setOf("A4o", "A3o") -> 0.65f
                type == HandType.OFFSUIT && high == Rank.KING && low.value >= 9 -> 1.0f
                label == "K8o" -> 0.50f
                type == HandType.OFFSUIT && high == Rank.QUEEN && low.value >= 9 -> 1.0f
                label in setOf("JTo", "J9o", "T9o") -> 1.0f
                label in setOf("98o", "T8o") -> 0.55f
                else -> 0.0f
            }
            Position.BB -> 0.0f
        }
        return ActionFreq.normalized(r, 0f)
    }

    private fun vsRfiFreq(
        hero: Position,
        villain: Position,
        label: String,
        high: Rank,
        low: Rank,
        type: HandType
    ): ActionFreq {
        val gap = (hero.order - villain.order).coerceAtLeast(1)
        val isBB = hero == Position.BB
        val isSB = hero == Position.SB

        // Core premiums always 3-bet heavily
        if (label in setOf("AA", "KK", "AKs")) return ActionFreq(0.95f, 0.05f, 0f)
        if (label == "QQ") {
            return if (villain == Position.UTG) ActionFreq(0.75f, 0.25f, 0f)
            else ActionFreq(0.95f, 0.05f, 0f)
        }
        if (label == "AKo") {
            return if (villain == Position.UTG) ActionFreq(0.75f, 0.25f, 0f)
            else ActionFreq(0.95f, 0.05f, 0f)
        }

        if (isBB) {
            // BB defends wide with calls and polarized/merged 3-bets
            val wideness = when (villain) {
                Position.UTG -> 0
                Position.HJ -> 1
                Position.CO -> 2
                Position.BTN -> 3
                Position.SB -> 4
                Position.BB -> 0
            }
            val threeBet = when {
                label in setOf("JJ", "AQs") -> if (wideness >= 2) 0.80f else 0.45f
                label in setOf("TT", "AJs", "KQs") -> if (wideness >= 3) 0.65f else 0.20f
                label in setOf("99", "ATs", "KJs", "QJs") -> if (wideness >= 3) 0.40f else 0.10f
                label in setOf("A5s", "A4s") -> 0.55f
                label in setOf("A3s", "A2s", "K5s", "K4s", "75s", "64s") && wideness >= 2 -> 0.40f
                label in setOf("AQo", "KQo") && wideness >= 2 -> 0.55f
                label in setOf("AJo", "KJo") && wideness >= 3 -> 0.35f
                else -> 0.0f
            }
            val totalDefend = when {
                type == HandType.PAIR && high.value >= 4 -> 1.0f
                type == HandType.PAIR -> if (wideness >= 1) 1.0f else 0.70f
                type == HandType.SUITED && high == Rank.ACE -> 1.0f
                type == HandType.SUITED && high == Rank.KING && low.value >= (8 - wideness * 2) -> 1.0f
                type == HandType.SUITED && high == Rank.KING && wideness >= 3 -> 0.75f
                type == HandType.SUITED && high == Rank.QUEEN && low.value >= (9 - wideness * 2) -> 1.0f
                type == HandType.SUITED && high == Rank.JACK && low.value >= (9 - wideness) -> 1.0f
                type == HandType.SUITED && (high.value - low.value) == 1 && low.value >= (6 - wideness) -> 1.0f
                type == HandType.SUITED && (high.value - low.value) == 2 && low.value >= (7 - wideness) -> 0.70f
                type == HandType.OFFSUIT && high == Rank.ACE && low.value >= (11 - wideness * 2) -> 1.0f
                type == HandType.OFFSUIT && high == Rank.KING && low.value >= (11 - wideness) -> 1.0f
                label in setOf("QJo", "QTo", "JTo") && wideness >= 2 -> 1.0f
                label in setOf("Q9o", "J9o", "T9o") && wideness >= 3 -> 0.80f
                else -> 0.0f
            }
            val call = (totalDefend - threeBet).coerceAtLeast(0f)
            return ActionFreq.normalized(threeBet, call)
        }

        if (isSB) {
            // SB plays mostly 3-bet or fold strategy (low cold-call)
            val vsLate = villain.order >= Position.CO.order
            val threeBet = when {
                label in setOf("JJ", "TT", "AQs", "AJs", "KQs") -> 0.85f
                label in setOf("99", "ATs", "KJs", "QJs", "JTs") -> if (vsLate) 0.75f else 0.35f
                label in setOf("A5s", "A4s") -> 0.65f
                label in setOf("KTs", "QTs", "T9s", "98s") && vsLate -> 0.55f
                label in setOf("AQo") -> if (vsLate) 0.85f else 0.45f
                label in setOf("AJo", "KQo") && vsLate -> 0.60f
                label == "88" && vsLate -> 0.50f
                else -> 0.0f
            }
            val call = when {
                label in setOf("JJ", "TT", "99", "AQs", "KQs") -> (0.95f - threeBet).coerceAtLeast(0f) * 0.4f
                label in setOf("88", "77", "66") && villain == Position.BTN -> 0.45f
                label in setOf("AJs", "ATs", "QJs", "JTs") && villain == Position.BTN -> 0.25f
                else -> 0.0f
            }
            return ActionFreq.normalized(threeBet, call)
        }

        // IP facing RFI (HJ/CO/BTN vs earlier)
        val looseness = when (villain) {
            Position.UTG -> 0
            Position.HJ -> 1
            Position.CO -> 2
            else -> 2
        } + (if (hero == Position.BTN) 1 else 0)

        val threeBet = when {
            label in setOf("JJ", "AQs") -> 0.75f
            label in setOf("TT", "AJs", "KQs") -> if (looseness >= 2) 0.65f else 0.30f
            label in setOf("A5s", "A4s") -> 0.60f
            label in setOf("KJs", "QJs", "ATs") && looseness >= 2 -> 0.45f
            label in setOf("AQo") -> if (looseness >= 2) 0.65f else 0.25f
            label in setOf("KQo", "AJo") && looseness >= 3 -> 0.40f
            label in setOf("KTs", "QTs", "98s", "87s") && looseness >= 3 -> 0.30f
            else -> 0.0f
        }
        val call = when {
            type == HandType.PAIR && high.value >= 6 -> (0.95f - threeBet).coerceAtLeast(0f)
            type == HandType.PAIR && high.value >= 3 && looseness >= 2 -> 0.80f
            label in setOf("AQs", "AJs", "ATs", "KQs", "KJs", "QJs", "JTs") -> (0.95f - threeBet).coerceAtLeast(0f)
            label in setOf("KTs", "QTs", "T9s", "98s", "87s", "76s") && looseness >= 2 -> (0.80f - threeBet).coerceAtLeast(0f)
            label == "AQo" -> (0.85f - threeBet).coerceAtLeast(0f)
            label in setOf("KQo", "AJo") && looseness >= 2 -> (0.70f - threeBet).coerceAtLeast(0f)
            else -> 0.0f
        }
        return ActionFreq.normalized(threeBet, call)
    }

    private fun vs3BetFreq(
        hero: Position,
        villain: Position,
        label: String,
        high: Rank,
        low: Rank,
        type: HandType
    ): ActionFreq {
        val lateHero = hero.order >= Position.CO.order
        val fourBet = when {
            label in setOf("AA", "KK") -> 0.90f
            label == "QQ" -> if (lateHero) 0.75f else 0.40f
            label == "AKs" -> 0.80f
            label == "AKo" -> if (lateHero) 0.70f else 0.45f
            label in setOf("A5s", "A4s") -> 0.50f
            label in setOf("JJ", "AQs") && lateHero -> 0.25f
            label in setOf("KQs", "AJo", "KQo") && hero == Position.BTN -> 0.20f
            else -> 0.0f
        }
        val call = when {
            label in setOf("AA", "KK") -> 0.10f
            label == "QQ" -> 1.0f - fourBet
            label in setOf("JJ", "TT", "99") -> (0.95f - fourBet).coerceAtLeast(0f)
            label in setOf("88", "77") && lateHero -> 0.75f
            label == "66" && hero == Position.BTN -> 0.50f
            label in setOf("AKs", "AQs", "AJs", "KQs") -> (1.0f - fourBet).coerceAtLeast(0f)
            label in setOf("ATs", "KJs", "QJs", "JTs") -> if (lateHero) 0.85f else 0.50f
            label in setOf("T9s", "98s", "87s") && lateHero -> 0.65f
            label == "AKo" -> (0.95f - fourBet).coerceAtLeast(0f)
            label == "AQo" -> if (lateHero) 0.65f else 0.30f
            label == "KQo" && hero == Position.BTN -> 0.35f
            else -> 0.0f
        }
        return ActionFreq.normalized(fourBet, call)
    }

    /**
     * Room DB에 저장된 셀(노트는 한국어 생성본)이나 임의의 셀에 현재 언어 노트를 다시 붙인다.
     * 빈도/타입/라벨 등 구조화 정보만으로 노트를 재생성하므로 DB 스키마 변경 없이 현지화된다.
     */
    fun localizedNote(
        scenario: PreflopScenario,
        hero: Position,
        villain: Position?,
        stackBb: Int,
        label: String,
        type: HandType,
        freq: ActionFreq,
        language: AppLanguage
    ): String = buildNote(scenario, hero, villain, stackBb, label, type, freq, AppStrings.forLanguage(language))

    private fun buildNote(
        scenario: PreflopScenario,
        hero: Position,
        villain: Position?,
        stackBb: Int,
        label: String,
        type: HandType,
        freq: ActionFreq,
        strings: AppStrings
    ): String {
        if (freq.vpip < 0.01f) {
            return String.format(strings.noteFoldOnlyTemplate, stackBb, hero.shortName, strings.scenarioTitle(scenario))
        }
        val actionText = when (freq.dominantAction) {
            com.holdemgto.app.model.DominantAction.RAISE -> strings.noteActionRaise
            com.holdemgto.app.model.DominantAction.CALL -> strings.noteActionCall
            com.holdemgto.app.model.DominantAction.MIXED -> strings.noteActionMixed
            com.holdemgto.app.model.DominantAction.FOLD -> strings.noteActionFold
        }
        val stackHint = when {
            stackBb <= 25 -> strings.noteStackShort
            stackBb <= 50 -> strings.noteStackMid
            else -> ""
        }
        val typeHint = when {
            label in PREMIUM_LABELS -> strings.notePremium
            label in WHEEL_BLUFF_LABELS -> strings.noteWheelBluff
            type == HandType.PAIR -> strings.notePairSetMining
            type == HandType.SUITED -> strings.noteSuitedPlayability
            else -> strings.noteOffsuitTopPair
        }
        val vsText = villain?.let { " vs ${it.shortName}" } ?: ""
        return String.format(
            strings.noteTemplate,
            stackBb, "${hero.shortName}$vsText", label, actionText,
            freq.raisePct, freq.callPct, freq.foldPct, typeHint, stackHint
        ).trim()
    }
}
