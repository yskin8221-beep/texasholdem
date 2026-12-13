package com.holdemgto.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.db.HoldemDatabase
import com.holdemgto.app.data.db.PreflopSpotEntity
import com.holdemgto.app.engine.GradeResult
import com.holdemgto.app.engine.GtoTrainerEngine
import com.holdemgto.app.engine.HoldemNativeBridge
import com.holdemgto.app.engine.NativeEquityOutput
import com.holdemgto.app.engine.PostflopAdvice
import com.holdemgto.app.engine.PostflopGtoAdvisor
import com.holdemgto.app.engine.PostflopSpot
import com.holdemgto.app.engine.RangeParser
import com.holdemgto.app.engine.RiverSolverOutput
import com.holdemgto.app.engine.TrainerAction
import com.holdemgto.app.engine.TrainerEvaluation
import com.holdemgto.app.engine.TrainerMode
import com.holdemgto.app.engine.TrainerSpot
import com.holdemgto.app.model.ActionFreq
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.HandCell
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import com.holdemgto.app.model.RangeSummary
import com.holdemgto.app.model.Rank
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class BoardPickerTarget {
    SIM_BOARD_1, SIM_BOARD_2, SIM_BOARD_3, SIM_BOARD_4, SIM_BOARD_5,
    RIVER_BOARD_1, RIVER_BOARD_2, RIVER_BOARD_3, RIVER_BOARD_4, RIVER_BOARD_5
}

data class RangeLookupUiState(
    val stackBb: Int = 100,
    val scenario: PreflopScenario = PreflopScenario.RFI,
    val heroPosition: Position = Position.BTN,
    val matrix: List<HandCell> = emptyList(),
    val summary: RangeSummary = RangeSummary(0.0, 0.0, 0.0, 0.0),
    val searchQuery: String = "",
    val matchedLabels: Set<String> = emptySet(),
    val selectedCell: HandCell? = null,
    val dbSpotCount: Int = 0,
    val loadedFromRoom: Boolean = false
)

data class SimulatorUiState(
    val heroRangeText: String = "AsKd",
    val villainRangeText: String = "QQ+, AKs, AQs, KQs",
    val boardCards: List<Card> = listOf(Card.parse("Kd"), Card.parse("9s"), Card.parse("4h")),
    val postflopSpot: PostflopSpot = PostflopSpot.IP_CBET,
    val heroComboCount: Int = 1,
    val villainComboCount: Int = 0,
    val isRunning: Boolean = false,
    val equityOutput: NativeEquityOutput? = null,
    val postflopAdvice: PostflopAdvice? = null,
    val errorMessage: String? = null
)

data class RiverSolverUiState(
    val boardCards: List<Card> = listOf(
        Card.parse("Ks"), Card.parse("Qd"), Card.parse("7c"), Card.parse("4h"), Card.parse("2s")
    ),
    val oopRangeText: String = "KK, QQ, AK, KQ, KJs, QJs, A5s, T9s",
    val ipRangeText: String = "AA, AK, KQ, KJs, QJs, JTs, 98s, A4s",
    val potText: String = "18",
    val stackText: String = "50",
    val betFrac: Double = 0.75,
    val isSolving: Boolean = false,
    val showIpTab: Boolean = false,
    val solverOutput: RiverSolverOutput? = null,
    val errorMessage: String? = null
)

data class TrainerUiState(
    val mode: TrainerMode = TrainerMode.PREFLOP,
    val stackBb: Int = 100,
    val isLoading: Boolean = false,
    val currentSpot: TrainerSpot = GtoTrainerEngine.generatePreflopSpot(100),
    val evaluation: TrainerEvaluation? = null,
    val totalPlayed: Int = 0,
    val optimalCount: Int = 0,
    val mixedCount: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0
)

class HoldemViewModel(application: Application) : AndroidViewModel(application) {

    private val db = HoldemDatabase.getInstance(application)
    private val dao = db.preflopSpotDao()

    private val _rangeState = MutableStateFlow(RangeLookupUiState())
    val rangeState: StateFlow<RangeLookupUiState> = _rangeState.asStateFlow()

    private val _simState = MutableStateFlow(SimulatorUiState())
    val simState: StateFlow<SimulatorUiState> = _simState.asStateFlow()

    private val _riverState = MutableStateFlow(RiverSolverUiState())
    val riverState: StateFlow<RiverSolverUiState> = _riverState.asStateFlow()

    private val _trainerState = MutableStateFlow(TrainerUiState())
    val trainerState: StateFlow<TrainerUiState> = _trainerState.asStateFlow()

