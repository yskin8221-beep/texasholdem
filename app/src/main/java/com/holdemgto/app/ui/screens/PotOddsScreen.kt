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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.engine.DrawStreet
import com.holdemgto.app.engine.PotOddsCalculator
import com.holdemgto.app.engine.PotOddsVerdict
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.ActionRaise
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary
import kotlin.math.roundToInt

private fun String.sanitizedAmount(): String {
    val filtered = filter { it.isDigit() || it == '.' }
    if (filtered.count { it == '.' } <= 1) return filtered
    val firstDot = filtered.indexOf('.')
    return filtered.substring(0, firstDot + 1) + filtered.substring(firstDot + 1).replace(".", "")
}

private fun fmtPct(value: Double): String = "%.1f%%".format(value.coerceIn(0.0, 100.0))
private fun fmtAmount(value: Double): String {
    val rounded = (value * 10).roundToInt() / 10.0
    return if (rounded == rounded.toLong().toDouble()) "%.0f".format(rounded) else "%.1f".format(rounded)
}
private fun fmtSignedAmount(value: Double): String {
    val sign = if (value > 0) "+" else if (value < 0) "-" else ""
    return sign + fmtAmount(kotlin.math.abs(value))
}

/**
 * 팟 오즈 계산기 탭.
 *
 * 용어 탭과 마찬가지로 Android/Desktop가 같은 컴포저블을 공유한다.
 * 계산은 순수 Kotlin인 [PotOddsCalculator]가 담당해 단위 테스트/데스크탑 QA로 검증한다.
 */
