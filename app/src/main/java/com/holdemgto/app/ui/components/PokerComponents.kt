package com.holdemgto.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.Rank
import com.holdemgto.app.model.Suit
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.SuitClub
import com.holdemgto.app.ui.theme.SuitDiamond
import com.holdemgto.app.ui.theme.SuitHeart
import com.holdemgto.app.ui.theme.SuitSpade
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

fun suitColor(suit: Suit): Color = when (suit) {
    Suit.SPADE -> SuitSpade
    Suit.HEART -> SuitHeart
    Suit.DIAMOND -> SuitDiamond
    Suit.CLUB -> SuitClub
}

@Composable
fun PlayingCardView(
    card: Card?,
    placeholder: String = "?",
    width: Dp = 48.dp,
    height: Dp = 66.dp,
    onClick: (() -> Unit)? = null
) {
    val shape = RoundedCornerShape(8.dp)
    Surface(
        modifier = Modifier
            .size(width, height)
            .clip(shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = shape,
        color = if (card != null) Color(0xFF101926) else BgCard,
        border = BorderStroke(
            width = 1.2.dp,
            color = if (card != null) suitColor(card.suit).copy(alpha = 0.65f) else BorderSubtle
        )
    ) {
        if (card != null) {
            val sColor = suitColor(card.suit)
            Column(
                modifier = Modifier.padding(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = card.rank.symbol,
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 18.sp
                )
                Text(
                    text = card.suit.symbol,
                    color = sColor,
                    fontSize = 17.sp,
                    lineHeight = 17.sp
                )
            }
        } else {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = placeholder,
                    color = TextMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun SegmentedFrequencyBar(
    segments: List<Pair<Color, Float>>,
    height: Dp = 12.dp,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(6.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
            .background(BgElevated)
    ) {
        segments.forEach { (color, weight) ->
            if (weight > 0.005f) {
                Box(
                    modifier = Modifier
                        .weight(weight)
                        .fillMaxHeight()
                        .background(color)
                )
            }
        }
    }
}

@Composable
fun CardPickerDialog(
    title: String,
    disabledIds: Set<Int>,
    onPick: (Card) -> Unit,
    onDismiss: () -> Unit
) {
    val strings = LocalAppStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = BgCard,
        title = {
            Text(text = title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        },
        text = {
            Column {
                Text(
                    text = strings.cardPickerDesc,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                // 4 columns x 13 ranks (A down to 2)
                val allCards = Rank.DESCENDING.flatMap { r ->
                    Suit.entries.map { s -> Card(r, s) }
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    items(allCards, key = { it.id }) { card ->
                        val isUsed = card.id in disabledIds
                        val sColor = suitColor(card.suit)
                        Box(
                            modifier = Modifier
                                .height(34.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isUsed) Color(0xFF0C121A) else BgElevated)
                                .border(
                                    1.dp,
                                    if (isUsed) BorderSubtle.copy(alpha = 0.3f) else sColor.copy(alpha = 0.45f),
                                    RoundedCornerShape(6.dp)
                                )
                                .alpha(if (isUsed) 0.28f else 1f)
                                .clickable(enabled = !isUsed) { onPick(card) },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = card.rank.symbol,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(
                                    text = card.suit.symbol,
                                    color = sColor,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.close, color = AccentEmerald)
            }
        }
    )
}
