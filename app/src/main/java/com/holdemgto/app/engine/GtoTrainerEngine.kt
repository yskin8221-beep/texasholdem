package com.holdemgto.app.engine

import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.db.PreflopSpotEntity
import com.holdemgto.app.model.ActionFreq
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import kotlin.random.Random

enum class TrainerMode(val label: String) {
    PREFLOP("프리플랍"),
    RIVER_CFR("리버")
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

data class TrainerEvaluation(
    val chosen: TrainerAction,
    val chosenFreqPct: Int,
    val grade: GradeResult,
    val spot: TrainerSpot
)

object GtoTrainerEngine {

    private var counter = 1

    fun fromPreflopEntity(
        entity: PreflopSpotEntity,
        rng: Random = Random.Default,
        language: AppLanguage = AppLanguage.KO
    ): TrainerSpot {
        val strings = AppStrings.forLanguage(language)
        val scenario = PreflopScenario.valueOf(entity.scenario)
        val heroPos = Position.valueOf(entity.position)
        val handType = HandType.valueOf(entity.handType)
        val villainPos = GtoPreflopRepository.getDefaultVillain(scenario, heroPos)
        val cards = sampleConcreteCards(entity.highRankIdx, entity.lowRankIdx, handType, rng)

        val (pot, toCall, prompt) = when (scenario) {
            PreflopScenario.RFI -> Triple(
                1.5,
                1.0,
                String.format(strings.trainerPromptRfiTemplate, entity.stackBb, heroPos.shortName, entity.handLabel)
            )
            PreflopScenario.VS_RFI -> Triple(
                4.0,
                2.5,
                String.format(
                    strings.trainerPromptVsRfiTemplate, entity.stackBb,
                    villainPos?.shortName ?: "EP", heroPos.shortName, entity.handLabel
                )
            )
            PreflopScenario.VS_3BET -> Triple(
                12.5,
                6.5,
                String.format(
                    strings.trainerPromptVs3betTemplate, entity.stackBb,
                    heroPos.shortName, villainPos?.shortName ?: "IP", entity.handLabel
                )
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
            // DB에 저장된 노트는 한국어 생성본이므로 현재 언어로 재생성한다.
            explanation = GtoPreflopRepository.localizedNote(
                scenario, heroPos, villainPos, entity.stackBb, entity.handLabel, handType,
                ActionFreq(entity.raiseFreq, entity.callFreq, entity.foldFreq), language
            )
        )
    }

    fun generatePreflopSpot(
        stackBb: Int = 100,
        rng: Random = Random.Default,
        language: AppLanguage = AppLanguage.KO
    ): TrainerSpot {
        val strings = AppStrings.forLanguage(language)
        val scenarios = listOf(PreflopScenario.RFI, PreflopScenario.VS_RFI, PreflopScenario.VS_3BET)
        val scenario = scenarios[rng.nextInt(scenarios.size)]
        val heroPos = when (scenario) {
            PreflopScenario.RFI -> listOf(Position.UTG, Position.HJ, Position.CO, Position.BTN, Position.SB).random(rng)
            PreflopScenario.VS_RFI -> listOf(Position.CO, Position.BTN, Position.SB, Position.BB).random(rng)
            PreflopScenario.VS_3BET -> listOf(Position.UTG, Position.HJ, Position.CO, Position.BTN).random(rng)
        }
        val villainPos = GtoPreflopRepository.validVillainPositions(scenario, heroPos).randomOrNull(rng)
        val matrix = GtoPreflopRepository.getMatrix(scenario, heroPos, villainPos, stackBb, language)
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
            promptText = String.format(
                strings.trainerGenericPromptTemplate, stackBb, heroPos.shortName,
                strings.scenarioTitle(scenario), cell.label
            ),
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
        ),
        // 브로드웨이 보드 (스트레이트 완성 가능)
        RiverScenarioTemplate(
            boardStr = listOf("As", "Kd", "Qc", "Jh", "9s"),
            oopRangeStr = "AA, KK, QQ, AK, AQ, KQ, AJ, T9s, 87s",
            ipRangeStr = "JJ, TT, AT, KT, QT, JTs, T9s, A5s",
            potBb = 20.0,
            stackBb = 55.0,
            betFrac = 0.50
        ),
        // 페어드 에이스 하이 보드, 팟 사이즈 벳
        RiverScenarioTemplate(
            boardStr = listOf("Ac", "Ad", "9s", "7c", "2h"),
            oopRangeStr = "AA, KK, QQ, AK, A9s, 99, 77, A5s",
            ipRangeStr = "QQ, JJ, TT, AK, AQs, 99, 88",
            potBb = 30.0,
            stackBb = 70.0,
            betFrac = 1.00
        ),
        // 모노톤 플러시 보드
        RiverScenarioTemplate(
            boardStr = listOf("Th", "9h", "6h", "3c", "2d"),
            oopRangeStr = "AhKh, AhQh, KhQh, QQ, JJ, TT, 98s, 76s, A5s",
            ipRangeStr = "AA, AKs, KQs, QJs, JTs, 87s, 54s, A4s",
            potBb = 22.0,
            stackBb = 50.0,
            betFrac = 0.75
        ),
        // 로우 커넥티드 드라이 보드
        RiverScenarioTemplate(
            boardStr = listOf("5c", "4d", "3h", "8s", "Kd"),
            oopRangeStr = "55, 44, 33, 65s, 76s, A5s, K5s, 22",
            ipRangeStr = "66, 77, 87s, 65s, A4s, K4s, T9s",
            potBb = 12.0,
            stackBb = 40.0,
            betFrac = 0.50
        ),
        // 스트레이트 플러시 가능한 보드
        RiverScenarioTemplate(
            boardStr = listOf("Qh", "Jh", "Th", "2c", "3d"),
            oopRangeStr = "AA, KK, QQ, AK, KQ, Ah9h, 98s, 87s",
            ipRangeStr = "JJ, TT, A5s, K9s, QTs, J9s, 98s, 87s",
            potBb = 26.0,
            stackBb = 65.0,
            betFrac = 0.66
        ),
        // 로우 페어드 보드
        RiverScenarioTemplate(
            boardStr = listOf("2s", "2d", "7c", "9h", "Kc"),
            oopRangeStr = "22, 77, 99, AK, K9s, 76s, A5s, QJs",
            ipRangeStr = "AA, KK, QQ, KQ, KJ, 88, T9s, A4s",
            potBb = 16.0,
            stackBb = 45.0,
            betFrac = 0.50
        ),
        // 에이스 하이 드라이 보드
        RiverScenarioTemplate(
            boardStr = listOf("Ah", "Qd", "7s", "4c", "2d"),
            oopRangeStr = "AA, QQ, AK, AQ, A7s, 77, 44, A5s",
            ipRangeStr = "KK, JJ, AT, KQ, QJs, T9s, 98s, A3s",
            potBb = 18.0,
            stackBb = 50.0,
            betFrac = 0.66
        ),
        // 휠 스트레이트 보드
        RiverScenarioTemplate(
            boardStr = listOf("5s", "4d", "3h", "Ac", "Kd"),
            oopRangeStr = "55, 44, 33, A5s, A2s, 76s, K5s, 22",
            ipRangeStr = "66, 87s, A3s, A4s, K4s, Q5s, T9s",
            potBb = 14.0,
            stackBb = 38.0,
            betFrac = 0.50
        ),
        // 웻 커넥티드 보드, 팟 사이즈 벳
        RiverScenarioTemplate(
            boardStr = listOf("Jc", "Tc", "9c", "8d", "7s"),
            oopRangeStr = "QQ, JJ, KQ, KJ, QTs, 87s, T9s, AJs",
            ipRangeStr = "AA, AK, QT, Q9s, T8s, 98s, A5s, 65s",
            potBb = 28.0,
            stackBb = 60.0,
            betFrac = 1.00
        )
    )

