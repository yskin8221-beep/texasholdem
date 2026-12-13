package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.engine.PostflopSpot
import com.holdemgto.app.ui.BoardPickerTarget
import com.holdemgto.app.ui.SimulatorUiState
import com.holdemgto.app.ui.components.PlayingCardView
import com.holdemgto.app.ui.components.SegmentedFrequencyBar
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.ActionBetBig
import com.holdemgto.app.ui.theme.ActionBetSmall
import com.holdemgto.app.ui.theme.ActionCall
import com.holdemgto.app.ui.theme.ActionCheck
import com.holdemgto.app.ui.theme.ActionFold
import com.holdemgto.app.ui.theme.ActionRaise
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

@Composable
fun SimulatorScreen(
    state: SimulatorUiState,
    onHeroRangeChange: (String) -> Unit,
    onVillainRangeChange: (String) -> Unit,
    onOpenBoardPicker: (BoardPickerTarget) -> Unit,
    onApplyBoardPreset: (String) -> Unit,
    onAddTurnRiver: () -> Unit,
    onTrimBoard: () -> Unit,
    onSelectSpot: (PostflopSpot) -> Unit,
    onRunSimulation: () -> Unit
) {
    val strings = LocalAppStrings.current
    // LazyColumn: 화면 아래 결과/가이드 카드까지 한 번에 합성하던 verticalScroll Column보다
    // 보이는 항목만 합성되어 스크롤이 가볍다.
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item("simTitle") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.simulatorTitle, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = strings.simulatorRangeHelp,
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
        }

        // Hero & Villain Range Inputs
        item("simRanges") {
        Card(
            colors = CardDefaults.cardColors(containerColor = BgCard),
            border = BorderStroke(1.dp, BorderSubtle),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.heroRangeText,
                    onValueChange = onHeroRangeChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(String.format(strings.simHeroLabelTemplate, state.heroComboCount), fontSize = 12.sp, color = AccentEmerald) },
                    placeholder = { Text(strings.simHeroPlaceholder, fontSize = 12.sp, color = TextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BgElevated,
                        unfocusedContainerColor = BgElevated,
                        focusedBorderColor = AccentEmerald,
                        unfocusedBorderColor = BorderSubtle,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("AsKd", "AhKh", "QQ+, AKs", "JJ-99, AQs+", "8s7s").forEach { preset ->
                        QuickPresetChip(preset) { onHeroRangeChange(preset) }
                    }
                }

                OutlinedTextField(
                    value = state.villainRangeText,
                    onValueChange = onVillainRangeChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(String.format(strings.simVillainLabelTemplate, state.villainComboCount), fontSize = 12.sp, color = AccentGold) },
                    placeholder = { Text(strings.simVillainPlaceholder, fontSize = 12.sp, color = TextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BgElevated,
                        unfocusedContainerColor = BgElevated,
                        focusedBorderColor = AccentGold,
                        unfocusedBorderColor = BorderSubtle,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("QQ+, AKs, AQs, KQs", "TT+, AJs+, KQs, AQo+", "AA, KK", "QdQc", "99-22, A5s-A2s").forEach { preset ->
                        QuickPresetChip(preset) { onVillainRangeChange(preset) }
                    }
                }
            }
        }
        }

        // Board Cards
        item("simBoard") {
        Card(
            colors = CardDefaults.cardColors(containerColor = BgCard),
            border = BorderStroke(1.dp, BorderSubtle),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (state.boardCards.size) {
                            0 -> strings.boardStagePreflop
                            3 -> strings.boardStageFlop
                            4 -> strings.boardStageTurn
                            else -> strings.boardStageRiver
                        },
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Row {
                        IconButton(onClick = onTrimBoard, enabled = state.boardCards.isNotEmpty()) {
                            Icon(Icons.Rounded.Remove, contentDescription = "Remove", tint = TextSecondary)
                        }
                        IconButton(onClick = onAddTurnRiver, enabled = state.boardCards.size < 5) {
                            Icon(Icons.Rounded.Add, contentDescription = "Add", tint = AccentEmerald)
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    val targets = listOf(
                        BoardPickerTarget.SIM_BOARD_1,
                        BoardPickerTarget.SIM_BOARD_2,
                        BoardPickerTarget.SIM_BOARD_3,
                        BoardPickerTarget.SIM_BOARD_4,
                        BoardPickerTarget.SIM_BOARD_5
                    )
                    val labels = listOf("Flop1", "Flop2", "Flop3", "Turn", "River")
                    for (i in 0 until 5) {
                        val c = state.boardCards.getOrNull(i)
                        val canPick = i <= state.boardCards.size && !(state.boardCards.isEmpty() && i > 0)
                        PlayingCardView(
                            card = c,
                            placeholder = labels[i],
                            width = 50.dp,
                            height = 68.dp,
                            onClick = if (canPick) ({ onOpenBoardPicker(targets[i]) }) else null
                        )
                    }
                }

                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(strings.boardPresetRandom to "RANDOM", strings.boardPresetDry to "DRY", strings.boardPresetWet to "WET", strings.boardPresetMonotone to "MONO", strings.boardPresetClear to "CLEAR").forEach { (l, code) ->
                        QuickPresetChip(l) { onApplyBoardPreset(code) }
                    }
                }
            }
        }
        }

        // Spot & Run Button
        item("simSpots") {
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            PostflopSpot.entries.forEach { spot ->
                FilterChip(
                    selected = state.postflopSpot == spot,
                    onClick = { onSelectSpot(spot) },
                    label = { Text(strings.spotLabel(spot), fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ActionCheck.copy(alpha = 0.22f),
                        selectedLabelColor = ActionCheck,
                        containerColor = BgCard
                    )
                )
            }
        }
        }

        item("simRun") {
        Button(
            onClick = onRunSimulation,
            enabled = !state.isRunning,
            modifier = Modifier.fillMaxWidth().height(46.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald, contentColor = Color(0xFF052E16))
        ) {
            if (state.isRunning) {
                CircularProgressIndicator(strokeWidth = 2.dp, color = Color(0xFF052E16), modifier = Modifier.height(20.dp).width(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.commonRunning, fontWeight = FontWeight.Bold)
            } else {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(strings.simulatorRun, fontWeight = FontWeight.Bold)
            }
        }
        }

        state.errorMessage?.let { error ->
            item("simError") {
                Text(error, color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        // Results
        state.equityOutput?.let { eq ->
            item("simResult") {
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, AccentEmerald.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = String.format(strings.simTrialsTemplate, eq.validTrials, eq.elapsedMs),
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }

                    Text(
                        text = "${String.format("%.2f", eq.heroEquityPct)}%",
                        color = AccentEmerald,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    SegmentedFrequencyBar(
                        segments = listOf(
                            ActionCall to (eq.heroWinPct / 100.0).toFloat(),
                            AccentGold to (eq.tiePct / 100.0).toFloat(),
                            ActionRaise to (eq.villainWinPct / 100.0).toFloat()
                        ),
                        height = 14.dp
                    )

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(String.format(strings.simWinTemplate, eq.heroWinPct), color = AccentEmerald, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(String.format(strings.simTieTemplate, eq.tiePct), color = AccentGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(String.format(strings.simLossTemplate, eq.villainWinPct), color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    if (eq.categoryPcts.isNotEmpty()) {
                        Text(strings.handCategoryDistributionTitle, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        eq.categoryPcts.forEach { (cat, pct) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(strings.handCategoryLabel(cat), color = TextPrimary, fontSize = 11.sp, modifier = Modifier.width(115.dp))
                                LinearProgressIndicator(
                                    progress = { (pct / 100.0).toFloat().coerceIn(0f, 1f) },
                                    modifier = Modifier.weight(1f).height(6.dp).clip(RoundedCornerShape(3.dp)),
                                    color = ActionCheck,
                                    trackColor = BgElevated
                                )
                                Text("${String.format("%.1f", pct)}%", color = TextSecondary, fontSize = 11.sp, modifier = Modifier.width(42.dp))
                            }
                        }
                    }
                }
            }
            }
        }

        state.postflopAdvice?.let { advice ->
            item("simAdvice") {
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, ActionCheck.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(strings.postflopGuideTitle, color = ActionCheck, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("${advice.texture.wetnessLabel} · ${advice.texture.suitLabel} · ${advice.madeHandLabel}", color = TextPrimary, fontSize = 12.sp)
                    SegmentedFrequencyBar(
                        segments = advice.actions.mapIndexed { idx, (_, pct) ->
                            val c = when {
                                advice.actions[idx].first.contains("Fold", true) -> ActionFold
                                advice.actions[idx].first.contains("Call", true) -> ActionCall
                                advice.actions[idx].first.contains("Raise", true) -> ActionRaise
                                idx == 0 -> ActionBetSmall
                                idx == 1 -> ActionBetBig
                                else -> ActionCheck
                            }
                            c to (pct / 100f)
                        }
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        advice.actions.forEach { (n, p) -> Text("$n: $p%", color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    }
                    Text(advice.rationale, color = TextSecondary, fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
            }
        }
    }
}

@Composable
private fun QuickPresetChip(label: String, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = BgElevated,
        border = BorderStroke(1.dp, BorderSubtle),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(label, color = TextSecondary, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
    }
}
