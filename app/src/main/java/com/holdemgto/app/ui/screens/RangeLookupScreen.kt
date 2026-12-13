package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.model.HandCell
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import com.holdemgto.app.ui.RangeLookupUiState
import com.holdemgto.app.ui.components.SegmentedFrequencyBar
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.ActionCall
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
fun RangeLookupScreen(
    state: RangeLookupUiState,
    onSelectStack: (Int) -> Unit,
    onSelectScenario: (PreflopScenario) -> Unit,
    onSelectHero: (Position) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectCell: (HandCell) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header + Room DB status
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "GTO 프리플랍 레인지 검색",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (state.dbSpotCount > 0) "Room DB ${state.dbSpotCount} 스팟 로드됨" else "스팟 시딩 중...",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = AccentEmerald.copy(alpha = 0.15f),
                border = BorderStroke(1.dp, AccentEmerald.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "VPIP ${String.format("%.1f", state.summary.vpipPct)}%",
                    color = AccentEmerald,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
        }

        // Stack (100bb / 50bb / 25bb) + Scenario filter
        Card(
            colors = CardDefaults.cardColors(containerColor = BgCard),
            border = BorderStroke(1.dp, BorderSubtle),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("스택", color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    GtoPreflopRepository.SUPPORTED_STACKS.forEach { stack ->
                        val sel = state.stackBb == stack
                        PillButton(
                            label = "${stack}BB",
                            selected = sel,
                            accent = AccentGold,
                            modifier = Modifier.weight(1f),
                            onClick = { onSelectStack(stack) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Position.entries.forEach { pos ->
                        PillButton(
                            label = pos.shortName,
                            selected = state.heroPosition == pos,
                            accent = AccentEmerald,
                            modifier = Modifier.weight(1f),
                            onClick = { onSelectHero(pos) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PreflopScenario.entries.forEach { sc ->
                        val selected = state.scenario == sc
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectScenario(sc) },
                            label = {
                                Text(
                                    text = sc.title,
                                    fontSize = 11.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            modifier = Modifier.weight(1f),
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
        }

        // Search Bar
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = onSearchChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text("핸드 검색 (AKs, 77, suited, broadway, mixed)", fontSize = 12.sp, color = TextMuted)
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = TextSecondary) },
            trailingIcon = {
                if (state.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchChange("") }) {
                        Icon(Icons.Rounded.Clear, contentDescription = "Clear", tint = TextSecondary)
                    }
                }
            },
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BgCard,
                unfocusedContainerColor = BgCard,
                focusedBorderColor = AccentEmerald,
                unfocusedBorderColor = BorderSubtle,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )

        // Legend & Summary
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(BgCard)
                .border(1.dp, BorderSubtle, RoundedCornerShape(10.dp))
                .padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendItem(ActionRaise, "Raise ${String.format("%.1f", state.summary.raisePct)}%")
            LegendItem(ActionCall, "Call ${String.format("%.1f", state.summary.callPct)}%")
            LegendItem(ActionFold, "Fold ${String.format("%.1f", (100.0 - state.summary.vpipPct).coerceAtLeast(0.0))}%")
            Text(
                text = "${String.format("%.0f", state.summary.totalPlayableCombos)} 콤보",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        // 13x13 Matrix
        if (state.matrix.size == 169) {
            val hasSearch = state.searchQuery.isNotBlank()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFF070C12))
                    .border(1.dp, BorderSubtle, RoundedCornerShape(10.dp))
                    .padding(4.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                for (row in 0 until 13) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        for (col in 0 until 13) {
                            val cell = state.matrix[row * 13 + col]
                            val isSelected = state.selectedCell?.label == cell.label
                            val isMatch = !hasSearch || cell.label in state.matchedLabels
                            MatrixCellBox(
                                cell = cell,
                                isSelected = isSelected,
                                isHighlighted = hasSearch && cell.label in state.matchedLabels,
                                isDimmed = hasSearch && !isMatch,
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f),
                                onClick = { onSelectCell(cell) }
                            )
                        }
                    }
                }
            }
        }

        // Selected Hand Detail
        state.selectedCell?.let { cell ->
            Card(
                colors = CardDefaults.cardColors(containerColor = BgCard),
                border = BorderStroke(1.dp, AccentEmerald.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(cell.label, color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                            Surface(color = BgElevated, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    text = "${cell.handType.korLabel} · ${cell.combos}콤보",
                                    color = TextSecondary,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(cell.freq.dominantAction.label, color = AccentGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    SegmentedFrequencyBar(
                        segments = listOf(
                            ActionRaise to cell.freq.raise,
                            ActionCall to cell.freq.call,
                            ActionFold to cell.freq.fold
                        ),
                        height = 14.dp
                    )

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Raise: ${cell.freq.raisePct}%", color = ActionRaise, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("Call: ${cell.freq.callPct}%", color = AccentEmerald, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("Fold: ${cell.freq.foldPct}%", color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Text(cell.note, color = TextSecondary, fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
    }
}

@Composable
private fun PillButton(
    label: String,
    selected: Boolean,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(32.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        color = if (selected) accent.copy(alpha = 0.24f) else BgElevated,
        border = BorderStroke(1.dp, if (selected) accent else BorderSubtle),
        shape = RoundedCornerShape(8.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                color = if (selected) accent else TextPrimary,
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
private fun LegendItem(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
                .border(0.5.dp, BorderSubtle, RoundedCornerShape(3.dp))
        )
        Text(text = text, color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun MatrixCellBox(
    cell: HandCell,
    isSelected: Boolean,
    isHighlighted: Boolean,
    isDimmed: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val borderColor = when {
        isSelected -> Color.White
        isHighlighted -> AccentGold
        else -> Color(0xFF1F2D3D)
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(3.dp))
            .background(ActionFold)
            .border(if (isSelected || isHighlighted) 1.5.dp else 0.5.dp, borderColor, RoundedCornerShape(3.dp))
            .alpha(if (isDimmed) 0.22f else 1f)
            .clickable(onClick = onClick)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            if (cell.freq.raise > 0.01f) {
                Box(modifier = Modifier.weight(cell.freq.raise).fillMaxHeight().background(ActionRaise))
            }
            if (cell.freq.call > 0.01f) {
                Box(modifier = Modifier.weight(cell.freq.call).fillMaxHeight().background(ActionCall))
            }
            if (cell.freq.fold > 0.01f) {
                Box(modifier = Modifier.weight(cell.freq.fold).fillMaxHeight().background(ActionFold))
            }
        }
        Text(
            text = cell.label,
            color = if (cell.freq.vpip >= 0.20f) Color.White else TextSecondary,
            fontSize = 8.5.sp,
            fontWeight = if (cell.freq.vpip >= 0.20f) FontWeight.Bold else FontWeight.Normal,
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
