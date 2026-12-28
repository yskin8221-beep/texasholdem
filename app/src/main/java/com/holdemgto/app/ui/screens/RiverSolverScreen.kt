package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.data.SavedRiverSolver
import com.holdemgto.app.data.SolverStartStreet
import com.holdemgto.app.data.TournamentPhase
import com.holdemgto.app.model.Position
import com.holdemgto.app.ui.BoardPickerTarget
import com.holdemgto.app.ui.RiverSolverUiState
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
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
    onRunSolver: () -> Unit,
    onStartStreetChange: (SolverStartStreet) -> Unit,
    onPhaseChange: (TournamentPhase) -> Unit,
    onUsePreflopRangesChange: (Boolean) -> Unit,
    onOopPositionChange: (Position) -> Unit,
    onIpPositionChange: (Position) -> Unit,
    onOopStackChange: (String) -> Unit,
    onIpStackChange: (String) -> Unit,
    onBetPercentChange: (String) -> Unit,
    savedSolvers: List<SavedRiverSolver>,
    onSaveSolver: (String) -> Unit,
    onLoadSolver: (SavedRiverSolver) -> Unit,
    onDeleteSolver: (String) -> Unit
) {
    val strings = LocalAppStrings.current
    // 전략 목록 정렬은 결과 객체가 바뀔 때만 수행한다 (입력 리컴포지션마다 정렬하지 않음).
    val sortedOopStrategies = remember(state.solverOutput) {
        state.solverOutput?.oopStrategies?.sortedByDescending { it.ev }?.take(30).orEmpty()
    }
    val sortedIpStrategies = remember(state.solverOutput) {
        state.solverOutput?.ipStrategies?.sortedByDescending { it.ev }?.take(30).orEmpty()
    }
    var showSaveDialog by remember { mutableStateOf(false) }
    var showSavedDialog by remember { mutableStateOf(false) }
    var saveName by remember { mutableStateOf("") }
    // LazyColumn: 결과 전략 카드 최대 30장을 화면에 보일 때만 합성해 스크롤을 가볍게 한다.
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item("riverTitle") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(strings.riverTitle, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(strings.riverSubtitle, color = TextSecondary, fontSize = 11.sp)
            }
        }

        // Solver settings: start street / tournament phase / preflop ranges / bet %
        item("riverSettings") {
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, BorderSubtle),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(strings.solverSettingsTitle, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(strings.solverStartLabel, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.width(8.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SolverStartStreet.entries.forEach { street ->
                                FilterChip(
                                    selected = state.startStreet == street,
                                    onClick = { onStartStreetChange(street) },
                                    label = { Text(strings.solverStartLabel(street), fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = AccentEmerald.copy(alpha = 0.22f),
                                        selectedLabelColor = AccentEmerald,
                                        containerColor = BgElevated,
                                        labelColor = TextSecondary
                                    )
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(strings.tournamentPhaseLabel, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.width(8.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            TournamentPhase.entries.forEach { phase ->
                                FilterChip(
                                    selected = state.phase == phase,
                                    onClick = { onPhaseChange(phase) },
                                    label = { Text(strings.tournamentPhaseLabel(phase), fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = ActionRaise.copy(alpha = 0.22f),
                                        selectedLabelColor = ActionRaise,
                                        containerColor = BgElevated,
                                        labelColor = TextSecondary
                                    )
                                )
                            }
                        }
                    }

                    if (state.startStreet == SolverStartStreet.PREFLOP) {
                        FilterChip(
                            selected = state.usePreflopRanges,
                            onClick = { onUsePreflopRangesChange(!state.usePreflopRanges) },
                            label = { Text("🎲 ${strings.usePreflopRangesLabel}", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AccentGold.copy(alpha = 0.22f),
                                selectedLabelColor = AccentGold,
                                containerColor = BgElevated,
                                labelColor = TextSecondary
                            )
                        )
                        if (state.usePreflopRanges) {
                            SolverPositionRow(
                                label = strings.oopPositionLabel,
                                selected = state.oopPosition,
                                onSelect = onOopPositionChange
                            )
                            SolverPositionRow(
                                label = strings.ipPositionLabel,
                                selected = state.ipPosition,
                                onSelect = onIpPositionChange
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = state.oopStackText,
                                    onValueChange = onOopStackChange,
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    label = { Text(strings.oopStackLabel, fontSize = 11.sp, color = AccentEmerald) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = BgElevated,
                                        unfocusedContainerColor = BgElevated,
                                        focusedBorderColor = AccentEmerald,
                                        unfocusedBorderColor = BorderSubtle,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        cursorColor = AccentEmerald
                                    )
                                )
                                OutlinedTextField(
                                    value = state.ipStackText,
                                    onValueChange = onIpStackChange,
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    label = { Text(strings.ipStackLabel, fontSize = 11.sp, color = AccentGold) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = BgElevated,
                                        unfocusedContainerColor = BgElevated,
                                        focusedBorderColor = AccentGold,
                                        unfocusedBorderColor = BorderSubtle,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        cursorColor = AccentGold
                                    )
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = state.betFracText,
                            onValueChange = onBetPercentChange,
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            label = { Text(strings.betPercentLabel, fontSize = 11.sp, color = TextSecondary) },
                            suffix = { Text("%", color = TextSecondary, fontSize = 12.sp) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = BgElevated,
                                unfocusedContainerColor = BgElevated,
                                focusedBorderColor = AccentEmerald,
                                unfocusedBorderColor = BorderSubtle,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                cursorColor = AccentEmerald
                            )
                        )
                        Text("1~300%", color = TextMuted, fontSize = 11.sp)
                    }
                }
            }
        }

        // Board 5 Cards
        item("riverBoard") {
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
                    Text(strings.riverBoardTitle, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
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
                val sampledExtras = state.completedBoardCards.drop(state.boardCards.size)
                if (sampledExtras.isNotEmpty() && state.startStreet != SolverStartStreet.RIVER) {
                    Text(
                        String.format(
                            strings.sampledBoardNoteTemplate,
                            sampledExtras.joinToString(" ") { it.display }
                        ),
                        color = AccentGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
        }

        // Ranges + Pot & Stack
        item("riverInputs") {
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
                    label = { Text(strings.riverOopRangeLabel, fontSize = 12.sp, color = AccentEmerald) },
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
                    label = { Text(strings.riverIpRangeLabel, fontSize = 12.sp, color = AccentGold) },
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
                    listOf(
                        0.50 to String.format(strings.riverBetTemplate, 50),
                        0.75 to String.format(strings.riverBetTemplate, 75),
                        1.00 to String.format(strings.riverBetTemplate, 100)
                    ).forEach { (frac, label) ->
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
        }

        item("riverRun") {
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
                Text(strings.commonRunning, fontWeight = FontWeight.Bold)
            } else {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(strings.riverRun, fontWeight = FontWeight.Bold)
            }
        }
        }

        item("riverSaveButtons") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        saveName = "${state.boardCards.joinToString(" ") { it.shortCode }} · Pot ${state.potText}BB"
                        showSaveDialog = true
                    },
                    enabled = state.solverOutput != null && !state.isSolving,
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentGold, contentColor = Color(0xFF451A03))
                ) {
                    Text("💾 ${strings.riverSaveButton}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                OutlinedButton(
                    onClick = { showSavedDialog = true },
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AccentEmerald)
                ) {
                    Text(
                        "📂 ${String.format(strings.riverSavedButtonTemplate, savedSolvers.size)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        state.errorMessage?.let { error ->
            item("riverError") {
                Text(error, color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        state.solverOutput?.let { out ->
            item("riverOutputHeader") {
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, AccentEmerald.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = "Bet ${String.format("%.1f", out.betSize)}BB · ${String.format("%.1f", out.elapsedMs)}ms",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                    if (state.phase != TournamentPhase.NORMAL) {
                        Text(
                            if (state.phase == TournamentPhase.BUBBLE) strings.phaseBubbleNote else strings.phaseHardBubbleNote,
                            color = AccentGold,
                            fontSize = 11.sp,
                            lineHeight = 15.sp
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(strings.riverOopEvLabel, color = TextSecondary, fontSize = 11.sp)
                            Text("${String.format("%.2f", out.oopRangeEv)} BB", color = AccentEmerald, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(strings.riverIpEvLabel, color = TextSecondary, fontSize = 11.sp)
                            Text("${String.format("%.2f", out.ipRangeEv)} BB", color = AccentGold, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !state.showIpTab,
                            onClick = { onPlayerViewChange(false) },
                            label = { Text(String.format(strings.riverOopStrategyTemplate, out.oopStrategies.size), fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentEmerald.copy(alpha = 0.22f), selectedLabelColor = AccentEmerald)
                        )
                        FilterChip(
                            selected = state.showIpTab,
                            onClick = { onPlayerViewChange(true) },
                            label = { Text(String.format(strings.riverIpStrategyTemplate, out.ipStrategies.size), fontSize = 11.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentGold.copy(alpha = 0.22f), selectedLabelColor = AccentGold)
                        )
                    }
                }
            }
            }

            if (!state.showIpTab) {
                items(sortedOopStrategies, key = { it.label }) { s ->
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
                items(sortedIpStrategies, key = { it.label }) { s ->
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

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            containerColor = BgCard,
            title = {
                Text(strings.riverSaveDialogTitle, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            },
            text = {
                OutlinedTextField(
                    value = saveName,
                    onValueChange = { saveName = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(strings.riverSaveNameLabel, fontSize = 12.sp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AccentEmerald,
                        unfocusedBorderColor = BorderSubtle,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        cursorColor = AccentEmerald
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onSaveSolver(saveName)
                    showSaveDialog = false
                }) {
                    Text(strings.ok, color = AccentEmerald, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text(strings.close, color = TextSecondary)
                }
            }
        )
    }

    if (showSavedDialog) {
        SavedRiverSolversDialog(
            strings = strings,
            savedSolvers = savedSolvers,
            onLoad = { saved ->
                onLoadSolver(saved)
                showSavedDialog = false
            },
            onDelete = onDeleteSolver,
            onDismiss = { showSavedDialog = false }
        )
    }
}

@Composable
private fun SolverPositionRow(label: String, selected: Position, onSelect: (Position) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.width(8.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Position.entries.forEach { pos ->
                FilterChip(
                    selected = selected == pos,
                    onClick = { onSelect(pos) },
                    label = { Text(pos.shortName, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AccentGold.copy(alpha = 0.22f),
                        selectedLabelColor = AccentGold,
                        containerColor = BgElevated,
                        labelColor = TextSecondary
                    )
                )
            }
        }
    }
}

@Composable
private fun SavedRiverSolversDialog(
    strings: AppStrings,
    savedSolvers: List<SavedRiverSolver>,
    onLoad: (SavedRiverSolver) -> Unit,
    onDelete: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = BgCard,
        title = {
            Text(
                String.format(strings.riverSavedButtonTemplate, savedSolvers.size),
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )
        },
        text = {
            if (savedSolvers.isEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(strings.riverSavedEmpty, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text(strings.riverSavedEmptyBody, color = TextSecondary, fontSize = 12.sp, lineHeight = 17.sp)
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(strings.riverSavedTapHint, color = TextMuted, fontSize = 11.sp)
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().height(420.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(savedSolvers, key = { it.id }) { saved ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = BgElevated,
                                border = BorderStroke(1.dp, BorderSubtle),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onLoad(saved) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Text(
                                            saved.name,
                                            color = TextPrimary,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1
                                        )
                                        Text(
                                            saved.boardLabel,
                                            color = AccentGold,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            String.format(
                                                strings.riverSavedEvTemplate,
                                                "%.2f".format(saved.oopRangeEv),
                                                "%.2f".format(saved.ipRangeEv),
                                                "%.1f".format(saved.betSize)
                                            ),
                                            color = TextSecondary,
                                            fontSize = 11.sp
                                        )
                                        Text(
                                            dateFormat.format(Date(saved.createdAtMillis)),
                                            color = TextMuted,
                                            fontSize = 10.sp
                                        )
                                    }
                                    IconButton(onClick = { onDelete(saved.id) }) {
                                        Icon(
                                            Icons.Rounded.Delete,
                                            contentDescription = strings.riverDeleteContentDescription,
                                            tint = ActionRaise
                                        )
                                    }
                                }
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
