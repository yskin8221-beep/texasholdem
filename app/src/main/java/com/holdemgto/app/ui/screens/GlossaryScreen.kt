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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.holdemgto.app.data.GlossaryCategory
import com.holdemgto.app.data.GlossaryData
import com.holdemgto.app.data.GlossaryEntry
import com.holdemgto.app.data.GlossaryLevel
import com.holdemgto.app.data.GlossaryRepository
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.data.localizedName
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.AccentGold
import com.holdemgto.app.ui.theme.BgCard
import com.holdemgto.app.ui.theme.BgDeep
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.TextMuted
import com.holdemgto.app.ui.theme.TextPrimary
import com.holdemgto.app.ui.theme.TextSecondary

private fun levelColor(level: GlossaryLevel): Color = when (level) {
    GlossaryLevel.BEGINNER -> AccentEmerald
    GlossaryLevel.INTERMEDIATE -> AccentGold
    GlossaryLevel.ADVANCED -> Color(0xFFF97316)
}

/**
 * 홀덤 용어 정리 탭.
 *
 * Android(기존 앱)와 Compose for Desktop(:desktopApp)가 동일한 컴포저블을 공유한다.
 * 따라서 이 파일은 Android 전용 API와 material-icons-extended를 사용하지 않는다.
 * 상태(검색어/카테고리/즐겨찾기/펼침)는 화면 내부 rememberSaveable로 유지한다.
 */