    private val _pickerTarget = MutableStateFlow<BoardPickerTarget?>(null)
    val pickerTarget: StateFlow<BoardPickerTarget?> = _pickerTarget.asStateFlow()

    init {
        // Seed Room DB (3,042 spots) and initialize all screens
        viewModelScope.launch {
            val count = withContext(Dispatchers.IO) { HoldemDatabase.ensureSeeded(db) }
            _rangeState.update { it.copy(dbSpotCount = count) }
            loadMatrixFromRoom(100, PreflopScenario.RFI, Position.BTN)
            loadNextTrainerSpot()
        }
        runMonteCarloSimulation()
        runRiverSolver()
    }

    // ---- Tab 1: GTO 검색 (Room DB) ----

    fun selectStack(stackBb: Int) {
        val st = _rangeState.value
        loadMatrixFromRoom(stackBb, st.scenario, st.heroPosition)
    }

    fun selectScenario(scenario: PreflopScenario) {
        val st = _rangeState.value
        loadMatrixFromRoom(st.stackBb, scenario, st.heroPosition)
    }

    fun selectHeroPosition(position: Position) {
        val st = _rangeState.value
        loadMatrixFromRoom(st.stackBb, st.scenario, position)
    }

    fun updateSearchQuery(query: String) {
        _rangeState.update { st ->
            val matches = GtoPreflopRepository.searchMatchingLabels(query, st.matrix)
            val autoSelect = if (matches.size == 1) st.matrix.firstOrNull { it.label in matches } else st.selectedCell
            st.copy(searchQuery = query, matchedLabels = matches, selectedCell = autoSelect)
        }
    }

    fun selectCell(cell: HandCell) {
        _rangeState.update { it.copy(selectedCell = cell) }
    }

    private fun loadMatrixFromRoom(stackBb: Int, scenario: PreflopScenario, hero: Position) {
        viewModelScope.launch {
            val entities = withContext(Dispatchers.IO) {
                HoldemDatabase.ensureSeeded(db)
                dao.getMatrix(stackBb, hero.name, scenario.name)
            }
            val matrix = if (entities.size == 169) {
                entities.map { it.toHandCell() }
            } else {
                GtoPreflopRepository.getMatrix(scenario, hero, stackBb = stackBb)
            }
            val summary = GtoPreflopRepository.summarize(matrix)
            val prevLabel = _rangeState.value.selectedCell?.label ?: "AKs"
            val selected = matrix.firstOrNull { it.label == prevLabel } ?: matrix.firstOrNull()
            val matches = GtoPreflopRepository.searchMatchingLabels(_rangeState.value.searchQuery, matrix)

            _rangeState.update {
                it.copy(
                    stackBb = stackBb,
                    scenario = scenario,
                    heroPosition = hero,
                    matrix = matrix,
                    summary = summary,
                    matchedLabels = matches,
                    selectedCell = selected,
                    loadedFromRoom = entities.size == 169
                )
            }
        }
    }

    private fun PreflopSpotEntity.toHandCell(): HandCell = HandCell(
        row = row,
        col = col,
        label = handLabel,
        highRank = Rank.fromIdx(highRankIdx),
        lowRank = Rank.fromIdx(lowRankIdx),
        handType = HandType.valueOf(handType),
        freq = ActionFreq.normalized(raiseFreq, callFreq),
        note = note
    )

    // ---- Tab 2: 실전 연습 (Preflop Room DB / River NDK CFR+) ----

    fun setTrainerMode(mode: TrainerMode) {
        _trainerState.update { it.copy(mode = mode, evaluation = null) }
        loadNextTrainerSpot()
    }

    fun setTrainerStack(stackBb: Int) {
        _trainerState.update { it.copy(stackBb = stackBb, evaluation = null) }
        if (_trainerState.value.mode == TrainerMode.PREFLOP) {
            loadNextTrainerSpot()
        }
    }

    fun submitTrainerAction(action: TrainerAction) {
        val st = _trainerState.value
        if (st.evaluation != null || st.isLoading) return
        val eval = GtoTrainerEngine.evaluate(st.currentSpot, action)
        val ok = eval.grade != GradeResult.INACCURATE
        val nextStreak = if (ok) st.currentStreak + 1 else 0
        _trainerState.update {
            it.copy(
                evaluation = eval,
                totalPlayed = it.totalPlayed + 1,
                optimalCount = if (eval.grade == GradeResult.OPTIMAL) it.optimalCount + 1 else it.optimalCount,
                mixedCount = if (eval.grade == GradeResult.MIXED) it.mixedCount + 1 else it.mixedCount,
                currentStreak = nextStreak,
                bestStreak = maxOf(it.bestStreak, nextStreak)
            )
        }
    }

