package com.holdemgto.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.AppStrings
import android.content.Context
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.SavedRiverSolver
import com.holdemgto.app.data.SavedRiverSolvers
import com.holdemgto.app.data.SolverCombos
import com.holdemgto.app.data.SolverStartStreet
import com.holdemgto.app.data.TournamentPhase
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
    val betFracText: String = "75",
    val startStreet: SolverStartStreet = SolverStartStreet.RIVER,
    val phase: TournamentPhase = TournamentPhase.NORMAL,
    val usePreflopRanges: Boolean = false,
    val oopPosition: Position = Position.BB,
    val ipPosition: Position = Position.BTN,
    val oopStackText: String = "100",
    val ipStackText: String = "100",
    val completedBoardCards: List<Card> = emptyList(),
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

    // 저장된 리버 솔버 (앱 공용 prefs에 직렬화해 영속화한다)
    private val savedSolversPrefs by lazy {
        getApplication<Application>().getSharedPreferences("holdem_tabs", Context.MODE_PRIVATE)
    }
    private val _savedSolvers = MutableStateFlow<List<SavedRiverSolver>>(
        SavedRiverSolvers.decode(savedSolversPrefs.getString("saved_river_solvers", null))
    )
    val savedSolversState: StateFlow<List<SavedRiverSolver>> = _savedSolvers.asStateFlow()

    private fun persistSavedSolvers(list: List<SavedRiverSolver>) {
        savedSolversPrefs.edit()
            .putString("saved_river_solvers", SavedRiverSolvers.encode(list))
            .apply()
    }

    /** 현재 리버 솔버 설정+결과 요약을 저장한다 (솔버 결과가 있을 때만). */
    fun saveCurrentRiverSolver(name: String) {
        val st = _riverState.value
        val out = st.solverOutput ?: return
        val now = System.currentTimeMillis()
        val defaultName = "${st.boardCards.joinToString(" ") { it.shortCode }} · Pot ${st.potText}BB"
        val saved = SavedRiverSolver(
            id = now.toString(),
            name = name.trim().ifBlank { defaultName }.take(60),
            createdAtMillis = now,
            boardCodes = st.boardCards.map { it.shortCode },
            oopRange = st.oopRangeText,
            ipRange = st.ipRangeText,
            potText = st.potText,
            stackText = st.stackText,
            betFrac = st.betFrac,
            betSize = out.betSize,
            oopRangeEv = out.oopRangeEv,
            ipRangeEv = out.ipRangeEv,
            elapsedMs = out.elapsedMs,
            startStreet = st.startStreet,
            phase = st.phase,
            usePreflopRanges = st.usePreflopRanges,
            oopPositionName = st.oopPosition.name,
            ipPositionName = st.ipPosition.name,
            oopStackText = st.oopStackText,
            ipStackText = st.ipStackText,
            betFracText = st.betFracText
        )
        val next = listOf(saved) + _savedSolvers.value
        _savedSolvers.value = next
        persistSavedSolvers(next)
    }

    fun deleteSavedRiverSolver(id: String) {
        val next = _savedSolvers.value.filter { it.id != id }
        if (next.size == _savedSolvers.value.size) return
        _savedSolvers.value = next
        persistSavedSolvers(next)
    }

    /** 저장된 솔버의 설정을 복원하고 다시 계산한다. */
    fun loadSavedRiverSolver(saved: SavedRiverSolver) {
        val board = saved.boardCodes.mapNotNull { runCatching { Card.parse(it) }.getOrNull() }
        _riverState.update {
            it.copy(
                boardCards = board,
                oopRangeText = saved.oopRange,
                ipRangeText = saved.ipRange,
                potText = saved.potText,
                stackText = saved.stackText,
                betFrac = saved.betFrac,
                betFracText = saved.betFracText,
                startStreet = saved.startStreet,
                phase = saved.phase,
                usePreflopRanges = saved.usePreflopRanges,
                oopPosition = Position.entries.firstOrNull { p -> p.name == saved.oopPositionName } ?: Position.BB,
                ipPosition = Position.entries.firstOrNull { p -> p.name == saved.ipPositionName } ?: Position.BTN,
                oopStackText = saved.oopStackText,
                ipStackText = saved.ipStackText,
                completedBoardCards = emptyList(),
                solverOutput = null,
                errorMessage = null
            )
        }
        runRiverSolver()
    }

    // 시뮬레이터/리버 솔버의 첫 실행은 탭을 처음 열 때로 지연한다 (앱 시작 시 CPU 경합 방지).
    // 호출 스레드는 메인/UI 콜백으로 한정되므로 별도 동기화 없이 플래그를 사용한다.
    private var simulatorStarted = false
    private var riverSolverStarted = false

    // 엔진 해설/오류 메시지를 만들 때 쓰는 현재 언어. MainActivity가 언어 변경 시 setLanguage로 알린다.
    private var currentLanguage: AppLanguage = AppLanguage.KO

    // 직전 트레이너 스팟 서명. 같은 문제 반복을 막는다.
    private var lastTrainerSignature: String? = null

    private fun strings(): AppStrings = AppStrings.forLanguage(currentLanguage)

    /**
     * 화면 언어 변경 시 이미 만들어진 설명 문구들을 새 언어로 재생성한다.
     * - 레인지 셀 노트: Room 셀에서 구조화 정보로 재생성 (loadMatrixFromRoom)
     * - 트레이너 스팟: 새 프롬프트/해설로 교체 (점수는 유지)
     * - 시뮬레이터 어드바이저: 기존 에퀴티 결과로 해설만 재생성 (500k 재계산 없음)
     * - 오류 메시지: 문구 언어가 섞이지 않도록 비운다
     */
    fun setLanguage(language: AppLanguage) {
        if (language == currentLanguage) return
        currentLanguage = language
        _simState.update { it.copy(errorMessage = null) }
        _riverState.update { it.copy(errorMessage = null) }

        val rs = _rangeState.value
        if (rs.matrix.isNotEmpty()) {
            loadMatrixFromRoom(rs.stackBb, rs.scenario, rs.heroPosition)
        }
        loadNextTrainerSpot()

        val sim = _simState.value
        val out = sim.equityOutput
        if (out != null && sim.boardCards.size >= 3) {
            val mask = sim.boardCards.map { it.id }.toSet()
            val heroCombo = RangeParser.parse(sim.heroRangeText, mask).combos.firstOrNull()
            if (heroCombo != null) {
                val advice = PostflopGtoAdvisor.advise(
                    hero = heroCombo,
                    board = sim.boardCards,
                    spot = sim.postflopSpot,
                    equityPct = out.heroEquityPct,
                    strings = strings()
                )
                _simState.update { it.copy(postflopAdvice = advice) }
            }
        }
    }

    fun ensureSimulatorStarted() {
        if (!simulatorStarted) runMonteCarloSimulation()
    }

    fun ensureRiverStarted() {
        if (!riverSolverStarted) runRiverSolver()
    }

    init {
        // Seed Room DB (3,042 spots) and initialize range/trainer screens.
        // 무거운 몬테카를로(50만 회)와 리버 CFR+(800회)은 시작 시점에 돌리지 않고
        // 각 탭을 처음 열 때 ensure*Started()로 지연 실행한다.
        viewModelScope.launch {
            val count = withContext(Dispatchers.IO) { HoldemDatabase.ensureSeeded(db) }
            _rangeState.update { it.copy(dbSpotCount = count) }
            loadMatrixFromRoom(100, PreflopScenario.RFI, Position.BTN)
            loadNextTrainerSpot()
        }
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
                val villain = GtoPreflopRepository.getDefaultVillain(scenario, hero)
                entities.map { entity ->
                    entity.toHandCell(
                        GtoPreflopRepository.localizedNote(
                            scenario, hero, villain, stackBb, entity.handLabel,
                            HandType.valueOf(entity.handType),
                            ActionFreq.normalized(entity.raiseFreq, entity.callFreq),
                            currentLanguage
                        )
                    )
                }
            } else {
                GtoPreflopRepository.getMatrix(scenario, hero, stackBb = stackBb, language = currentLanguage)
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

    private fun PreflopSpotEntity.toHandCell(localizedNote: String): HandCell = HandCell(
        row = row,
        col = col,
        label = handLabel,
        highRank = Rank.fromIdx(highRankIdx),
        lowRank = Rank.fromIdx(lowRankIdx),
        handType = HandType.valueOf(handType),
        freq = ActionFreq.normalized(raiseFreq, callFreq),
        note = localizedNote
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
                suspend fun generateOnce(): TrainerSpot {
                    return if (st.mode == TrainerMode.PREFLOP) {
                        // DB 스팟(기본 상대)과 생성형 스팟(무작위 상대)을 섞어 문제 다양성을 높인다.
                        if (kotlin.random.Random.nextFloat() < 0.30f) {
                            GtoTrainerEngine.generatePreflopSpot(st.stackBb, language = currentLanguage)
                        } else {
                            HoldemDatabase.ensureSeeded(db)
                            val entity = dao.getRandomPlayableSpot(st.stackBb) ?: dao.getAnyRandomSpot()
                            if (entity != null) {
                                GtoTrainerEngine.fromPreflopEntity(entity, language = currentLanguage)
                            } else {
                                GtoTrainerEngine.generatePreflopSpot(st.stackBb, language = currentLanguage)
                            }
                        }
                    } else {
                        GtoTrainerEngine.generateRiverCfrSpot(language = currentLanguage)
                    }
                }
                var generated = generateOnce()
                var attempts = 0
                // 직전 문제와 완전히 같은 스팟이 반복되면 최대 2회까지 다시 뽑는다.
                while (trainerSignature(generated) == lastTrainerSignature && attempts < 2) {
                    generated = generateOnce()
                    attempts++
                }
                lastTrainerSignature = trainerSignature(generated)
                generated
            }
            _trainerState.update { it.copy(isLoading = false, currentSpot = spot) }
        }
    }

    private fun trainerSignature(spot: TrainerSpot): String =
        "${spot.mode}|${spot.heroPosition}|${spot.villainPosition}|${spot.scenario}|${spot.handLabel}|" +
            spot.boardCards.joinToString(",") { it.id.toString() }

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
            _simState.update { it.copy(errorMessage = strings().simErrorHeroRange) }
            return
        }
        if (vParsed.combos.isEmpty()) {
            _simState.update { it.copy(errorMessage = strings().simErrorVillainRange) }
            return
        }

        simulatorStarted = true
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
                    equityPct = out.heroEquityPct,
                    strings = strings()
                )
            } else null

            _simState.update {
                it.copy(
                    isRunning = false,
                    equityOutput = out,
                    postflopAdvice = advice,
                    errorMessage = if (out.validTrials == 0) strings().simErrorConflict else null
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
        _riverState.update { it.copy(betFrac = frac, betFracText = (frac * 100).toInt().toString()) }
        runRiverSolver()
    }

    /** 벳 크기 % 직접 입력 (1~300%로 캡: 오버벳까지 허용). */
    fun updateRiverBetPercent(text: String) {
        val digits = text.filter { it.isDigit() }.take(3)
        val pct = digits.toIntOrNull() ?: 75
        _riverState.update {
            it.copy(betFracText = digits, betFrac = (pct / 100.0).coerceIn(0.01, 3.0))
        }
    }

    fun setSolverStartStreet(street: SolverStartStreet) {
        _riverState.update { it.copy(startStreet = street, completedBoardCards = emptyList()) }
    }

    fun setTournamentPhase(phase: TournamentPhase) {
        _riverState.update { it.copy(phase = phase) }
    }

    fun setUsePreflopRanges(use: Boolean) {
        _riverState.update { it.copy(usePreflopRanges = use) }
    }

    fun setOopPosition(position: Position) {
        _riverState.update { it.copy(oopPosition = position) }
    }

    fun setIpPosition(position: Position) {
        _riverState.update { it.copy(ipPosition = position) }
    }

    fun updateOopStackText(text: String) {
        _riverState.update { it.copy(oopStackText = text.filter { it.isDigit() }.take(4)) }
    }

    fun updateIpStackText(text: String) {
        _riverState.update { it.copy(ipStackText = text.filter { it.isDigit() }.take(4)) }
    }

    fun setRiverViewPlayer(showIp: Boolean) {
        _riverState.update { it.copy(showIpTab = showIp) }
    }

    fun randomizeRiverBoard() {
        // 프리플랍 시작에서는 보드를 비우고 완성 샘플링에 맡긴다.
        if (_riverState.value.startStreet == SolverStartStreet.PREFLOP) {
            _riverState.update { it.copy(boardCards = emptyList()) }
        } else {
            val board = Card.FULL_DECK.shuffled().take(5)
            _riverState.update { it.copy(boardCards = board) }
        }
        runRiverSolver()
    }

    fun runRiverSolver() {
        val st = _riverState.value
        val required = when (st.startStreet) {
            SolverStartStreet.PREFLOP -> 0
            SolverStartStreet.FLOP -> 3
            SolverStartStreet.TURN -> 4
            SolverStartStreet.RIVER -> 5
        }
        if (st.boardCards.size < required) {
            _riverState.update {
                it.copy(errorMessage = String.format(strings().solverErrorBoardNeedTemplate, required))
            }
            return
        }
        // 프리플랍/플랍/턴 시작이면 남은 보드를 무작위로 완성해 리버까지 진행한다.
        val usedIds = st.boardCards.map { it.id }.toSet()
        val completion = if (st.boardCards.size < 5) {
            Card.FULL_DECK.filter { it.id !in usedIds }.shuffled().take(5 - st.boardCards.size)
        } else {
            emptyList()
        }
        val boardForSolve = st.boardCards + completion

        // BB 캡은 사실상 무제한(1~10000)으로 두고 편집을 그대로 반영한다.
        val pot = st.potText.toDoubleOrNull()?.coerceIn(1.0, 10000.0) ?: 18.0
        val stack = st.stackText.toDoubleOrNull()?.coerceIn(1.0, 10000.0) ?: 50.0

        // 프리플랍부터: 포지션 기반 GTO 레인지를 도출해 텍스트를 채운 뒤 계산한다.
        var oopRangeText = st.oopRangeText
        var ipRangeText = st.ipRangeText
        if (st.startStreet == SolverStartStreet.PREFLOP && st.usePreflopRanges) {
            val oopStack = st.oopStackText.toIntOrNull() ?: 100
            val ipStack = st.ipStackText.toIntOrNull() ?: 100
            val effStack = minOf(oopStack, ipStack).coerceIn(5, 500)
            fun derive(scenario: PreflopScenario, hero: Position, villain: Position?): String =
                GtoPreflopRepository.getMatrix(scenario, hero, villain, effStack, currentLanguage)
                    .filter { it.freq.vpip >= 0.5f }
                    .joinToString(", ") { it.label }
            // OOP는 수비자, IP는 오픈한 쪽으로 본다.
            oopRangeText = derive(PreflopScenario.VS_RFI, st.oopPosition, st.ipPosition)
            ipRangeText = derive(PreflopScenario.RFI, st.ipPosition, null)
        }

        val boardMask = boardForSolve.map { it.id }.toSet()
        val oopParsed = RangeParser.parse(oopRangeText, boardMask)
        val ipParsed = RangeParser.parse(ipRangeText, boardMask)

        if (oopParsed.combos.isEmpty() || ipParsed.combos.isEmpty()) {
            _riverState.update {
                it.copy(
                    errorMessage = strings().riverErrorRangeEmpty,
                    oopRangeText = oopRangeText,
                    ipRangeText = ipRangeText,
                    completedBoardCards = boardForSolve
                )
            }
            return
        }

        // 버블/하드버블 ICM 근사 필터
        val oopCombos = SolverCombos.filterByPhase(oopParsed.combos, boardForSolve, st.phase).take(120)
        val ipCombos = SolverCombos.filterByPhase(ipParsed.combos, boardForSolve, st.phase).take(120)

        riverSolverStarted = true
        _riverState.update {
            it.copy(
                isSolving = true,
                errorMessage = null,
                oopRangeText = oopRangeText,
                ipRangeText = ipRangeText,
                completedBoardCards = boardForSolve
            )
        }
        viewModelScope.launch {
            val res = withContext(Dispatchers.Default) {
                HoldemNativeBridge.solveRiverCfr(
                    board = boardForSolve,
                    oopCombos = oopCombos,
                    ipCombos = ipCombos,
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
                    errorMessage = if (res.oopStrategies.isEmpty()) strings().riverErrorNoMatchup else null
                )
            }
        }
    }
}
