package com.holdemgto.app

import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.data.GlossaryData
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.data.localizedName
import com.holdemgto.app.engine.PostflopGtoAdvisor
import com.holdemgto.app.engine.PostflopSpot
import com.holdemgto.app.model.ActionFreq
import com.holdemgto.app.model.AppTab
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppStringsTest {

    @Test
    fun koreanTabTitlesMatchExistingUi() {
        val ko = AppStrings.forLanguage(AppLanguage.KO)
        assertEquals("GTO 검색", ko.tabTitle(AppTab.RANGE))
        assertEquals("실전 연습", ko.tabTitle(AppTab.TRAINER))
        assertEquals("승률 시뮬", ko.tabTitle(AppTab.SIMULATOR))
        assertEquals("리버 솔버", ko.tabTitle(AppTab.RIVER))
        assertEquals("용어 정리", ko.tabTitle(AppTab.GLOSSARY))
        assertEquals("팟 오즈", ko.tabTitle(AppTab.POT_ODDS))
    }

    @Test
    fun englishAndChineseTabTitlesAreProvided() {
        val en = AppStrings.forLanguage(AppLanguage.EN)
        val zh = AppStrings.forLanguage(AppLanguage.ZH)
        assertEquals("Pot Odds", en.tabTitle(AppTab.POT_ODDS))
        assertEquals("Glossary", en.tabTitle(AppTab.GLOSSARY))
        assertEquals("GTO Search", en.tabTitle(AppTab.RANGE))
        assertEquals("底池赔率", zh.tabTitle(AppTab.POT_ODDS))
        assertEquals("术语表", zh.tabTitle(AppTab.GLOSSARY))
        assertEquals("底池赔率计算器", zh.potOddsTitle)

        for (tab in AppTab.entries) {
            assertTrue("EN tab blank: $tab", en.tabTitle(tab).isNotBlank())
            assertTrue("ZH tab blank: $tab", zh.tabTitle(tab).isNotBlank())
        }
    }

    @Test
    fun japaneseAndVietnameseTabTitlesAreProvided() {
        val ja = AppStrings.forLanguage(AppLanguage.JA)
        val vi = AppStrings.forLanguage(AppLanguage.VI)
        assertEquals("ポットオッズ", ja.tabTitle(AppTab.POT_ODDS))
        assertEquals("用語集", ja.tabTitle(AppTab.GLOSSARY))
        assertEquals("GTO検索", ja.tabTitle(AppTab.RANGE))
        assertEquals("Pot Odds", vi.tabTitle(AppTab.POT_ODDS))
        assertEquals("Thuật ngữ", vi.tabTitle(AppTab.GLOSSARY))
        assertEquals("ポットオッズ計算機", ja.potOddsTitle)
        assertEquals("Máy tính Pot Odds", vi.potOddsTitle)

        for (tab in AppTab.entries) {
            assertTrue("JA tab blank: $tab", ja.tabTitle(tab).isNotBlank())
            assertTrue("VI tab blank: $tab", vi.tabTitle(tab).isNotBlank())
        }
    }

    @Test
    fun spanishPortugueseFrenchTabTitlesAreProvided() {
        val es = AppStrings.forLanguage(AppLanguage.ES)
        val pt = AppStrings.forLanguage(AppLanguage.PT)
        val fr = AppStrings.forLanguage(AppLanguage.FR)
        assertEquals("Pot Odds", es.tabTitle(AppTab.POT_ODDS))
        assertEquals("Glosario", es.tabTitle(AppTab.GLOSSARY))
        assertEquals("Buscar GTO", es.tabTitle(AppTab.RANGE))
        assertEquals("Pot Odds", pt.tabTitle(AppTab.POT_ODDS))
        assertEquals("Glossário", pt.tabTitle(AppTab.GLOSSARY))
        assertEquals("Busca GTO", pt.tabTitle(AppTab.RANGE))
        assertEquals("Pot Odds", fr.tabTitle(AppTab.POT_ODDS))
        assertEquals("Glossaire", fr.tabTitle(AppTab.GLOSSARY))
        assertEquals("Recherche GTO", fr.tabTitle(AppTab.RANGE))

        for (tab in AppTab.entries) {
            assertTrue("ES tab blank: $tab", es.tabTitle(tab).isNotBlank())
            assertTrue("PT tab blank: $tab", pt.tabTitle(tab).isNotBlank())
            assertTrue("FR tab blank: $tab", fr.tabTitle(tab).isNotBlank())
        }
    }

    @Test
    fun languageFromCodeFallsBackToKorean() {
        assertEquals(AppLanguage.KO, AppLanguage.fromCode("ko"))
        assertEquals(AppLanguage.EN, AppLanguage.fromCode("EN"))
        assertEquals(AppLanguage.ZH, AppLanguage.fromCode("zh"))
        assertEquals(AppLanguage.JA, AppLanguage.fromCode("ja"))
        assertEquals(AppLanguage.VI, AppLanguage.fromCode("VI"))
        assertEquals(AppLanguage.ES, AppLanguage.fromCode("es"))
        assertEquals(AppLanguage.PT, AppLanguage.fromCode("PT"))
        assertEquals(AppLanguage.FR, AppLanguage.fromCode("fr"))
        assertEquals(AppLanguage.KO, AppLanguage.fromCode(null))
        assertEquals(AppLanguage.KO, AppLanguage.fromCode("xx"))
        assertEquals(AppLanguage.KO, AppLanguage.fromCode(""))
    }

    @Test
    fun glossaryLocalizedNameSwitchesByLanguage() {
        val entry = GlossaryData.entry("pot-odds")!!
        assertEquals("팟 오즈", entry.localizedName(AppLanguage.KO))
        assertEquals("Pot Odds", entry.localizedName(AppLanguage.EN))
        assertEquals("底池赔率", entry.localizedName(AppLanguage.ZH))
        assertEquals("ポットオッズ", entry.localizedName(AppLanguage.JA))
        assertEquals("Pot odds", entry.localizedName(AppLanguage.VI))
        assertEquals("Pot odds", entry.localizedName(AppLanguage.ES))
        assertEquals("Pot Odds", entry.localizedName(AppLanguage.PT))
        assertEquals("Pot odds", entry.localizedName(AppLanguage.FR))
    }

    @Test
    fun engineExplanationsAreLocalizedWithoutKorean() {
        val advice = PostflopGtoAdvisor.advise(
            hero = Card.parse("As") to Card.parse("Ks"),
            board = listOf(Card.parse("Qd"), Card.parse("7c"), Card.parse("2s")),
            spot = PostflopSpot.IP_CBET,
            equityPct = 55.0,
            strings = AppStrings.JAPANESE
        )
        assertTrue("advisor rationale still Korean: ${advice.rationale}", advice.rationale.none { it in '\uAC00'..'\uD7A3' })
        assertTrue("made label blank", advice.madeHandLabel.isNotBlank())

        val note = GtoPreflopRepository.localizedNote(
            PreflopScenario.RFI, Position.BTN, null, 100, "AKs", HandType.SUITED,
            ActionFreq(1f, 0f, 0f), AppLanguage.VI
        )
        assertTrue("preflop note missing label: $note", note.contains("AKs"))
        assertTrue("preflop note still Korean: $note", note.none { it in '\uAC00'..'\uD7A3' })
    }

    @Test
    fun templatesFormatInAllLanguages() {
        for (lang in AppLanguage.entries) {
            val s = AppStrings.forLanguage(lang)
            val count = String.format(s.glossaryCountTemplate, 83, 5)
            assertTrue("$lang count template: $count", count.contains("83") && count.contains("5"))
            val score = String.format(s.trainerScoreTemplate, 3, 2, 9)
            assertTrue("$lang score template: $score", score.contains("3") && score.contains("9"))
            val choice = String.format(s.myChoiceTemplate, "Raise / Bet", 42)
            assertTrue("$lang choice template: $choice", choice.contains("42%") && !choice.contains("%%"))
            assertTrue("$lang help body blank", s.potOddsHelpBody.isNotBlank())
            assertTrue("$lang pot odds title blank", s.potOddsTitle.isNotBlank())
            assertTrue("$lang combos template", String.format(s.combosTemplate, 12).contains("12"))
            val note = String.format(s.noteTemplate, 100, "BTN", "AKs", s.noteActionRaise, 80, 20, 0, s.noteSuitedPlayability, "")
            assertTrue("$lang note template: $note", note.contains("AKs") && note.contains("80%"))
            val prompt = String.format(s.trainerPromptRfiTemplate, 100, "BTN", "AKs")
            assertTrue("$lang trainer prompt: $prompt", prompt.contains("AKs"))
            val riverExpl = String.format(s.trainerRiverOopExplanationTemplate, 1.5, 60, 40, 1.25)
            assertTrue("$lang river explanation: $riverExpl", riverExpl.contains("60%"))
            assertTrue("$lang sim trials template", String.format(s.simTrialsTemplate, 100, 1.5).contains("100"))
            assertTrue("$lang saved button template", String.format(s.riverSavedButtonTemplate, 3).contains("3"))
            val savedEv = String.format(s.riverSavedEvTemplate, "8.25", "9.75", "13.5")
            assertTrue("$lang saved EV template: $savedEv", savedEv.contains("8.25") && savedEv.contains("13.5"))
        }
    }
}
