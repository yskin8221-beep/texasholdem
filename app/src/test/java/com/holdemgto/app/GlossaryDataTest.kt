package com.holdemgto.app

import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.GlossaryCategory
import com.holdemgto.app.data.GlossaryData
import com.holdemgto.app.data.GlossaryRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GlossaryDataTest {

    @Test
    fun entriesAreCompleteAndUnique() {
        val entries = GlossaryData.entries
        assertTrue("용어 수가 너무 적음: ${entries.size}", entries.size >= 50)

        val ids = entries.map { it.id }
        assertEquals("중복 id 존재", ids.size, ids.distinct().size)
        assertTrue("빈 id 존재", ids.none { it.isBlank() })

        val termKeys = entries.map { (it.term + "|" + it.abbreviation).lowercase() }
        assertEquals("중복 (term, abbreviation) 존재", termKeys.size, termKeys.distinct().size)

        for (entry in entries) {
            assertTrue("${entry.id}: term 비어있음", entry.term.isNotBlank())
            assertTrue("${entry.id}: koreanName 비어있음", entry.koreanName.isNotBlank())
            assertTrue("${entry.id}: shortDefinition 비어있음", entry.shortDefinition.isNotBlank())
            assertTrue("${entry.id}: detail 비어있음", entry.detail.isNotBlank())
            assertTrue("${entry.id}: example 비어있음", entry.example.isNotBlank())
        }
    }

    @Test
    fun everyCategoryHasEnoughEntriesAndRelatedIdsResolve() {
        for (category in GlossaryCategory.entries) {
            val count = GlossaryData.entriesIn(category).size
            assertTrue("${category.label} 항목 부족: $count", count >= 4)
        }
        val ids = GlossaryData.entries.map { it.id }.toSet()
        for (entry in GlossaryData.entries) {
            for (relatedId in entry.relatedIds) {
                assertTrue("${entry.id}: 관련 용어 $relatedId 없음", relatedId in ids)
            }
        }
    }

    @Test
    fun searchFindsByEnglishKoreanAbbreviationAndAlias() {
        assertTrue(GlossaryRepository.search("VPIP").any { it.id == "vpip" })
        assertTrue(GlossaryRepository.search("팟오즈").any { it.id == "pot-odds" })
        assertTrue(GlossaryRepository.search("팟 오즈").any { it.id == "pot-odds" })
        assertTrue(GlossaryRepository.search("button").any { it.id == "button" })
        assertTrue(GlossaryRepository.search("버튼").any { it.id == "button" })
        assertTrue(GlossaryRepository.search("씨벳").any { it.id == "c-bet" })
    }

    @Test
    fun everyEntryHasAllLanguageTranslations() {
        for (entry in GlossaryData.entries) {
            for (lang in listOf(AppLanguage.EN, AppLanguage.ZH, AppLanguage.JA, AppLanguage.VI, AppLanguage.ES, AppLanguage.PT, AppLanguage.FR)) {
                val text = entry.translations[lang]
                assertTrue("${entry.id}: $lang 번역 없음", text != null)
                assertTrue("${entry.id}: $lang name 비어있음", text!!.name.isNotBlank())
                assertTrue("${entry.id}: $lang short 비어있음", text.shortDefinition.isNotBlank())
                assertTrue("${entry.id}: $lang detail 비어있음", text.detail.isNotBlank())
                assertTrue("${entry.id}: $lang example 비어있음", text.example.isNotBlank())
                // 비한국어 언어의 짧은 설명이 한국어 원문 그대로면 현지화 누락으로 본다.
                assertTrue(
                    "${entry.id}: $lang short가 한국어 원문과 동일",
                    entry.shortIn(lang) != entry.shortDefinition
                )
            }
        }
    }

    @Test
    fun searchFindsByLocalizedName() {
        assertTrue(GlossaryRepository.search("ポットオッズ").any { it.id == "pot-odds" })
        assertTrue(GlossaryRepository.search("底池赔率").any { it.id == "pot-odds" })
    }

    @Test
    fun searchSupportsChoseongInitials() {
        // 팟오즈 → ㅍㅇㅈ, 블라인드 → ㅂㄹㅇㄷ
        assertTrue(GlossaryRepository.search("ㅍㅇㅈ").any { it.id == "pot-odds" })
        assertTrue(GlossaryRepository.search("ㅂㄹㅇㄷ").any { it.id == "blind" })
    }

    @Test
    fun categoryFilterPartitionsTotalEntries() {
        val total = GlossaryData.entries.size
        val sumByCategory = GlossaryCategory.entries.sumOf { GlossaryData.entriesIn(it).size }
        assertEquals(total, sumByCategory)
        assertEquals(total, GlossaryRepository.search("").size)

        val basicOnly = GlossaryRepository.search("", GlossaryCategory.BASIC)
        assertTrue(basicOnly.isNotEmpty())
        assertTrue(basicOnly.all { it.category == GlossaryCategory.BASIC })
    }

    @Test
    fun favoritesFilterKeepsOnlyBookmarkedEntries() {
        val favorites = setOf("vpip", "pot-odds")
        val filtered = GlossaryRepository.filter("", null, favoritesOnly = true, favoriteIds = favorites)
        assertEquals(2, filtered.size)
        assertTrue(filtered.all { it.id in favorites })

        val all = GlossaryRepository.filter("", null, favoritesOnly = false, favoriteIds = favorites)
        assertEquals(GlossaryData.entries.size, all.size)
    }
}