    fun loadNextTrainerSpot() {
        val st = _trainerState.value
        _trainerState.update { it.copy(isLoading = true, evaluation = null) }
        viewModelScope.launch {
            val spot = withContext(Dispatchers.Default) {
                if (st.mode == TrainerMode.PREFLOP) {
                    HoldemDatabase.ensureSeeded(db)
                    val entity = dao.getRandomPlayableSpot(st.stackBb) ?: dao.getAnyRandomSpot()
                    if (entity != null) GtoTrainerEngine.fromPreflopEntity(entity)
                    else GtoTrainerEngine.generatePreflopSpot(st.stackBb)
                } else {
                    GtoTrainerEngine.generateRiverCfrSpot()
                }
            }
            _trainerState.update { it.copy(isLoading = false, currentSpot = spot) }
        }
    }

    // ---- Card Picker (shared for Simulator Board & River Solver Board) ----

    fun openBoardPicker(target: BoardPickerTarget) {
        _pickerTarget.value = target
    }

    fun closeBoardPicker() {
        _pickerTarget.value = null
    }

    fun usedCardsForPicker(): Set<Int> {
        val target = _pickerTarget.value ?: return emptySet()
        return if (target.name.startsWith("SIM_")) {
            val idx = target.name.last().digitToInt() - 1
            _simState.value.boardCards.mapIndexedNotNull { i, c -> if (i == idx) null else c.id }.toSet()
        } else {
            val idx = target.name.last().digitToInt() - 1
            _riverState.value.boardCards.mapIndexedNotNull { i, c -> if (i == idx) null else c.id }.toSet()
        }
    }

    fun pickBoardCard(card: Card) {
        val target = _pickerTarget.value ?: return
        _pickerTarget.value = null
        if (target.name.startsWith("SIM_")) {
            val idx = target.name.last().digitToInt() - 1
            val list = _simState.value.boardCards.toMutableList()
            if (idx < list.size) list[idx] = card else list.add(card)
            _simState.update { it.copy(boardCards = list) }
            runMonteCarloSimulation()
        } else {
            val idx = target.name.last().digitToInt() - 1
            val list = _riverState.value.boardCards.toMutableList()
            if (idx < list.size) list[idx] = card else if (list.size < 5) list.add(card)
            _riverState.update { it.copy(boardCards = list) }
            if (list.size == 5) runRiverSolver()
        }
    }

    // ---- Tab 3: 승률 시뮬레이터 (500,000-trial NDK Monte Carlo) ----

    fun updateSimHeroRange(text: String) {
        _simState.update { it.copy(heroRangeText = text, errorMessage = null) }
    }

    fun updateSimVillainRange(text: String) {
        _simState.update { it.copy(villainRangeText = text, errorMessage = null) }
    }

    fun selectSimSpot(spot: PostflopSpot) {
        _simState.update { it.copy(postflopSpot = spot) }
        runMonteCarloSimulation()
    }

    fun applySimBoardPreset(code: String) {
        val next = when (code) {
            "CLEAR" -> emptyList()
            "DRY" -> listOf("As", "7d", "2c").map(Card::parse)
            "WET" -> listOf("Jh", "Th", "8s").map(Card::parse)
            "MONO" -> listOf("Qs", "9s", "4s").map(Card::parse)
            else -> Card.FULL_DECK.shuffled().take(3)
        }
        _simState.update { it.copy(boardCards = next, errorMessage = null) }
        runMonteCarloSimulation()
    }

    fun addSimTurnRiver() {
        val cur = _simState.value.boardCards
        if (cur.size >= 5) return
        val used = cur.map { it.id }.toSet()
        val need = if (cur.size < 3) 3 - cur.size else 1
        val added = Card.FULL_DECK.filter { it.id !in used }.shuffled().take(need)
        _simState.update { it.copy(boardCards = cur + added) }
        runMonteCarloSimulation()
    }

    fun trimSimBoard() {
        val cur = _simState.value.boardCards
        if (cur.isEmpty()) return
        val nextSize = if (cur.size <= 3) 0 else cur.size - 1
        _simState.update { it.copy(boardCards = cur.take(nextSize)) }
        runMonteCarloSimulation()
    }