@Composable
fun GlossaryScreen(modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    // -1 = 전체, 그 외 GlossaryCategory.ordinal
    var categoryOrdinal by rememberSaveable { mutableIntStateOf(-1) }
    var favoritesOnly by rememberSaveable { mutableStateOf(false) }
    // 즐겨찾기는 CSV 문자열로 저장해 rememberSaveable이 기본 타입만 다루게 한다 (Desktop 호환)
    var favoritesCsv by rememberSaveable { mutableStateOf("") }
    var expandedId by rememberSaveable { mutableStateOf("") }
    val strings = LocalAppStrings.current

    val favoriteIds = remember(favoritesCsv) {
        if (favoritesCsv.isBlank()) emptySet<String>()
        else favoritesCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toSet()
    }
    val selectedCategory = GlossaryCategory.entries.getOrNull(categoryOrdinal)

    val results = remember(query, selectedCategory, favoritesOnly, favoriteIds) {
        GlossaryRepository.filter(query, selectedCategory, favoritesOnly, favoriteIds)
    }

    // 카테고리별 개수는 데이터가 정적이라 한 번만 센다 (스크롤/입력 리컴포지션 때마다 재계산하지 않음).
    val categoryCounts = remember {
        GlossaryCategory.entries.associateWith { GlossaryData.entriesIn(it).size }
    }

    fun toggleFavorite(id: String) {
        val next = favoriteIds.toMutableSet()
        if (id in next) next.remove(id) else next.add(id)
        favoritesCsv = next.joinToString(",")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BgDeep)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = strings.glossaryTitle,
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = String.format(strings.glossaryCountTemplate, GlossaryData.entries.size, results.size),
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = AccentGold.copy(alpha = 0.15f),
                border = BorderStroke(1.dp, AccentGold.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "★ ${favoriteIds.size}",
                    color = AccentGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
        }

        // Search
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text(strings.glossarySearchPlaceholder, fontSize = 12.sp, color = TextMuted)
            },
            leadingIcon = {
                Text("⌕", color = TextSecondary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    Text(
                        text = "×",
                        color = TextSecondary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { query = "" }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            },
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AccentEmerald,
                unfocusedBorderColor = BorderSubtle,
                cursorColor = AccentEmerald,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )

        // Category chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CategoryChip(
                label = String.format(strings.glossaryAllTemplate, GlossaryData.entries.size),
                selected = selectedCategory == null,
                accent = AccentEmerald,
                onClick = { categoryOrdinal = -1 }
            )
            GlossaryCategory.entries.forEach { category ->
                val count = categoryCounts[category] ?: 0
                CategoryChip(
                    label = "${strings.categoryLabel(category)} $count",
                    selected = selectedCategory == category,
                    accent = AccentEmerald,
                    onClick = { categoryOrdinal = category.ordinal }
                )
            }
            CategoryChip(
                label = strings.glossaryFavoritesOnly,
                selected = favoritesOnly,
                accent = AccentGold,
                onClick = { favoritesOnly = !favoritesOnly }
            )
        }

        if (results.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(BgCard)
                    .border(1.dp, BorderSubtle, RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(strings.glossaryEmptyTitle, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text(
                        strings.glossaryEmptyBody,
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = AccentEmerald.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, AccentEmerald),
                        modifier = Modifier.clickable {
                            query = ""
                            categoryOrdinal = -1
                            favoritesOnly = false
                        }
                    ) {
                        Text(
                            strings.glossaryResetFilters,
                            color = AccentEmerald,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(results, key = { it.id }) { entry ->
                    GlossaryEntryCard(
                        entry = entry,
                        expanded = expandedId == entry.id,
                        favorite = entry.id in favoriteIds,
                        onToggleExpand = {
                            expandedId = if (expandedId == entry.id) "" else entry.id
                        },
                        onToggleFavorite = { toggleFavorite(entry.id) },
                        onOpenRelated = { relatedId ->
                            expandedId = relatedId
                            GlossaryData.entry(relatedId)?.let { related ->
                                categoryOrdinal = -1
                                query = related.localizedName(strings.language)
                            }
                        }
                    )
                }
                item {
                    Text(
                        text = strings.glossaryTip,
                        color = TextMuted,
                        fontSize = 11.sp,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(
    label: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) accent.copy(alpha = 0.22f) else BgElevated,
        border = BorderStroke(1.dp, if (selected) accent else BorderSubtle),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            color = if (selected) accent else TextSecondary,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun GlossaryEntryCard(
    entry: GlossaryEntry,
    expanded: Boolean,
    favorite: Boolean,
    onToggleExpand: () -> Unit,
    onToggleFavorite: () -> Unit,
    onOpenRelated: (String) -> Unit
) {
    val strings = LocalAppStrings.current
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = BgCard,
        border = BorderStroke(1.dp, if (expanded) AccentEmerald.copy(alpha = 0.55f) else BorderSubtle),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = entry.term,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (entry.abbreviation.isNotBlank()) {
                        Surface(color = BgElevated, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = entry.abbreviation,
                                color = AccentGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = if (expanded) "▾" else "▸",
                        color = TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = if (favorite) "★" else "☆",
                    color = if (favorite) AccentGold else TextMuted,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onToggleFavorite)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(entry.localizedName(strings.language), color = TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Surface(
                    color = levelColor(entry.level).copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = strings.levelLabel(entry.level),
                        color = levelColor(entry.level),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Text(strings.categoryLabel(entry.category), color = TextMuted, fontSize = 10.sp)
            }

            Text(entry.shortIn(strings.language), color = TextSecondary, fontSize = 12.sp, lineHeight = 17.sp)

            // 관련 용어 조회는 항목 id 기준으로 캐시한다.
            val related = remember(entry.id) {
                entry.relatedIds.mapNotNull { GlossaryData.entry(it) }
            }

            if (expanded) {
                Text(entry.detailIn(strings.language), color = TextSecondary, fontSize = 12.sp, lineHeight = 18.sp)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(BgElevated)
                        .border(1.dp, BorderSubtle, RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(strings.glossaryExampleLabel, color = AccentEmerald, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(entry.exampleIn(strings.language), color = TextPrimary, fontSize = 12.sp, lineHeight = 17.sp)
                    }
                }

                if (entry.aliases.isNotEmpty()) {
                    Text(
                        text = String.format(strings.glossaryOtherExpressionsTemplate, entry.aliases.joinToString(" · ")),
                        color = TextMuted,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )
                }

                if (related.isNotEmpty()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                    ) {
                        related.forEach { rel ->
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = BgElevated,
                                border = BorderStroke(1.dp, BorderSubtle),
                                modifier = Modifier.clickable { onOpenRelated(rel.id) }
                            ) {
                                Text(
                                    text = String.format(strings.glossaryRelatedTemplate, rel.localizedName(strings.language), rel.term),
                                    color = TextSecondary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
