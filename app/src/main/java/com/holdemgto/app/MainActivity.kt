package com.holdemgto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlin.math.roundToInt
import androidx.lifecycle.viewmodel.compose.viewModel
import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.model.AppTab
import com.holdemgto.app.model.TabOrder
import com.holdemgto.app.ui.HoldemViewModel
import com.holdemgto.app.ui.components.CardPickerDialog
import com.holdemgto.app.ui.screens.GlossaryScreen
import com.holdemgto.app.ui.screens.PotOddsScreen
import com.holdemgto.app.ui.screens.RangeLookupScreen
import com.holdemgto.app.ui.screens.RiverSolverScreen
import com.holdemgto.app.ui.screens.SimulatorScreen
import com.holdemgto.app.ui.screens.TrainerScreen
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BgSurface
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.HoldemGtoTheme
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {

    companion object {
        const val EXTRA_START_TAB = "start_tab"
        private const val PREFS_NAME = "holdem_tabs"
        private const val PREF_TAB_ORDER = "tab_order"
        private const val PREF_LANGUAGE = "language_code"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        // 데스크탑 QA용: adb로 특정 탭부터 열 수 있다 (값은 '현재 탭 순서 기준 위치' 0부터).
        //   adb shell am start -n io.holdemgto.solver/com.holdemgto.app.MainActivity --ei start_tab 4
        val startTab = intent?.getIntExtra(EXTRA_START_TAB, 0) ?: 0
        // 탭 순서(드래그 편집 결과)와 언어를 SharedPreferences에 저장해 재실행 시 복원한다.
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val initialOrder = TabOrder.decode(prefs.getString(PREF_TAB_ORDER, null))
        val initialLanguage = AppLanguage.fromCode(prefs.getString(PREF_LANGUAGE, null))
        setContent {
            HoldemGtoTheme {
                HoldemGtoApp(
                    initialTab = startTab,
                    initialOrder = initialOrder,
                    initialLanguage = initialLanguage,
                    onOrderChanged = { order ->
                        prefs.edit().putString(PREF_TAB_ORDER, TabOrder.encode(order)).apply()
                    },
                    onLanguageChanged = { lang ->
                        prefs.edit().putString(PREF_LANGUAGE, lang.code).apply()
                    }
                )
            }
        }
    }
}

