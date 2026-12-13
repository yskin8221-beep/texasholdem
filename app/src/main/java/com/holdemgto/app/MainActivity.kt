package com.holdemgto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.holdemgto.app.engine.HoldemNativeBridge
import com.holdemgto.app.ui.HoldemViewModel
import com.holdemgto.app.ui.components.CardPickerDialog
import com.holdemgto.app.ui.screens.RangeLookupScreen
import com.holdemgto.app.ui.screens.RiverSolverScreen
import com.holdemgto.app.ui.screens.SimulatorScreen
import com.holdemgto.app.ui.screens.TrainerScreen
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgSurface
import com.holdemgto.app.ui.theme.HoldemGtoTheme
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            HoldemGtoTheme {
                HoldemGtoApp()
            }
        }
    }
}

@Composable
fun HoldemGtoApp(vm: HoldemViewModel = viewModel()) {
    val tabTitles = listOf("GTO 검색", "실전 연습", "승률 시뮬", "리버 솔버")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showAboutDialog by rememberSaveable { mutableStateOf(false) }

    val rangeState by vm.rangeState.collectAsState()
    val trainerState by vm.trainerState.collectAsState()
    val simState by vm.simState.collectAsState()
    val riverState by vm.riverState.collectAsState()
    val pickerTarget by vm.pickerTarget.collectAsState()

    pickerTarget?.let {
        CardPickerDialog(
            title = "보드 카드 선택",
            disabledIds = vm.usedCardsForPicker(),
            onPick = vm::pickBoardCard,
            onDismiss = vm::closeBoardPicker
        )
    }

    if (showAboutDialog) {
        AboutAndPrivacyDialog(onDismiss = { showAboutDialog = false })
    }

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
                        Text(
                            text = if (HoldemNativeBridge.isNativeLoaded) "NDK C++17" else "JVM",
                            color = AccentGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(onClick = { showAboutDialog = true }) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = "앱 정보 및 개인정보처리방침",
                            tint = TextSecondary
                        )
                    }
                }
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = BgSurface,
                    contentColor = AccentEmerald,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = AccentEmerald
                        )
                    }
                ) {
                    tabTitles.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    text = title,
                                    fontSize = 12.sp,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == index) AccentEmerald else TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        )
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
            when (selectedTab) {
                0 -> RangeLookupScreen(
                    state = rangeState,
                    onSelectStack = vm::selectStack,
                    onSelectScenario = vm::selectScenario,
                    onSelectHero = vm::selectHeroPosition,
                    onSearchChange = vm::updateSearchQuery,
                    onSelectCell = vm::selectCell
                )
                1 -> TrainerScreen(
                    state = trainerState,
                    onSelectMode = vm::setTrainerMode,
                    onSelectStack = vm::setTrainerStack,
                    onAction = vm::submitTrainerAction,
                    onNextSpot = vm::loadNextTrainerSpot
                )
                2 -> SimulatorScreen(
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
                3 -> RiverSolverScreen(
                    state = riverState,
                    onOpenBoardPicker = vm::openBoardPicker,
                    onRandomBoard = vm::randomizeRiverBoard,
                    onOopRangeChange = vm::updateRiverOopRange,
                    onIpRangeChange = vm::updateRiverIpRange,
                    onPotChange = vm::updateRiverPot,
                    onStackChange = vm::updateRiverStack,
                    onBetFracSelect = vm::selectRiverBetFrac,
                    onPlayerViewChange = vm::setRiverViewPlayer,
                    onRunSolver = vm::runRiverSolver
                )
            }
        }
    }
}

@Composable
private fun AboutAndPrivacyDialog(onDismiss: () -> Unit) {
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
                    text = "교육 및 게임이론(GTO) 전략 분석 도구",
                    color = AccentEmerald,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = "• 본 앱은 실제 화폐 베팅, 환전, 온라인 멀티플레이 도박 기능이 전혀 없는 100% 오프라인 포커 수학 및 전략 학습 시뮬레이터입니다.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "개인정보 처리방침 (Privacy Policy)",
                    color = AccentGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = "• 본 앱은 사용자의 이름, 이메일, 위치, 기기 식별자, 사용 로그 등 어떠한 개인정보도 수집, 저장, 전송하지 않습니다.\n" +
                        "• 인터넷 권한(INTERNET)을 사용하지 않으며, 모든 GTO 범위 데이터와 시뮬레이션 연산은 기기 내부(Room DB 및 C++17 NDK)에서만 실행됩니다.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("확인", color = AccentEmerald, fontWeight = FontWeight.Bold)
            }
        }
    )
}