    fun runMonteCarloSimulation() {
        val st = _simState.value
        val boardMask = st.boardCards.map { it.id }.toSet()
        val hParsed = RangeParser.parse(st.heroRangeText, boardMask)
        val vParsed = RangeParser.parse(st.villainRangeText, boardMask)

        if (hParsed.combos.isEmpty()) {
            _simState.update { it.copy(errorMessage = "Hero 레인지가 비었거나 보드와 충돌합니다. (예: AA, AKs, AsKd)") }
            return
        }
        if (vParsed.combos.isEmpty()) {
            _simState.update { it.copy(errorMessage = "Villain 레인지가 비었거나 보드와 충돌합니다. (예: QQ+, AKs)") }
            return
        }

        _simState.update {
            it.copy(
                isRunning = true,
                errorMessage = null,
                heroComboCount = hParsed.combos.size,
                villainComboCount = vParsed.combos.size
            )
        }

        viewModelScope.launch {
            val out = withContext(Dispatchers.Default) {
                HoldemNativeBridge.simulateEquity(
                    heroCombos = hParsed.combos,
                    villainCombos = vParsed.combos,
                    board = st.boardCards,
                    trials = 500_000
                )
            }
            val advice = if (st.boardCards.size >= 3) {
                PostflopGtoAdvisor.advise(
                    hero = hParsed.combos.first(),
                    board = st.boardCards,
                    spot = st.postflopSpot,
                    equityPct = out.heroEquityPct
                )
            } else null

            _simState.update {
                it.copy(
                    isRunning = false,
                    equityOutput = out,
                    postflopAdvice = advice,
                    errorMessage = if (out.validTrials == 0) "Hero와 Villain 카드가 모두 충돌하여 계산할 수 없습니다." else null
                )
            }
        }
    }

    // ---- Tab 4: 리버 솔버 (NDK Vectorized CFR+) ----

    fun updateRiverOopRange(text: String) {
        _riverState.update { it.copy(oopRangeText = text, errorMessage = null) }
    }

    fun updateRiverIpRange(text: String) {
        _riverState.update { it.copy(ipRangeText = text, errorMessage = null) }
    }

    fun updateRiverPot(text: String) {
        _riverState.update { it.copy(potText = text.filter { ch -> ch.isDigit() || ch == '.' }) }
    }

    fun updateRiverStack(text: String) {
        _riverState.update { it.copy(stackText = text.filter { ch -> ch.isDigit() || ch == '.' }) }
    }

    fun selectRiverBetFrac(frac: Double) {
        _riverState.update { it.copy(betFrac = frac) }
        runRiverSolver()
    }

    fun setRiverViewPlayer(showIp: Boolean) {
        _riverState.update { it.copy(showIpTab = showIp) }
    }

    fun randomizeRiverBoard() {
        val board = Card.FULL_DECK.shuffled().take(5)
        _riverState.update { it.copy(boardCards = board) }
        runRiverSolver()
    }

    fun runRiverSolver() {
        val st = _riverState.value
        if (st.boardCards.size != 5) {
            _riverState.update { it.copy(errorMessage = "리버 보드 5장을 모두 선택하세요.") }
            return
        }
        val pot = st.potText.toDoubleOrNull()?.coerceIn(1.0, 10000.0) ?: 18.0
        val stack = st.stackText.toDoubleOrNull()?.coerceIn(1.0, 10000.0) ?: 50.0
        val boardMask = st.boardCards.map { it.id }.toSet()

        val oopParsed = RangeParser.parse(st.oopRangeText, boardMask)
        val ipParsed = RangeParser.parse(st.ipRangeText, boardMask)

        if (oopParsed.combos.isEmpty() || ipParsed.combos.isEmpty()) {
            _riverState.update { it.copy(errorMessage = "OOP 또는 IP 레인지에 유효한 콤보가 없습니다.") }
            return
        }

        _riverState.update { it.copy(isSolving = true, errorMessage = null) }
        viewModelScope.launch {
            val res = withContext(Dispatchers.Default) {
                HoldemNativeBridge.solveRiverCfr(
                    board = st.boardCards,
                    oopCombos = oopParsed.combos.take(120),
                    ipCombos = ipParsed.combos.take(120),
                    potSize = pot,
                    effectiveStack = stack,
                    betFraction = st.betFrac,
                    iterations = 800
                )
            }
            _riverState.update {
                it.copy(
                    isSolving = false,
                    solverOutput = res,
                    errorMessage = if (res.oopStrategies.isEmpty()) "유효한 OOP/IP 대결 조합이 없습니다." else null
                )
            }
        }
    }
}
