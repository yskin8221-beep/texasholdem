package com.holdemgto.app.engine

import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.db.PreflopSpotEntity
import com.holdemgto.app.model.ActionFreq
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import kotlin.random.Random

enum class TrainerMode(val label: String) {
    PREFLOP("Preflop (Room DB)"),
    RIVER_CFR("River (NDK CFR+)")
}

enum class TrainerAction(val label: String) {
    FOLD("Fold"),
    CALL("Call / Check"),
    RAISE("Raise / Bet")
}

data class TrainerSpot(
    val id: Int,
    val mode: TrainerMode,
    val stackBb: Int,
    val scenario: PreflopScenario,
    val heroPosition: Position,
    val villainPosition: Position?,
    val heroCards: Pair<Card, Card>,
    val boardCards: List<Card>,
    val handLabel: String,
    val potBb: Double,
    val toCallBb: Double,
    val promptText: String,
    val actionLabels: Triple<String, String, String>, // Fold/Skip, Call/Check, Raise/Bet
    val canFold: Boolean,
    val canCall: Boolean,
    val canRaise: Boolean,
    val gtoFreq: ActionFreq, // raise = Bet/Raise, call = Call/Check, fold = Fold
    val explanation: String,
    val solvedByNative: Boolean = false,
    val solveMs: Double = 0.0
)

enum class GradeResult(val title: String) {
    OPTIMAL("GTO Best!"),
    MIXED("Mixed Strategy (허용)"),
    INACCURATE("Blunder (EV 손실)")
}

data class TrainerEvaluation(
    val chosen: TrainerAction,
    val chosenFreqPct: Int,
    val grade: GradeResult,
    val spot: TrainerSpot
)

object GtoTrainerEngine {

    private var counter = 1

    fun fromPreflopEntity(entity: PreflopSpotEntity, rng: Random = Random.Default): TrainerSpot {
        val scenario = PreflopScenario.valueOf(entity.scenario)
        val heroPos = Position.valueOf(entity.position)
        val handType = HandType.valueOf(entity.handType)
        val villainPos = GtoPreflopRepository.getDefaultVillain(scenario, heroPos)
        val cards = sampleConcreteCards(entity.highRankIdx, entity.lowRankIdx, handType, rng)

        val (pot, toCall, prompt) = when (scenario) {
            PreflopScenario.RFI -> Triple(
                1.5,
                1.0,
                "[${entity.stackBb}BB · Room DB] 앞 포지션 모두 폴드.\n${heroPos.shortName}에서 ${entity.handLabel}로 액션하세요."
            )
            PreflopScenario.VS_RFI -> Triple(
                4.0,
                2.5,
                "[${entity.stackBb}BB · Room DB] ${villainPos?.shortName ?: "EP"} 2.5BB 오픈.\n${heroPos.shortName}에서 ${entity.handLabel}로 어떻게 대응할까요?"
            )
            PreflopScenario.VS_3BET -> Triple(
                12.5,
                6.5,
                "[${entity.stackBb}BB · Room DB] ${heroPos.shortName} 오픈 후 ${villainPos?.shortName ?: "IP"} 9.0BB 3-Bet.\n${entity.handLabel}의 GTO 대응은?"
            )
        }

        val raiseText = when (scenario) {
            PreflopScenario.RFI -> "Open Raise"
            PreflopScenario.VS_RFI -> "3-Bet"
            PreflopScenario.VS_3BET -> "4-Bet"
        }

        return TrainerSpot(
            id = counter++,
            mode = TrainerMode.PREFLOP,
            stackBb = entity.stackBb,
            scenario = scenario,
            heroPosition = heroPos,
            villainPosition = villainPos,
            heroCards = cards,
            boardCards = emptyList(),
            handLabel = entity.handLabel,
            potBb = pot,
            toCallBb = toCall,
            promptText = prompt,
            actionLabels = Triple("Fold", "Call", raiseText),
            canFold = true,
            canCall = scenario != PreflopScenario.RFI,
            canRaise = true,
            gtoFreq = ActionFreq(entity.raiseFreq, entity.callFreq, entity.foldFreq),
            explanation = entity.note
        )
    }

