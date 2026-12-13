package com.holdemgto.app.desktop

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.data.GlossaryCategory
import com.holdemgto.app.data.LocalAppStrings
import com.holdemgto.app.data.localizedName
import com.holdemgto.app.data.GlossaryData
import com.holdemgto.app.data.GlossaryRepository
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.engine.DrawStreet
import com.holdemgto.app.engine.HoldemNativeBridge
import com.holdemgto.app.engine.PotOddsCalculator
import com.holdemgto.app.engine.PotOddsVerdict
import com.holdemgto.app.engine.RangeParser
import com.holdemgto.app.model.AppTab
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import com.holdemgto.app.model.TabOrder
import com.holdemgto.app.ui.screens.GlossaryScreen
import com.holdemgto.app.ui.screens.PotOddsScreen
import com.holdemgto.app.ui.theme.AccentEmerald
import com.holdemgto.app.ui.theme.BgElevated
import com.holdemgto.app.ui.theme.BgSurface
import com.holdemgto.app.ui.theme.BorderSubtle
import com.holdemgto.app.ui.theme.HoldemGtoTheme
import com.holdemgto.app.ui.theme.TextSecondary
import kotlin.math.abs
import kotlin.system.exitProcess

/**
 * 데스크탑 디버깅/QA 진입점.
 *
 * 실행 방법:
 *  - GUI (용어 탭을 PC 창에서 디버깅):  .\gradlew.bat :desktopApp:run
 *  - 헤드리스 QA (창 없이 검증만):      .\gradlew.bat :desktopApp:run --args="--qa"
 *
 * GUI는 Android 앱과 동일한 GlossaryScreen/Theme 소스를 공유하므로,
 * PC에서 브레이크포인트를 찍고 화면을 바로 확인할 수 있다.
 * --qa 모드는 용어 데이터 무결성 + 검색 + 핵심 엔진(레인지 파서/프리플랍 매트릭스/에퀴티/리버 CFR)
 * 스모크 체크를 JVM 폴백으로 실행하고, 실패 시 종료 코드 1을 반환한다.
 */
fun main(args: Array<String>) {
    if ("--qa" in args || "--headless" in args || "qa" in args) {
        val ok = runDesktopQaChecks()
        println(if (ok) "[DESKTOP QA] ALL CHECKS PASSED" else "[DESKTOP QA] FAILURES FOUND")
        exitProcess(if (ok) 0 else 1)
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Holdem GTO — Glossary / Pot Odds (Desktop QA)",
            state = WindowState(width = 1180.dp, height = 820.dp)
        ) {
            HoldemGtoTheme {
                var showPotOdds by remember { mutableStateOf(false) }
                var language by remember { mutableStateOf(AppLanguage.KO) }
                val currentStrings = AppStrings.forLanguage(language)
                CompositionLocalProvider(LocalAppStrings provides currentStrings) {
                    Column(modifier = Modifier.fillMaxSize().background(BgSurface)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DesktopTabButton(
                                label = currentStrings.tabGlossary,
                                selected = !showPotOdds,
                                onClick = { showPotOdds = false }
                            )
                            DesktopTabButton(
                                label = currentStrings.potOddsTitle,
                                selected = showPotOdds,
                                onClick = { showPotOdds = true }
                            )
                            Text(
                                text = "Desktop QA",
                                color = TextSecondary,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(start = 8.dp, top = 8.dp)
                            )
                            // 언어 토글 (Android 앱 상단 칩과 동일 동작, 데스크탑에서는 영구 저장하지 않음)
                            AppLanguage.entries.forEach { lang ->
                                DesktopTabButton(
                                    label = lang.nativeLabel,
                                    selected = language == lang,
                                    onClick = { language = lang }
                                )
                            }
                        }
                        if (showPotOdds) {
                            PotOddsScreen(modifier = Modifier.fillMaxSize())
                        } else {
                            GlossaryScreen(modifier = Modifier.fillMaxSize())
                        }
                    }
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun DesktopTabButton(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) AccentEmerald.copy(alpha = 0.22f) else BgElevated,
        border = BorderStroke(1.dp, if (selected) AccentEmerald else BorderSubtle),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            color = if (selected) AccentEmerald else TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        )
    }
}