    fun generateRiverCfrSpot(
        rng: Random = Random.Default,
        language: AppLanguage = AppLanguage.KO
    ): TrainerSpot {
        val strings = AppStrings.forLanguage(language)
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
                promptText = String.format(
                    strings.trainerRiverOopPromptTemplate,
                    board.joinToString(" ") { it.display }, tpl.potBb, tpl.stackBb, strat.label, solved.betSize
                ),
                actionLabels = Triple("Fold", "Check", "Bet ${String.format("%.0f", tpl.betFrac * 100)}%"),
                canFold = false,
                canCall = true,
                canRaise = true,
                gtoFreq = freq,
                explanation = String.format(
                    strings.trainerRiverOopExplanationTemplate,
                    solved.elapsedMs, freq.raisePct, freq.callPct, strat.ev
                ),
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
                promptText = String.format(
                    strings.trainerRiverIpPromptTemplate,
                    board.joinToString(" ") { it.display }, solved.betSize, strat.label
                ),
                actionLabels = Triple("Fold", "Call", "Raise"),
                canFold = true,
                canCall = true,
                canRaise = true,
                gtoFreq = freq,
                explanation = String.format(
                    strings.trainerRiverIpExplanationTemplate,
                    solved.elapsedMs, freq.raisePct, freq.callPct, freq.foldPct, strat.ev
                ),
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