    fun generatePreflopSpot(stackBb: Int = 100, rng: Random = Random.Default): TrainerSpot {
        val scenarios = listOf(PreflopScenario.RFI, PreflopScenario.VS_RFI, PreflopScenario.VS_3BET)
        val scenario = scenarios[rng.nextInt(scenarios.size)]
        val heroPos = when (scenario) {
            PreflopScenario.RFI -> listOf(Position.UTG, Position.HJ, Position.CO, Position.BTN, Position.SB).random(rng)
            PreflopScenario.VS_RFI -> listOf(Position.CO, Position.BTN, Position.SB, Position.BB).random(rng)
            PreflopScenario.VS_3BET -> listOf(Position.UTG, Position.HJ, Position.CO, Position.BTN).random(rng)
        }
        val villainPos = GtoPreflopRepository.validVillainPositions(scenario, heroPos).randomOrNull(rng)
        val matrix = GtoPreflopRepository.getMatrix(scenario, heroPos, villainPos, stackBb)
        val cell = matrix.filter { it.freq.vpip >= 0.05f || it.highRank.value >= 10 }.randomOrNull(rng) ?: matrix.random(rng)
        val cards = sampleConcreteCards(cell.highRank.idx, cell.lowRank.idx, cell.handType, rng)

        return TrainerSpot(
            id = counter++,
            mode = TrainerMode.PREFLOP,
            stackBb = stackBb,
            scenario = scenario,
            heroPosition = heroPos,
            villainPosition = villainPos,
            heroCards = cards,
            boardCards = emptyList(),
            handLabel = cell.label,
            potBb = if (scenario == PreflopScenario.RFI) 1.5 else if (scenario == PreflopScenario.VS_RFI) 4.0 else 12.5,
            toCallBb = if (scenario == PreflopScenario.RFI) 1.0 else if (scenario == PreflopScenario.VS_RFI) 2.5 else 6.5,
            promptText = "[${stackBb}BB] ${heroPos.shortName} ${scenario.title} · ${cell.label}",
            actionLabels = Triple("Fold", "Call", if (scenario == PreflopScenario.RFI) "Open" else if (scenario == PreflopScenario.VS_RFI) "3-Bet" else "4-Bet"),
            canFold = true,
            canCall = scenario != PreflopScenario.RFI,
            canRaise = true,
            gtoFreq = cell.freq,
            explanation = cell.note
        )
    }

    private data class RiverScenarioTemplate(
        val boardStr: List<String>,
        val oopRangeStr: String,
        val ipRangeStr: String,
        val potBb: Double,
        val stackBb: Double,
        val betFrac: Double
    )

    private val riverTemplates = listOf(
        RiverScenarioTemplate(
            boardStr = listOf("Ks", "Qd", "7c", "4h", "2s"),
            oopRangeStr = "KK, QQ, AK, KQ, KJs, QJs, A5s, T9s",
            ipRangeStr = "AA, AK, KQ, KJs, QJs, JTs, 98s, A4s",
            potBb = 18.0,
            stackBb = 50.0,
            betFrac = 0.75
        ),
        RiverScenarioTemplate(
            boardStr = listOf("As", "Jh", "8s", "3d", "5s"),
            oopRangeStr = "JJ, 88, AJs, KQs, QJs, 9s7s, KsTs, AcTc",
            ipRangeStr = "AA, AK, AQ, ATs, KsQs, Ts9s, KhQh, 77",
            potBb = 24.0,
            stackBb = 60.0,
            betFrac = 0.66
        ),
        RiverScenarioTemplate(
            boardStr = listOf("Tc", "9d", "6h", "2c", "Qs"),
            oopRangeStr = "QQ, TT, 99, QTs, KQo, J8s, 87s, AcJc",
            ipRangeStr = "AA, KK, QJ, T9s, 87s, KJs, AcKc, 77",
            potBb = 15.0,
            stackBb = 45.0,
            betFrac = 0.75
        )
    )