@Composable
fun PotOddsScreen(modifier: Modifier = Modifier) {
    var potText by rememberSaveable { mutableStateOf("100") }
    var betText by rememberSaveable { mutableStateOf("50") }
    var equityText by rememberSaveable { mutableStateOf("35") }
    // 0 = 에퀴티 직접 입력, 1 = 아웃으로 계산
    var equityMode by rememberSaveable { mutableIntStateOf(1) }
    var outs by rememberSaveable { mutableIntStateOf(9) }
    var streetOrdinal by rememberSaveable { mutableIntStateOf(DrawStreet.FLOP.ordinal) }
    val strings = LocalAppStrings.current

    val street = DrawStreet.entries[streetOrdinal.coerceIn(DrawStreet.entries.indices)]
    val pot = potText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val bet = betText.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0

    val exactDrawPct = remember(outs, street) { PotOddsCalculator.drawProbabilityPct(outs, street) }
    val rule24Pct = remember(outs, street) { PotOddsCalculator.ruleOf24Pct(outs, street) }
    val effectiveEquityPct = if (equityMode == 1) {
        exactDrawPct
    } else {
        (equityText.toDoubleOrNull() ?: 0.0).coerceIn(0.0, 100.0)
    }

    val result = remember(pot, bet, effectiveEquityPct) {
        PotOddsCalculator.calculate(pot, bet, effectiveEquityPct)
    }

    fun applyBetFraction(fraction: Double) {
        if (pot > 0) betText = fmtAmount(pot * fraction)
    }

    Column(
        modifier = modifier
            .background(BgDeep)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column {
            Text(strings.potOddsTitle, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(
                text = strings.potOddsSubtitle,
                color = TextSecondary,
                fontSize = 11.sp
            )
        }

        // 예시 프리셋
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            PresetChip("${strings.potOddsPresetPrefix} ${strings.presetFlushDraw}") {
                potText = "100"; betText = "50"
                equityMode = 1; outs = 9; streetOrdinal = DrawStreet.FLOP.ordinal
            }
            PresetChip("${strings.potOddsPresetPrefix} ${strings.presetPotBet}") {
                potText = "100"; betText = "100"
                equityMode = 0; equityText = "35"
            }
            PresetChip("${strings.potOddsPresetPrefix} ${strings.presetTurnCall}") {
                potText = "180"; betText = "90"
                equityMode = 0; equityText = "41"
            }
        }

        // 입력 카드
        SectionCard(title = strings.potSectionTitle) {
            AmountField(
                label = strings.potBeforeBetLabel,
                value = potText,
                onValueChange = { potText = it.sanitizedAmount() },
                placeholder = "100"
            )
            Spacer(modifier = Modifier.height(8.dp))
            AmountField(
                label = strings.betToCallLabel,
                value = betText,
                onValueChange = { betText = it.sanitizedAmount() },
                placeholder = "50"
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(strings.betSizeOfPotLabel, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(0.33 to "33%", 0.5 to "50%", 0.75 to "75%", 1.0 to "100%", 1.5 to strings.betOverbetLabel).forEach { (frac, label) ->
                    val selected = bet > 0 && pot > 0 && kotlin.math.abs(bet / pot - frac) < 0.01
                    MiniChip(label = label, selected = selected) { applyBetFraction(frac) }
                }
            }
        }

        // 내 확률 입력 카드
        SectionCard(title = strings.myEquitySectionTitle) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniChip(label = strings.modeOuts, selected = equityMode == 1, modifier = Modifier.weight(1f)) { equityMode = 1 }
                MiniChip(label = strings.modeDirectEquity, selected = equityMode == 0, modifier = Modifier.weight(1f)) { equityMode = 0 }
            }
            Spacer(modifier = Modifier.height(10.dp))

            if (equityMode == 1) {
                Text(strings.outsLabel, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StepperButton(label = "−", enabled = outs > 0) { outs = (outs - 1).coerceAtLeast(0) }
                    Text(
                        text = String.format(strings.outsCountTemplate, outs),
                        color = TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    StepperButton(label = "+", enabled = outs < 20) { outs = (outs + 1).coerceAtMost(20) }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DrawStreet.entries.forEach { ds ->
                        MiniChip(
                            label = if (ds == DrawStreet.FLOP) strings.flopStreetLabel else strings.turnStreetLabel,
                            selected = street == ds,
                            modifier = Modifier.weight(1f)
                        ) { streetOrdinal = ds.ordinal }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = String.format(strings.drawProbabilityTemplate, fmtPct(exactDrawPct), fmtPct(rule24Pct)),
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            } else {
                AmountField(
                    label = strings.equityManualLabel,
                    value = equityText,
                    onValueChange = { equityText = it.sanitizedAmount() },
                    placeholder = "35",
                    suffix = "%"
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = strings.equityManualHint,
                    color = TextMuted,
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        }

        // 결과 카드
        val verdictColor = when (result.verdict) {
            PotOddsVerdict.CALL -> AccentEmerald
            PotOddsVerdict.FOLD -> ActionRaise
            PotOddsVerdict.BORDERLINE -> AccentGold
            PotOddsVerdict.NO_BET -> TextSecondary
        }
        val verdictLabel = when (result.verdict) {
            PotOddsVerdict.CALL -> strings.verdictCall
            PotOddsVerdict.FOLD -> strings.verdictFold
            PotOddsVerdict.BORDERLINE -> strings.verdictBorderline
            PotOddsVerdict.NO_BET -> strings.verdictNoBet
        }
        val verdictDesc = when (result.verdict) {
            PotOddsVerdict.CALL -> String.format(strings.verdictCallDescTemplate, fmtPct(effectiveEquityPct))
            PotOddsVerdict.FOLD -> String.format(strings.verdictFoldDescTemplate, fmtPct(effectiveEquityPct))
            PotOddsVerdict.BORDERLINE -> strings.verdictBorderlineDesc
            PotOddsVerdict.NO_BET -> strings.verdictNoBetDesc
        }
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = BgCard,
            border = BorderStroke(1.5.dp, verdictColor.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(strings.requiredEquityLabel, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        Text(
                            text = fmtPct(result.requiredEquityPct),
                            color = AccentEmerald,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(strings.potOddsLabel, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        Text(
                            text = result.potOddsToOne?.let { "%.1f : 1".format(it) } ?: "—",
                            color = TextPrimary,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = verdictColor.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, verdictColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(verdictLabel, color = verdictColor, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
                        Text(
                            text = verdictDesc,
                            color = TextSecondary,
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                    }
                }

                EquityBar(label = strings.requiredEquityBarLabel, pct = result.requiredEquityPct, color = AccentGold)
                EquityBar(label = strings.myEquityBarLabel, pct = effectiveEquityPct, color = AccentEmerald)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(strings.callEvLabel, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = fmtSignedAmount(result.callEv),
                            color = if (result.callEv > 0) AccentEmerald else if (result.callEv < 0) ActionRaise else TextSecondary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(strings.mdfLabel, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = fmtPct(result.mdfPct),
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }

        // 설명 카드
        SectionCard(title = strings.potOddsHelpTitle) {
            Text(
                text = strings.potOddsHelpBody,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = BgCard,
        border = BorderStroke(1.dp, BorderSubtle),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun AmountField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    suffix: String = ""
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextMuted) },
            suffix = if (suffix.isNotEmpty()) {
                { Text(suffix, color = TextSecondary, fontSize = 13.sp) }
            } else null,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AccentEmerald,
                unfocusedBorderColor = BorderSubtle,
                cursorColor = AccentEmerald,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )
    }
}

@Composable
private fun MiniChip(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) AccentEmerald.copy(alpha = 0.22f) else BgElevated,
        border = BorderStroke(1.dp, if (selected) AccentEmerald else BorderSubtle),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            color = if (selected) AccentEmerald else TextSecondary,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun PresetChip(label: String, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = BgElevated,
        border = BorderStroke(1.dp, BorderSubtle),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            color = TextSecondary,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun StepperButton(label: String, enabled: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (enabled) BgElevated else BgCard,
        border = BorderStroke(1.dp, if (enabled) BorderSubtle else BorderSubtle.copy(alpha = 0.4f)),
        modifier = Modifier.clickable(enabled = enabled, onClick = onClick)
    ) {
        Text(
            text = label,
            color = if (enabled) TextPrimary else TextMuted,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun EquityBar(label: String, pct: Double, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Text(fmtPct(pct), color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(BgElevated)
        ) {
            val fraction = (pct.coerceIn(0.0, 100.0) / 100.0).toFloat()
            if (fraction > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .fillMaxHeight()
                        .background(color)
                )
            }
        }
    }
}
