package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.engine.GradeResult
import com.holdemgto.app.engine.TrainerAction
import com.holdemgto.app.engine.TrainerMode
import com.holdemgto.app.model.Position
import com.holdemgto.app.ui.TrainerUiState
import com.holdemgto.app.ui.components.PlayingCardView
import com.holdemgto.app.ui.components.SegmentedFrequencyBar
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.ActionCall
import com.holdemgto.app.ui.theme.ActionCheck
import com.holdemgto.app.ui.theme.ActionFold
import com.holdemgto.app.ui.theme.ActionRaise
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

@Composable
fun TrainerScreen(
    state: TrainerUiState,
    onSelectMode: (TrainerMode) -> Unit,
    onSelectStack: (Int) -> Unit,
    onAction: (TrainerAction) -> Unit,
    onNextSpot: () -> Unit
) {
    val strings = LocalAppStrings.current
    val spot = state.currentSpot
    val passed = state.optimalCount + state.mixedCount
    val accuracy = if (state.totalPlayed > 0) (passed * 100.0 / state.totalPlayed) else 0.0
    // 테이블 그라데이션을 컴포지션마다 새로 만들지 않는다.
    val tableBrush = remember { Brush.radialGradient(listOf(Color(0xFF14532D), Color(0xFF0A2E1A))) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header + Session Accuracy
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(strings.trainerTitle, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = String.format(strings.trainerScoreTemplate, state.optimalCount, state.mixedCount, state.totalPlayed),
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                StatChip(strings.accuracyLabel, "${String.format("%.0f", accuracy)}%", AccentEmerald)
                StatChip(strings.streakLabel, "${state.currentStreak}", AccentGold)
            }
        }

        // Mode Switch: Preflop (Room DB) vs River (NDK CFR+)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TrainerMode.entries.forEach { m ->
                val selected = state.mode == m
                FilterChip(
                    selected = selected,
                    onClick = { onSelectMode(m) },
                    label = {
                        Text(
                            text = if (m == TrainerMode.PREFLOP) strings.trainerModePreflop else strings.trainerModeRiver,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (m == TrainerMode.RIVER_CFR) ActionCheck.copy(alpha = 0.24f) else AccentEmerald.copy(alpha = 0.24f),
                        selectedLabelColor = if (m == TrainerMode.RIVER_CFR) ActionCheck else AccentEmerald,
                        containerColor = BgCard,
                        labelColor = TextSecondary
                    )
                )
            }
        }

        if (state.mode == TrainerMode.PREFLOP) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GtoPreflopRepository.SUPPORTED_STACKS.forEach { st ->
                    FilterChip(
                        selected = state.stackBb == st,
                        onClick = { onSelectStack(st) },
                        label = { Text(String.format(strings.stackChipTemplate, st), fontSize = 11.sp) },
                        modifier = Modifier.weight(1f),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AccentGold.copy(alpha = 0.2f),
                            selectedLabelColor = AccentGold,
                            containerColor = BgCard
                        )
                    )
                }
            }
        }

        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = AccentEmerald)
            }
            return@Column
        }

        // Visual Table + Board (if River CFR+)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(215.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(BgCard)
                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
                .padding(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(0.80f)
                    .height(132.dp)
                    .clip(RoundedCornerShape(66.dp))
                    .background(tableBrush)
                    .border(2.5.dp, BorderSubtle, RoundedCornerShape(66.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "POT ${String.format("%.1f", spot.potBb)} BB · ${spot.stackBb}BB Eff",
                        color = AccentGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (spot.boardCards.isNotEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            spot.boardCards.forEach { c ->
                                PlayingCardView(c, width = 36.dp, height = 50.dp)
                            }
                        }
                    } else {
                        Text(
                            text = strings.scenarioTitle(spot.scenario),
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            SeatBadge(Position.UTG, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.TopStart))
            SeatBadge(Position.HJ, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.TopCenter))
            SeatBadge(Position.CO, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.TopEnd))
            SeatBadge(Position.SB, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.BottomStart))
            SeatBadge(Position.BB, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.BottomCenter))
            SeatBadge(Position.BTN, spot.heroPosition, spot.villainPosition, Modifier.align(Alignment.BottomEnd))
        }

        // Hero Cards + Spot Prompt
        Card(
            colors = CardDefaults.cardColors(containerColor = BgCard),
            border = BorderStroke(1.dp, BorderSubtle),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    PlayingCardView(spot.heroCards.first, width = 50.dp, height = 70.dp)
                    PlayingCardView(spot.heroCards.second, width = 50.dp, height = 70.dp)
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "${spot.heroPosition.shortName} · ${spot.handLabel}",
                        color = AccentEmerald,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(spot.promptText, color = TextPrimary, fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
        }

        val eval = state.evaluation
        if (eval == null) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { onAction(TrainerAction.FOLD) },
                    enabled = spot.canFold,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ActionFold, contentColor = TextPrimary)
                ) {
                    Text(spot.actionLabels.first, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Button(
                    onClick = { onAction(TrainerAction.CALL) },
                    enabled = spot.canCall,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ActionCall, contentColor = Color.White)
                ) {
                    Text(spot.actionLabels.second, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Button(
                    onClick = { onAction(TrainerAction.RAISE) },
                    enabled = spot.canRaise,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ActionRaise, contentColor = Color.White)
                ) {
                    Text(spot.actionLabels.third, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        } else {
            val gradeColor = when (eval.grade) {
                GradeResult.OPTIMAL -> AccentEmerald
                GradeResult.MIXED -> AccentGold
                GradeResult.INACCURATE -> ActionRaise
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.5.dp, gradeColor),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = if (eval.grade == GradeResult.INACCURATE) Icons.Rounded.Warning else Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = gradeColor
                        )
                        Column {
                            Text(strings.gradeLabel(eval.grade), color = gradeColor, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                            Text(String.format(strings.myChoiceTemplate, eval.chosen.label, eval.chosenFreqPct), color = TextSecondary, fontSize = 12.sp)
                        }
                    }

                    SegmentedFrequencyBar(
                        segments = listOf(
                            ActionRaise to spot.gtoFreq.raise,
                            ActionCall to spot.gtoFreq.call,
                            ActionFold to spot.gtoFreq.fold
                        ),
                        height = 14.dp
                    )

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${spot.actionLabels.third}: ${spot.gtoFreq.raisePct}%", color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("${spot.actionLabels.second}: ${spot.gtoFreq.callPct}%", color = AccentEmerald, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("${spot.actionLabels.first}: ${spot.gtoFreq.foldPct}%", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Text(spot.explanation, color = TextSecondary, fontSize = 12.sp, lineHeight = 18.sp)

                    Button(
                        onClick = onNextSpot,
                        modifier = Modifier.fillMaxWidth().height(46.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald, contentColor = Color(0xFF052E16))
                    ) {
                        Text(strings.nextSpotButton, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatChip(label: String, value: String, color: Color) {
    Surface(shape = RoundedCornerShape(8.dp), color = BgCard, border = BorderStroke(1.dp, color.copy(alpha = 0.45f))) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(label, color = TextSecondary, fontSize = 11.sp)
            Text(value, color = color, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SeatBadge(pos: Position, heroPos: Position, villainPos: Position?, modifier: Modifier = Modifier) {
    val isHero = pos == heroPos
    val isVil = pos == villainPos
    val bg = if (isHero) AccentEmerald.copy(alpha = 0.25f) else if (isVil) ActionRaise.copy(alpha = 0.25f) else BgElevated
    val border = if (isHero) AccentEmerald else if (isVil) ActionRaise else BorderSubtle
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .border(1.2.dp, border, RoundedCornerShape(8.dp))
            .padding(horizontal = 7.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(pos.shortName, color = if (isHero) AccentEmerald else if (isVil) ActionRaise else TextPrimary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        if (pos == Position.BTN) {
            Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(AccentGold), contentAlignment = Alignment.Center) {
                Text("D", color = Color.Black, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
        if (isHero) Text("YOU", color = AccentEmerald, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold)
    }
}
