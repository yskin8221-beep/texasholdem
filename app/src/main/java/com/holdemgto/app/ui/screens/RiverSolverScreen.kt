package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.ui.BoardPickerTarget
import com.holdemgto.app.ui.RiverSolverUiState
import com.holdemgto.app.ui.components.PlayingCardView
import com.holdemgto.app.ui.components.SegmentedFrequencyBar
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
fun RiverSolverScreen(
    state: RiverSolverUiState,
    onOpenBoardPicker: (BoardPickerTarget) -> Unit,
    onRandomBoard: () -> Unit,
    onOopRangeChange: (String) -> Unit,
    onIpRangeChange: (String) -> Unit,
    onPotChange: (String) -> Unit,
    onStackChange: (String) -> Unit,
    onBetFracSelect: (Double) -> Unit,
    onPlayerViewChange: (Boolean) -> Unit,
    onRunSolver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("리버 CFR+ 솔버 (NDK C++17)", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("벡터화 Counterfactual Regret Minimization+ · 콤보별 GTO 빈도 및 EV", color = TextSecondary, fontSize = 11.sp)

        // Board 5 Cards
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
                    Text("리버 보드 5장", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    IconButton(onClick = onRandomBoard) {
                        Icon(Icons.Rounded.Casino, contentDescription = "Randomize", tint = AccentGold)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    val targets = listOf(
                        BoardPickerTarget.RIVER_BOARD_1,
                        BoardPickerTarget.RIVER_BOARD_2,
                        BoardPickerTarget.RIVER_BOARD_3,
                        BoardPickerTarget.RIVER_BOARD_4,
                        BoardPickerTarget.RIVER_BOARD_5
                    )
                    for (i in 0 until 5) {
                        PlayingCardView(
                            card = state.boardCards.getOrNull(i),
                            placeholder = "R${i + 1}",
                            width = 50.dp,
                            height = 68.dp,
                            onClick = { onOpenBoardPicker(targets[i]) }
                        )
                    }
                }
            }
        }

        // Ranges + Pot & Stack
        Card(
            colors = CardDefaults.cardColors(containerColor = BgCard),
            border = BorderStroke(1.dp, BorderSubtle),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.oopRangeText,
                    onValueChange = onOopRangeChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("OOP 레인지 (선액션)", fontSize = 12.sp, color = AccentEmerald) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BgElevated,
                        unfocusedContainerColor = BgElevated,
                        focusedBorderColor = AccentEmerald,
                        unfocusedBorderColor = BorderSubtle,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )
                OutlinedTextField(
                    value = state.ipRangeText,
                    onValueChange = onIpRangeChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("IP 레인지 (후액션)", fontSize = 12.sp, color = AccentGold) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BgElevated,
                        unfocusedContainerColor = BgElevated,
                        focusedBorderColor = AccentGold,
                        unfocusedBorderColor = BorderSubtle,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = state.potText,
                        onValueChange = onPotChange,
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = { Text("Pot (BB)", fontSize = 12.sp, color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BgElevated,
                            unfocusedContainerColor = BgElevated,
                            focusedBorderColor = AccentEmerald,
                            unfocusedBorderColor = BorderSubtle,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )
                    OutlinedTextField(
                        value = state.stackText,
                        onValueChange = onStackChange,
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = { Text("Eff Stack (BB)", fontSize = 12.sp, color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BgElevated,
                            unfocusedContainerColor = BgElevated,
                            focusedBorderColor = AccentEmerald,
                            unfocusedBorderColor = BorderSubtle,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0.50 to "벳 50%", 0.75 to "벳 75%", 1.00 to "벳 100%").forEach { (frac, label) ->
                        FilterChip(
                            selected = state.betFrac == frac,
                            onClick = { onBetFracSelect(frac) },
                            label = { Text(label, fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ActionRaise.copy(alpha = 0.24f),
                                selectedLabelColor = ActionRaise,
                                containerColor = BgElevated
                            )
                        )
                    }
                }
            }
        }

        Button(
            onClick = onRunSolver,
            enabled = !state.isSolving,
            modifier = Modifier.fillMaxWidth().height(46.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald, contentColor = Color(0xFF052E16))
        ) {
            if (state.isSolving) {
                CircularProgressIndicator(strokeWidth = 2.dp, color = Color(0xFF052E16), modifier = Modifier.height(20.dp).width(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("CFR+ 800회 수렴 계산 중...", fontWeight = FontWeight.Bold)
            } else {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("리버 CFR+ 내쉬 균형 계산", fontWeight = FontWeight.Bold)
            }
        }

        state.errorMessage?.let {
            Text(it, color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }

        state.solverOutput?.let { out ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, AccentEmerald.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = if (out.usedNative) "C++17 NDK CFR+" else "Kotlin CFR+ Fallback",
                            color = AccentGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Bet ${String.format("%.1f", out.betSize)}BB · ${String.format("%.1f", out.elapsedMs)}ms",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("OOP 전체 EV", color = TextSecondary, fontSize = 11.sp)
                            Text("${String.format("%.2f", out.oopRangeEv)} BB", color = AccentEmerald, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("IP 전체 EV", color = TextSecondary, fontSize = 11.sp)
                            Text("${String.format("%.2f", out.ipRangeEv)} BB", color = AccentGold, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !state.showIpTab,
                            onClick = { onPlayerViewChange(false) },
                            label = { Text("OOP 전략 (${out.oopStrategies.size}콤보)", fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentEmerald.copy(alpha = 0.22f), selectedLabelColor = AccentEmerald)
                        )
                        FilterChip(
                            selected = state.showIpTab,
                            onClick = { onPlayerViewChange(true) },
                            label = { Text("IP 전략 (${out.ipStrategies.size}콤보)", fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentGold.copy(alpha = 0.22f), selectedLabelColor = AccentGold)
                        )
                    }

                    if (!state.showIpTab) {
                        out.oopStrategies.sortedByDescending { it.ev }.take(30).forEach { s ->
                            Surface(color = BgElevated, shape = RoundedCornerShape(8.dp)) {
                                Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(s.label, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        Text("Bet ${(s.betFreq * 100).toInt()}% · Check ${(s.checkFreq * 100).toInt()}% · EV ${String.format("%.2f", s.ev)}", color = TextSecondary, fontSize = 11.sp)
                                    }
                                    SegmentedFrequencyBar(
                                        segments = listOf(ActionRaise to s.betFreq.toFloat(), ActionCheck to s.checkFreq.toFloat()),
                                        height = 8.dp
                                    )
                                }
                            }
                        }
                    } else {
                        out.ipStrategies.sortedByDescending { it.ev }.take(30).forEach { s ->
                            Surface(color = BgElevated, shape = RoundedCornerShape(8.dp)) {
                                Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(s.label, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        Text("EV ${String.format("%.2f", s.ev)} BB", color = AccentGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Text(
                                        text = "vs Check: Bet ${(s.vsCheckBetFreq * 100).toInt()}% / Chk ${(s.vsCheckCheckFreq * 100).toInt()}%  |  " +
                                            "vs Bet: Raise ${(s.vsBetRaiseFreq * 100).toInt()}% / Call ${(s.vsBetCallFreq * 100).toInt()}% / Fold ${(s.vsBetFoldFreq * 100).toInt()}%",
                                        color = TextSecondary,
                                        fontSize = 10.sp
                                    )
                                    SegmentedFrequencyBar(
                                        segments = listOf(
                                            ActionRaise to s.vsBetRaiseFreq.toFloat(),
                                            ActionCall to s.vsBetCallFreq.toFloat(),
                                            ActionFold to s.vsBetFoldFreq.toFloat()
                                        ),
                                        height = 8.dp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
