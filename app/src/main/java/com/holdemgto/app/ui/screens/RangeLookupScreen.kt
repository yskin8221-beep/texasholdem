package com.holdemgto.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.LocalAppStrings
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
import kotlin.math.roundToInt

@Composable
fun RangeLookupScreen(
    state: RangeLookupUiState,
    onSelectStack: (Int) -> Unit,
    onSelectScenario: (PreflopScenario) -> Unit,
    onSelectHero: (Position) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectCell: (HandCell) -> Unit
) {
    val strings = LocalAppStrings.current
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
                    text = strings.rangeTitle,
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (state.dbSpotCount > 0) String.format(strings.rangeLoadedTemplate, state.dbSpotCount) else strings.rangeLoading,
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
                    Text(strings.stackLabel, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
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
                                    text = strings.scenarioTitle(sc),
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
                Text(strings.rangeSearchPlaceholder, fontSize = 12.sp, color = TextMuted)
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
            LegendItem(ActionRaise, "${strings.actionRaise} ${String.format("%.1f", state.summary.raisePct)}%")
            LegendItem(ActionCall, "${strings.actionCall} ${String.format("%.1f", state.summary.callPct)}%")
            LegendItem(ActionFold, "${strings.actionFold} ${String.format("%.1f", (100.0 - state.summary.vpipPct).coerceAtLeast(0.0))}%")
            Text(
                text = String.format(strings.combosTemplate, state.summary.totalPlayableCombos.roundToInt()),
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        // 13x13 Matrix (단일 Canvas로 그려 스크롤 시 169개 셀 합성 비용 제거)
        if (state.matrix.size == 169) {
            RangeMatrixCanvas(
                cells = state.matrix,
                selectedLabel = state.selectedCell?.label,
                matchedLabels = state.matchedLabels,
                hasSearch = state.searchQuery.isNotBlank(),
                onCellClick = onSelectCell
            )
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
                                    text = "${strings.handTypeLabel(cell.handType)} · ${String.format(strings.combosTemplate, cell.combos)}",
                                    color = TextSecondary,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(strings.dominantActionLabel(cell.freq.dominantAction), color = AccentGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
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

/**
 * 13x13 레인지 매트릭스를 단일 [Canvas]로 그린다.
 *
 * 기존에는 셀 169개가 각각 Row/Box/Text 컴포넌트라 [androidx.compose.foundation.verticalScroll] 안에서
 * 매 프레임 합성/측정 비용이 컸다. Canvas는 노드 1개로 그리기만 수행하고, 스크롤은 레이어 이동이라
 * 재합성 없이 부드럽다. 탭은 좌표→행/열 변환으로 셀을 찾는다.
 */
@OptIn(ExperimentalTextApi::class)
@Composable
private fun RangeMatrixCanvas(
    cells: List<HandCell>,
    selectedLabel: String?,
    matchedLabels: Set<String>,
    hasSearch: Boolean,
    onCellClick: (HandCell) -> Unit
) {
    val textMeasurer = rememberTextMeasurer()
    // 셀 라벨 측정 결과 캐시 (라벨+스타일 조합은 최대 169*2가지, 선택 변경 시 재측정 방지)
    val layoutCache = remember { mutableMapOf<String, TextLayoutResult>() }
    val whiteLabelStyle = remember {
        TextStyle(color = Color.White, fontSize = 8.5.sp, fontWeight = FontWeight.Bold)
    }
    val secondaryLabelStyle = remember {
        TextStyle(color = TextSecondary, fontSize = 8.5.sp, fontWeight = FontWeight.Normal)
    }
    val cellClickHandler by rememberUpdatedState(onCellClick)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF070C12))
            .border(1.dp, BorderSubtle, RoundedCornerShape(10.dp))
            .padding(4.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(cells) {
                    detectTapGestures { offset ->
                        if (size.width <= 0 || size.height <= 0) return@detectTapGestures
                        val col = (offset.x / (size.width / 13f)).toInt().coerceIn(0, 12)
                        val row = (offset.y / (size.height / 13f)).toInt().coerceIn(0, 12)
                        cells.getOrNull(row * 13 + col)?.let { cellClickHandler(it) }
                    }
                }
        ) {
            val gap = 2.dp.toPx()
            val corner = CornerRadius(3.dp.toPx(), 3.dp.toPx())
            val cellW = size.width / 13f
            val cellH = size.height / 13f
            for (row in 0 until 13) {
                for (col in 0 until 13) {
                    val cell = cells[row * 13 + col]
                    val left = col * cellW + gap / 2f
                    val top = row * cellH + gap / 2f
                    val w = cellW - gap
                    val h = cellH - gap
                    val isSelected = cell.label == selectedLabel
                    val isHighlighted = hasSearch && cell.label in matchedLabels
                    val alpha = if (hasSearch && !isHighlighted) 0.22f else 1f

                    drawRoundRect(
                        color = ActionFold.copy(alpha = alpha),
                        topLeft = Offset(left, top),
                        size = Size(w, h),
                        cornerRadius = corner
                    )
                    // Raise/Call 구간만 그린다 (나머지는 Fold 배경).
                    clipPath(
                        Path().apply {
                            addRoundRect(RoundRect(Rect(left, top, left + w, top + h), corner))
                        }
                    ) {
                        var x = left
                        if (cell.freq.raise > 0.01f) {
                            val sw = w * cell.freq.raise
                            drawRect(ActionRaise.copy(alpha = alpha), topLeft = Offset(x, top), size = Size(sw, h))
                            x += sw
                        }
                        if (cell.freq.call > 0.01f) {
                            val sw = w * cell.freq.call
                            drawRect(ActionCall.copy(alpha = alpha), topLeft = Offset(x, top), size = Size(sw, h))
                        }
                    }
                    val borderColor = when {
                        isSelected -> Color.White
                        isHighlighted -> AccentGold
                        else -> Color(0xFF1F2D3D)
                    }
                    drawRoundRect(
                        color = borderColor.copy(alpha = alpha),
                        topLeft = Offset(left, top),
                        size = Size(w, h),
                        cornerRadius = corner,
                        style = Stroke(width = (if (isSelected || isHighlighted) 1.5.dp else 0.5.dp).toPx())
                    )
                    val style = if (cell.freq.vpip >= 0.20f) whiteLabelStyle else secondaryLabelStyle
                    val layout = layoutCache.getOrPut(cell.label + if (cell.freq.vpip >= 0.20f) "W" else "S") {
                        textMeasurer.measure(cell.label, style)
                    }
                    drawText(
                        textLayoutResult = layout,
                        topLeft = Offset(
                            left + (w - layout.size.width) / 2f,
                            top + (h - layout.size.height) / 2f
                        )
                    )
                }
            }
        }
    }
}