private fun runDesktopQaChecks(): Boolean {
    var passed = 0
    var failed = 0

    fun check(name: String, condition: Boolean, detail: String = "") {
        if (condition) {
            passed++
            println("  PASS  $name${if (detail.isNotEmpty()) " — $detail" else ""}")
        } else {
            failed++
            println("  FAIL  $name${if (detail.isNotEmpty()) " — $detail" else ""}")
        }
    }

    println("[DESKTOP QA] Holdem GTO desktop checks")
    println("  nativeLoaded=${HoldemNativeBridge.isNativeLoaded} (false면 JVM 폴백으로 검증)")

    // 1) 용어 데이터 무결성
    println("[1/5] Glossary data integrity")
    val entries = GlossaryData.entries
    check("용어 50개 이상", entries.size >= 50, "${entries.size}개")
    check("id 중복 없음", entries.map { it.id }.distinct().size == entries.size)
    check(
        "모든 항목 정의/상세/예시 존재",
        entries.all { it.term.isNotBlank() && it.koreanName.isNotBlank() && it.shortDefinition.isNotBlank() && it.detail.isNotBlank() && it.example.isNotBlank() }
    )
    check(
        "모든 카테고리 4개 이상",
        GlossaryCategory.entries.all { GlossaryData.entriesIn(it).size >= 4 },
        GlossaryCategory.entries.joinToString { "${it.label}=${GlossaryData.entriesIn(it).size}" }
    )
    val ids = entries.map { it.id }.toSet()
    check("관련 용어 참조가 모두 존재", entries.all { e -> e.relatedIds.all { it in ids } })

    // 2) 용어 검색 (한글/영문/약어/초성/카테고리/즐겨찾기)
    println("[2/5] Glossary search")
    check("검색: VPIP", GlossaryRepository.search("VPIP").any { it.id == "vpip" })
    check("검색: 팟 오즈", GlossaryRepository.search("팟 오즈").any { it.id == "pot-odds" })
    check("검색: 버튼", GlossaryRepository.search("버튼").any { it.id == "button" })
    check("검색: 초성 ㅍㅇㅈ", GlossaryRepository.search("ㅍㅇㅈ").any { it.id == "pot-odds" })
    check(
        "카테고리 필터 합계 = 전체",
        GlossaryCategory.entries.sumOf { GlossaryData.entriesIn(it).size } == entries.size
    )
    check(
        "즐겨찾기 필터",
        GlossaryRepository.filter("", null, favoritesOnly = true, favoriteIds = setOf("vpip")).map { it.id } == listOf("vpip")
    )

    // 3) 엔진 스모크 (순수 Kotlin 로직, 데스크탑 JVM에서 그대로 실행)
    println("[3/5] Engine smoke checks (JVM path)")
    val qqPlus = RangeParser.parse("QQ+")
    check("RangeParser QQ+ = 18콤보", qqPlus.combos.size == 18, "${qqPlus.combos.size}콤보")

    val matrix = GtoPreflopRepository.getMatrix(PreflopScenario.RFI, Position.BTN, stackBb = 100)
    check("프리플랍 매트릭스 169셀/1326콤보", matrix.size == 169 && matrix.sumOf { it.combos } == 1326)

    val hero = RangeParser.parse("AsAh").combos
    val villain = RangeParser.parse("KsKh").combos
    if (hero.isNotEmpty() && villain.isNotEmpty()) {
        val eq = HoldemNativeBridge.simulateEquity(hero, villain, emptyList(), trials = 20_000, seed = 42L)
        check(
            "AA vs KK 에퀴티 75~90%",
            eq.heroEquityPct in 75.0..90.0,
            "heroEquity=${"%.1f".format(eq.heroEquityPct)}% usedNative=${eq.usedNative}"
        )
    } else {
        check("AA vs KK 콤보 파싱", false, "hero=${hero.size}, villain=${villain.size}")
    }

    // 4) 팟 오즈 계산 + 탭 순서 인코딩
    println("[4/5] Pot odds calculator + tab order + language")
    val potOdds = PotOddsCalculator.calculate(100.0, 50.0, 35.0)
    check(
        "팟 오즈: 필요 에퀴티 25% / 3.0:1 / EV +20",
        abs(potOdds.requiredEquityPct - 25.0) < 1e-9 &&
            abs((potOdds.potOddsToOne ?: 0.0) - 3.0) < 1e-9 &&
            abs(potOdds.callEv - 20.0) < 1e-9 &&
            potOdds.verdict == PotOddsVerdict.CALL,
        "required=${potOdds.requiredEquityPct}% odds=${potOdds.potOddsToOne} ev=${potOdds.callEv}"
    )
    val flopFlushPct = PotOddsCalculator.drawProbabilityPct(9, DrawStreet.FLOP)
    check(
        "팟 오즈: 플랍 9아웃 ≈ 34.97%",
        abs(flopFlushPct - 34.97) < 0.05,
        "exact=${"%.2f".format(flopFlushPct)}% rule24=${PotOddsCalculator.ruleOf24Pct(9, DrawStreet.FLOP)}%"
    )
    val decodedOrder = TabOrder.decode("POT_ODDS,BOGUS,POT_ODDS,RANGE")
    check(
        "탭 순서: 디코드 시 중복/오염 제거 + 전체 탭 복원",
        decodedOrder.size == AppTab.entries.size &&
            decodedOrder[0] == AppTab.POT_ODDS &&
            decodedOrder[1] == AppTab.RANGE &&
            decodedOrder.toSet() == AppTab.entries.toSet(),
        decodedOrder.joinToString { it.name }
    )
    check(
        "탭 순서: 드래그 이동(moved) 라운드트립",
        TabOrder.decode(TabOrder.encode(TabOrder.moved(TabOrder.DEFAULT_ORDER, 0, 2))) ==
            TabOrder.moved(TabOrder.DEFAULT_ORDER, 0, 2)
    )

    val potOddsEntry = GlossaryData.entry("pot-odds")
    check(
        "언어: KO 기본 탭 이름 유지 + EN/ZH/JA/VI/ES/PT/FR 전환",
        AppStrings.KOREAN.tabTitle(AppTab.RANGE) == "GTO 검색" &&
            AppStrings.ENGLISH.tabTitle(AppTab.POT_ODDS) == "Pot Odds" &&
            AppStrings.CHINESE.tabTitle(AppTab.POT_ODDS) == "底池赔率" &&
            AppStrings.CHINESE.glossaryTitle == "术语表" &&
            AppStrings.JAPANESE.tabTitle(AppTab.POT_ODDS) == "ポットオッズ" &&
            AppStrings.VIETNAMESE.tabTitle(AppTab.GLOSSARY) == "Thuật ngữ" &&
            AppStrings.forLanguage(AppLanguage.ES).tabTitle(AppTab.GLOSSARY) == "Glosario" &&
            AppStrings.forLanguage(AppLanguage.PT).tabTitle(AppTab.GLOSSARY) == "Glossário" &&
            AppStrings.forLanguage(AppLanguage.FR).tabTitle(AppTab.GLOSSARY) == "Glossaire" &&
            AppLanguage.fromCode("xx") == AppLanguage.KO &&
            AppLanguage.fromCode("EN") == AppLanguage.EN &&
            AppLanguage.fromCode("ja") == AppLanguage.JA &&
            AppLanguage.fromCode("vi") == AppLanguage.VI &&
            AppLanguage.fromCode("es") == AppLanguage.ES &&
            AppLanguage.fromCode("pt") == AppLanguage.PT &&
            AppLanguage.fromCode("fr") == AppLanguage.FR,
        "EN=${AppStrings.ENGLISH.tabTitle(AppTab.POT_ODDS)}, ZH=${AppStrings.CHINESE.tabTitle(AppTab.POT_ODDS)}, JA=${AppStrings.JAPANESE.tabTitle(AppTab.POT_ODDS)}, VI=${AppStrings.VIETNAMESE.tabTitle(AppTab.POT_ODDS)}"
    )
    check(
        "언어: 용어 표시명 언어별 번역명",
        potOddsEntry != null &&
            potOddsEntry.localizedName(AppLanguage.KO) == "팟 오즈" &&
            potOddsEntry.localizedName(AppLanguage.EN) == "Pot Odds" &&
            potOddsEntry.localizedName(AppLanguage.ZH) == "底池赔率" &&
            potOddsEntry.localizedName(AppLanguage.JA) == "ポットオッズ" &&
            potOddsEntry.localizedName(AppLanguage.VI) == "Pot odds" &&
            potOddsEntry.localizedName(AppLanguage.ES) == "Pot odds" &&
            potOddsEntry.localizedName(AppLanguage.PT) == "Pot Odds" &&
            potOddsEntry.localizedName(AppLanguage.FR) == "Pot odds"
    )
    check(
        "언어: 모든 용어에 EN/ZH/JA/VI/ES/PT/FR 본문 번역 존재",
        entries.all { entry ->
            listOf(AppLanguage.EN, AppLanguage.ZH, AppLanguage.JA, AppLanguage.VI, AppLanguage.ES, AppLanguage.PT, AppLanguage.FR).all { lang ->
                val t = entry.translations[lang]
                t != null && t.name.isNotBlank() && t.shortDefinition.isNotBlank() &&
                    t.detail.isNotBlank() && t.example.isNotBlank()
            }
        }
    )

    // 5) 리버 CFR 정합성 (상수합: OOP EV + IP EV == 팟)
    println("[5/5] River CFR constant-sum check")
    val board = listOf("Ks", "Qd", "7c", "4h", "2s").map(Card::parse)
    val boardMask = board.map { it.id }.toSet()
    val oop = RangeParser.parse("KK, AK, A5s", boardMask).combos
    val ip = RangeParser.parse("AA, KQ, 98s", boardMask).combos
    if (oop.isNotEmpty() && ip.isNotEmpty()) {
        val cfr = HoldemNativeBridge.solveRiverCfr(
            board = board,
            oopCombos = oop,
            ipCombos = ip,
            potSize = 18.0,
            effectiveStack = 50.0,
            betFraction = 0.75,
            iterations = 150
        )
        val evSum = cfr.oopRangeEv + cfr.ipRangeEv
        check("리버 CFR EV 합 == 팟(18.0)", abs(evSum - 18.0) < 0.05, "evSum=$evSum (oop=${cfr.oopRangeEv}, ip=${cfr.ipRangeEv})")
    } else {
        check("리버 CFR 콤보 파싱", false, "oop=${oop.size}, ip=${ip.size}")
    }

    println("[DESKTOP QA] passed=$passed failed=$failed")
    return failed == 0
}
