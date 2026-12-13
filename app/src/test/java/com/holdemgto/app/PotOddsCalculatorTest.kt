package com.holdemgto.app

import com.holdemgto.app.engine.DrawStreet
import com.holdemgto.app.engine.PotOddsCalculator
import com.holdemgto.app.engine.PotOddsVerdict
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PotOddsCalculatorTest {

    @Test
    fun requiredEquityMatchesKnownCases() {
        // 팟 100, 벳 50 → 50 / 200 = 25%
        assertEquals(25.0, PotOddsCalculator.requiredEquityPct(100.0, 50.0), 1e-9)
        // 팟 100, 벳 100 (팟 벳) → 100 / 300 = 33.33%
        assertEquals(33.3333, PotOddsCalculator.requiredEquityPct(100.0, 100.0), 0.001)
        // 팟 90, 벳 30 → 30 / 150 = 20%
        assertEquals(20.0, PotOddsCalculator.requiredEquityPct(90.0, 30.0), 1e-9)
        // 벳이 없으면 필요 에퀴티 0
        assertEquals(0.0, PotOddsCalculator.requiredEquityPct(100.0, 0.0), 1e-9)
    }

    @Test
    fun potOddsRatioAndMdfAreConsistent() {
        // (100+50)/50 = 3.0 : 1
        assertEquals(3.0, PotOddsCalculator.potOddsToOne(100.0, 50.0)!!, 1e-9)
        assertNull(PotOddsCalculator.potOddsToOne(100.0, 0.0))
        // MDF = 100/(100+50) = 66.67%
        assertEquals(66.6667, PotOddsCalculator.mdfPct(100.0, 50.0), 0.001)
        // 팟 오즈 3:1 ↔ 필요 에퀴티 25% 관계: odds/(odds+1) 의 역수
        val required = PotOddsCalculator.requiredEquityPct(100.0, 50.0) / 100.0
        val fromOdds = 1.0 / (PotOddsCalculator.potOddsToOne(100.0, 50.0)!! + 1.0)
        assertEquals(required, fromOdds, 1e-9)
    }

    @Test
    fun callEvIsZeroAtRequiredEquityAndPositiveAbove() {
        // 에퀴티 25% (=필요 에퀴티)에서는 EV 0
        assertEquals(0.0, PotOddsCalculator.callEv(100.0, 50.0, 25.0), 1e-9)
        // 에퀴티 35%: 0.35*150 - 0.65*50 = 52.5 - 32.5 = +20
        assertEquals(20.0, PotOddsCalculator.callEv(100.0, 50.0, 35.0), 1e-9)
        // 에퀴티 15%: 0.15*150 - 0.85*50 = 22.5 - 42.5 = -20
        assertEquals(-20.0, PotOddsCalculator.callEv(100.0, 50.0, 15.0), 1e-9)
    }

    @Test
    fun verdictClassifiesCallFoldBorderlineAndNoBet() {
        assertEquals(PotOddsVerdict.CALL, PotOddsCalculator.verdict(100.0, 50.0, 35.0))
        assertEquals(PotOddsVerdict.FOLD, PotOddsCalculator.verdict(100.0, 50.0, 15.0))
        assertEquals(PotOddsVerdict.BORDERLINE, PotOddsCalculator.verdict(100.0, 50.0, 25.2))
        assertEquals(PotOddsVerdict.NO_BET, PotOddsCalculator.verdict(100.0, 0.0, 50.0))
    }

    @Test
    fun drawProbabilityExactMatchesHandCalculation() {
        // 플랍 플러시 드로우 9아웃: 남은 덱 47장(내 2 + 보드 3), 2장 중 최소 1장 아웃
        // 1 - C(38,2)/C(47,2) = 1 - 703/1081 ≈ 34.97%
        val flopFlush = PotOddsCalculator.drawProbabilityPct(9, DrawStreet.FLOP)
        assertEquals(34.97, flopFlush, 0.05)
        // 턴 9아웃: 9/46 ≈ 19.57%
        val turnFlush = PotOddsCalculator.drawProbabilityPct(9, DrawStreet.TURN)
        assertEquals(19.565, turnFlush, 0.01)
        assertEquals(0.0, PotOddsCalculator.drawProbabilityPct(0, DrawStreet.FLOP), 1e-9)
        assertTrue(PotOddsCalculator.drawProbabilityPct(8, DrawStreet.FLOP) > 0.0)
    }

    @Test
    fun ruleOf24ApproximatesExactDrawOdds() {
        assertEquals(36.0, PotOddsCalculator.ruleOf24Pct(9, DrawStreet.FLOP), 1e-9)
        assertEquals(18.0, PotOddsCalculator.ruleOf24Pct(9, DrawStreet.TURN), 1e-9)
        // 거트샷 4아웃: 플랍 16%, 턴 8%
        assertEquals(16.0, PotOddsCalculator.ruleOf24Pct(4, DrawStreet.FLOP), 1e-9)
        assertEquals(8.0, PotOddsCalculator.ruleOf24Pct(4, DrawStreet.TURN), 1e-9)
    }

    @Test
    fun calculateBundleCombinesAllOutputs() {
        val result = PotOddsCalculator.calculate(100.0, 50.0, 35.0)
        assertEquals(25.0, result.requiredEquityPct, 1e-9)
        assertEquals(3.0, result.potOddsToOne!!, 1e-9)
        assertEquals(20.0, result.callEv, 1e-9)
        assertEquals(PotOddsVerdict.CALL, result.verdict)
        assertTrue(result.mdfPct in 66.0..67.0)
    }
}