    fun generateRiverCfrSpot(rng: Random = Random.Default): TrainerSpot {
        val tpl = riverTemplates[rng.nextInt(riverTemplates.size)]
        val board = tpl.boardStr.map(Card::parse)
        val boardMask = board.map { it.id }.toSet()
        val oopCombos = RangeParser.parse(tpl.oopRangeStr, boardMask).combos.take(40)
        val ipCombos = RangeParser.parse(tpl.ipRangeStr, boardMask).combos.take(40)

        val solved = HoldemNativeBridge.solveRiverCfr(
            board = board,
            oopCombos = oopCombos,
            ipCombos = ipCombos,
            potSize = tpl.potBb,
            effectiveStack = tpl.stackBb,
            betFraction = tpl.betFrac,
            iterations = 500
        )

        val pickOop = rng.nextBoolean() && solved.oopStrategies.isNotEmpty()
        return if (pickOop) {
            val strat = solved.oopStrategies[rng.nextInt(solved.oopStrategies.size)]
            val freq = ActionFreq.normalized(strat.betFreq.toFloat(), strat.checkFreq.toFloat())
            TrainerSpot(
                id = counter++,
                mode = TrainerMode.RIVER_CFR,
                stackBb = tpl.stackBb.toInt(),
                scenario = PreflopScenario.VS_RFI,
                heroPosition = Position.BB,
                villainPosition = Position.BTN,
                heroCards = strat.c1 to strat.c2,
                boardCards = board,
                handLabel = strat.label,
                potBb = tpl.potBb,
                toCallBb = 0.0,
                promptText = "[River CFR+ · OOP 선액션] 보드 ${board.joinToString(" ") { it.display }}\n" +
                    "Pot ${tpl.potBb}BB / Eff Stack ${tpl.stackBb}BB. ${strat.label}로 Check 또는 Bet(${String.format("%.1f", solved.betSize)}BB)?",
                actionLabels = Triple("Fold", "Check", "Bet ${String.format("%.0f", tpl.betFrac * 100)}%"),
                canFold = false,
                canCall = true,
                canRaise = true,
                gtoFreq = freq,
                explanation = "NDK CFR+ 실시간 계산(${String.format("%.1f", solved.elapsedMs)}ms): " +
                    "Bet ${freq.raisePct}% / Check ${freq.callPct}% · 예상 EV = ${String.format("%.2f", strat.ev)} BB",
                solvedByNative = solved.usedNative,
                solveMs = solved.elapsedMs
            )
        } else {
            val strat = solved.ipStrategies[rng.nextInt(solved.ipStrategies.size)]
            // IP facing OOP bet
            val fold = strat.vsBetFoldFreq.toFloat().coerceIn(0f, 1f)
            val call = strat.vsBetCallFreq.toFloat().coerceIn(0f, 1f - fold)
            val raise = (1f - fold - call).coerceIn(0f, 1f)
            val freq = ActionFreq(raise, call, fold)
            TrainerSpot(
                id = counter++,
                mode = TrainerMode.RIVER_CFR,
                stackBb = tpl.stackBb.toInt(),
                scenario = PreflopScenario.VS_RFI,
                heroPosition = Position.BTN,
                villainPosition = Position.BB,
                heroCards = strat.c1 to strat.c2,
                boardCards = board,
                handLabel = strat.label,
                potBb = tpl.potBb + solved.betSize,
                toCallBb = solved.betSize,
                promptText = "[River CFR+ · IP vs Bet] 보드 ${board.joinToString(" ") { it.display }}\n" +
                    "OOP가 ${String.format("%.1f", solved.betSize)}BB 벳했습니다. ${strat.label}로 대응하세요.",
                actionLabels = Triple("Fold", "Call", "Raise"),
                canFold = true,
                canCall = true,
                canRaise = true,
                gtoFreq = freq,
                explanation = "NDK CFR+ 실시간 계산(${String.format("%.1f", solved.elapsedMs)}ms): " +
                    "Raise ${freq.raisePct}% / Call ${freq.callPct}% / Fold ${freq.foldPct}% · 예상 EV = ${String.format("%.2f", strat.ev)} BB",
                solvedByNative = solved.usedNative,
                solveMs = solved.elapsedMs
            )
        }
    }

    fun evaluate(spot: TrainerSpot, chosen: TrainerAction): TrainerEvaluation {
        val freq = when (chosen) {
            TrainerAction.RAISE -> spot.gtoFreq.raise
            TrainerAction.CALL -> spot.gtoFreq.call
            TrainerAction.FOLD -> spot.gtoFreq.fold
        }
        val maxFreq = maxOf(spot.gtoFreq.raise, spot.gtoFreq.call, spot.gtoFreq.fold)
        val grade = when {
            freq >= 0.45f || freq >= maxFreq - 0.05f -> GradeResult.OPTIMAL
            freq >= 0.15f -> GradeResult.MIXED
            else -> GradeResult.INACCURATE
        }
        return TrainerEvaluation(
            chosen = chosen,
            chosenFreqPct = (freq * 100).toInt(),
            grade = grade,
            spot = spot
        )
    }

    private fun sampleConcreteCards(
        highIdx: Int,
        lowIdx: Int,
        type: HandType,
        rng: Random
    ): Pair<Card, Card> {
        return when (type) {
            HandType.PAIR -> {
                val s1 = rng.nextInt(4)
                var s2: Int
                do { s2 = rng.nextInt(4) } while (s2 == s1)
                Card.fromId(highIdx * 4 + s1) to Card.fromId(lowIdx * 4 + s2)
            }
            HandType.SUITED -> {
                val s = rng.nextInt(4)
                Card.fromId(highIdx * 4 + s) to Card.fromId(lowIdx * 4 + s)
            }
            HandType.OFFSUIT -> {
                val s1 = rng.nextInt(4)
                var s2: Int
                do { s2 = rng.nextInt(4) } while (s2 == s1)
                Card.fromId(highIdx * 4 + s1) to Card.fromId(lowIdx * 4 + s2)
            }
        }
    }
}