@Composable
fun HoldemGtoApp(
    vm: HoldemViewModel = viewModel(),
    initialTab: Int = 0,
    initialOrder: List<AppTab> = TabOrder.DEFAULT_ORDER,
    initialLanguage: AppLanguage = AppLanguage.KO,
    onOrderChanged: (List<AppTab>) -> Unit = {},
    onLanguageChanged: (AppLanguage) -> Unit = {}
) {
    // 탭 순서와 선택 탭은 enum 기준으로 관리한다 (인덱스가 바뀌어도 선택이 유지됨).
    var tabOrder by remember { mutableStateOf(initialOrder) }
    var selectedTabName by rememberSaveable {
        mutableStateOf((initialOrder.getOrNull(initialTab) ?: AppTab.RANGE).name)
    }
    val selectedTab = AppTab.entries.firstOrNull { it.name == selectedTabName } ?: AppTab.RANGE
    var editMode by rememberSaveable { mutableStateOf(false) }
    var showAboutDialog by rememberSaveable { mutableStateOf(false) }
    var language by remember { mutableStateOf(initialLanguage) }
    var showLanguageDialog by rememberSaveable { mutableStateOf(false) }
    val strings = AppStrings.forLanguage(language)

    // 엔진 해설/노트 문구는 ViewModel이 생성하므로 언어 변경을 알려 재생성시킨다.
    LaunchedEffect(language) { vm.setLanguage(language) }

    fun applyOrder(next: List<AppTab>) {
        if (next == tabOrder) return
        tabOrder = next
        onOrderChanged(next)
    }

    // 각 탭의 상태는 해당 탭 콘텐츠 안에서만 수집한다 (키 입력 등 상태 변경 시
    // 상단바/탭바까지 리컴포지션되지 않도록).
    val pickerTarget by vm.pickerTarget.collectAsState()

    pickerTarget?.let {
        CardPickerDialog(
            title = strings.boardCardPickTitle,
            disabledIds = vm.usedCardsForPicker(),
            onPick = vm::pickBoardCard,
            onDismiss = vm::closeBoardPicker
        )
    }

    if (showAboutDialog) {
        AboutAndPrivacyDialog(strings = strings, onDismiss = { showAboutDialog = false })
    }

    if (showLanguageDialog) {
        LanguageSettingDialog(
            strings = strings,
            current = language,
            onSelect = { selected ->
                language = selected
                onLanguageChanged(selected)
                showLanguageDialog = false
            },
            onDismiss = { showLanguageDialog = false }
        )
    }

    CompositionLocalProvider(LocalAppStrings provides strings) {
    Scaffold(
        containerColor = BgDeep,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(
                modifier = Modifier
                    .background(BgSurface)
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Holdem GTO",
                            color = TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = BgElevated,
                            border = BorderStroke(1.dp, BorderSubtle),
                            modifier = Modifier.clickable { showLanguageDialog = true }
                        ) {
                            Text(
                                text = "🌐 ${language.shortLabel}",
                                color = AccentGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                        Text(
                            text = if (editMode) strings.done else strings.editOrder,
                            color = if (editMode) AccentEmerald else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { editMode = !editMode }
                                .padding(horizontal = 8.dp, vertical = 8.dp)
                        )
                        IconButton(onClick = { showAboutDialog = true }) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = strings.appInfoContentDescription,
                                tint = TextSecondary
                            )
                        }
                    }
                }
                if (editMode) {
                    ReorderableTabBar(
                        order = tabOrder,
                        selected = selectedTab,
                        onMove = { from, to -> applyOrder(TabOrder.moved(tabOrder, from, to)) },
                        onSelect = { tab -> selectedTabName = tab.name }
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.editHint,
                            color = TextMuted,
                            fontSize = 10.sp
                        )
                        Text(
                            text = strings.resetOrder,
                            color = AccentGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { applyOrder(TabOrder.DEFAULT_ORDER) }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                } else {
                    val selectedIndex = tabOrder.indexOf(selectedTab).coerceAtLeast(0)
                    // 커스텀 LazyRow 탭바: ScrollableTabRow의 기본 edgePadding(52dp) 때문에
                    // 맨 앞으로 스크롤해도 첫 탭 왼쪽에 빈 공간이 생기던 문제를 contentPadding=0으로 제거한다.
                    // LazyRow라 화면에 보이는 탭만 합성되어 가로 스크롤도 가볍다.
                    val tabListState = rememberLazyListState()
                    LaunchedEffect(selectedIndex, tabOrder) {
                        tabListState.animateScrollToItem(selectedIndex)
                    }
                    LazyRow(
                        state = tabListState,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(0.dp),
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        items(tabOrder, key = { it.name }) { tab ->
                            val isSelected = selectedTab == tab
                            Box(
                                modifier = Modifier
                                    .widthIn(min = 88.dp)
                                    .height(46.dp)
                                    .clickable { selectedTabName = tab.name },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = strings.tabTitle(tab),
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) AccentEmerald else TextSecondary,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 10.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .fillMaxWidth()
                                        .height(2.dp)
                                        .background(if (isSelected) AccentEmerald else Color.Transparent)
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding()
        ) {
            // 시뮬레이터/리버 솔버의 무거운 첫 계산은 탭을 처음 열 때만 실행한다.
            LaunchedEffect(selectedTab) {
                when (selectedTab) {
                    AppTab.SIMULATOR -> vm.ensureSimulatorStarted()
                    AppTab.RIVER -> vm.ensureRiverStarted()
                    else -> Unit
                }
            }
            when (selectedTab) {
                AppTab.RANGE -> {
                    val rangeState by vm.rangeState.collectAsState()
                    RangeLookupScreen(
                        state = rangeState,
                        onSelectStack = vm::selectStack,
                        onSelectScenario = vm::selectScenario,
                        onSelectHero = vm::selectHeroPosition,
                        onSearchChange = vm::updateSearchQuery,
                        onSelectCell = vm::selectCell
                    )
                }
                AppTab.TRAINER -> {
                    val trainerState by vm.trainerState.collectAsState()
                    TrainerScreen(
                        state = trainerState,
                        onSelectMode = vm::setTrainerMode,
                        onSelectStack = vm::setTrainerStack,
                        onAction = vm::submitTrainerAction,
                        onNextSpot = vm::loadNextTrainerSpot
                    )
                }
                AppTab.SIMULATOR -> {
                    val simState by vm.simState.collectAsState()
                    SimulatorScreen(
                        state = simState,
                        onHeroRangeChange = vm::updateSimHeroRange,
                        onVillainRangeChange = vm::updateSimVillainRange,
                        onOpenBoardPicker = vm::openBoardPicker,
                        onApplyBoardPreset = vm::applySimBoardPreset,
                        onAddTurnRiver = vm::addSimTurnRiver,
                        onTrimBoard = vm::trimSimBoard,
                        onSelectSpot = vm::selectSimSpot,
                        onRunSimulation = vm::runMonteCarloSimulation
                    )
                }
                AppTab.RIVER -> {
                    val riverState by vm.riverState.collectAsState()
                    val savedSolvers by vm.savedSolversState.collectAsState()
                    RiverSolverScreen(
                        state = riverState,
                        onOpenBoardPicker = vm::openBoardPicker,
                        onRandomBoard = vm::randomizeRiverBoard,
                        onOopRangeChange = vm::updateRiverOopRange,
                        onIpRangeChange = vm::updateRiverIpRange,
                        onPotChange = vm::updateRiverPot,
                        onStackChange = vm::updateRiverStack,
                        onBetFracSelect = vm::selectRiverBetFrac,
                        onPlayerViewChange = vm::setRiverViewPlayer,
                        onRunSolver = vm::runRiverSolver,
                        onStartStreetChange = vm::setSolverStartStreet,
                        onPhaseChange = vm::setTournamentPhase,
                        onUsePreflopRangesChange = vm::setUsePreflopRanges,
                        onOopPositionChange = vm::setOopPosition,
                        onIpPositionChange = vm::setIpPosition,
                        onOopStackChange = vm::updateOopStackText,
                        onIpStackChange = vm::updateIpStackText,
                        onBetPercentChange = vm::updateRiverBetPercent,
                        savedSolvers = savedSolvers,
                        onSaveSolver = vm::saveCurrentRiverSolver,
                        onLoadSolver = vm::loadSavedRiverSolver,
                        onDeleteSolver = vm::deleteSavedRiverSolver
                    )
                }
                AppTab.GLOSSARY -> GlossaryScreen()
                AppTab.POT_ODDS -> PotOddsScreen(modifier = Modifier.fillMaxSize())
            }
        }
    }
    }
}

/**
 * 편집 모드용 탭 순서 바.
 *
 * - 탭을 좌우로 드래그하면 이웃 탭과 실시간 교체된다 (드래그 오프셋이 탭 너비의 절반을 넘을 때).
 * - 드래그가 어려운 환경을 위해 ‹ › 버튼으로도 한 칸씩 이동할 수 있다.
 * - 모든 이동은 호출자(onMove)를 통해 즉시 저장된다.
 *
 * 제스처는 Row 컨테이너 하나에서 처리한다. 탭별 pointerInput은 순서가 바뀌는 순간
 * 키가 바뀌어 진행 중인 드래그가 취소될 수 있으므로, 컨테이너에서 시작점을 계산해 추적한다.
 */
@Composable
private fun ReorderableTabBar(
    order: List<AppTab>,
    selected: AppTab,
    onMove: (Int, Int) -> Unit,
    onSelect: (AppTab) -> Unit
) {
    val currentOrder by rememberUpdatedState(order)
    val strings = LocalAppStrings.current
    val density = LocalDensity.current
    val horizontalPaddingPx = with(density) { 4.dp.toPx() }
    val spacingPx = with(density) { 4.dp.toPx() }

    var dragging by remember { mutableStateOf<AppTab?>(null) }
    var dragOffsetX by remember { mutableFloatStateOf(0f) }
    var tabWidthPx by remember { mutableFloatStateOf(0f) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .onSizeChanged { size ->
                if (currentOrder.isNotEmpty()) {
                    val totalSpacing = spacingPx * (currentOrder.size - 1)
                    tabWidthPx = ((size.width - horizontalPaddingPx * 2 - totalSpacing) / currentOrder.size)
                        .coerceAtLeast(1f)
                }
            }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        val width = tabWidthPx
                        if (width > 0f) {
                            val step = width + spacingPx
                            val idx = ((offset.x - horizontalPaddingPx) / step)
                                .toInt()
                                .coerceIn(0, currentOrder.lastIndex)
                            dragging = currentOrder[idx]
                            dragOffsetX = 0f
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        val dragTab = dragging ?: return@detectDragGestures
                        val width = tabWidthPx.takeIf { it > 0f } ?: return@detectDragGestures
                        dragOffsetX += dragAmount.x
                        var currentIndex = currentOrder.indexOf(dragTab)
                        if (currentIndex < 0) return@detectDragGestures
                        while (dragOffsetX > width / 2f && currentIndex < currentOrder.lastIndex) {
                            onMove(currentIndex, currentIndex + 1)
                            dragOffsetX -= width + spacingPx
                            currentIndex++
                        }
                        while (dragOffsetX < -width / 2f && currentIndex > 0) {
                            onMove(currentIndex, currentIndex - 1)
                            dragOffsetX += width + spacingPx
                            currentIndex--
                        }
                    },
                    onDragEnd = {
                        dragging = null
                        dragOffsetX = 0f
                    },
                    onDragCancel = {
                        dragging = null
                        dragOffsetX = 0f
                    }
                )
            }
            .padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        order.forEachIndexed { index, tab ->
            val isDragging = dragging == tab
            val isSelected = tab == selected
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = when {
                    isDragging -> AccentGold.copy(alpha = 0.28f)
                    isSelected -> AccentEmerald.copy(alpha = 0.20f)
                    else -> BgElevated
                },
                border = BorderStroke(
                    1.dp,
                    when {
                        isDragging -> AccentGold
                        isSelected -> AccentEmerald
                        else -> BorderSubtle
                    }
                ),
                modifier = Modifier
                    .weight(1f)
                    .zIndex(if (isDragging) 1f else 0f)
                    .offset { IntOffset(if (isDragging) dragOffsetX.roundToInt() else 0, 0) }
                    .clickable { onSelect(tab) }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 2.dp, vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "≡ ${strings.tabTitle(tab)}",
                        color = when {
                            isDragging -> AccentGold
                            isSelected -> AccentEmerald
                            else -> TextSecondary
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        textAlign = TextAlign.Center
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "‹",
                            color = if (index > 0) TextPrimary else TextMuted.copy(alpha = 0.4f),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable(enabled = index > 0) {
                                    onMove(index, index - 1)
                                    onSelect(tab)
                                }
                                .padding(horizontal = 6.dp, vertical = 1.dp)
                        )
                        Text(
                            text = "›",
                            color = if (index < order.lastIndex) TextPrimary else TextMuted.copy(alpha = 0.4f),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable(enabled = index < order.lastIndex) {
                                    onMove(index, index + 1)
                                    onSelect(tab)
                                }
                                .padding(horizontal = 6.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageSettingDialog(
    strings: AppStrings,
    current: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = BgCard,
        title = {
            Text(
                text = strings.languageTitle,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(strings.languageDesc, color = TextSecondary, fontSize = 12.sp, lineHeight = 17.sp)
                AppLanguage.entries.forEach { lang ->
                    val selected = lang == current
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) AccentEmerald.copy(alpha = 0.18f) else BgElevated,
                        border = BorderStroke(1.dp, if (selected) AccentEmerald else BorderSubtle),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(lang) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = lang.nativeLabel,
                                color = if (selected) AccentEmerald else TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                            if (selected) {
                                Text("✓", color = AccentEmerald, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.close, color = AccentEmerald, fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
private fun AboutAndPrivacyDialog(strings: AppStrings, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = BgCard,
        title = {
            Text(
                text = "Holdem GTO v${BuildConfig.VERSION_NAME}",
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = strings.aboutIntro,
                    color = AccentEmerald,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = strings.aboutBody1,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = strings.aboutDisclaimerTitle,
                    color = AccentGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = strings.aboutDisclaimerBody,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = strings.aboutPrivacyTitle,
                    color = AccentEmerald,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = strings.aboutPrivacyBody,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.ok, color = AccentEmerald, fontWeight = FontWeight.Bold)
            }
        }
    )
}
