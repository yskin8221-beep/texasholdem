package com.holdemgto.app

import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.engine.HandCategory
import com.holdemgto.app.engine.HoldemNativeBridge
import com.holdemgto.app.engine.PokerEvaluator
import com.holdemgto.app.engine.PostflopGtoAdvisor
import com.holdemgto.app.engine.PostflopSpot
import com.holdemgto.app.engine.RangeParser
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs

class HoldemGtoEngineTest {

    @Test
    fun evaluatorRanksHandCategoriesCorrectly() {
        val royalFlush = listOf("As", "Ks", "Qs", "Js", "Ts", "2d", "3c").map(Card::parse)
        val wheelSf = listOf("5h", "4h", "3h", "2h", "Ah", "Kd", "Qc").map(Card::parse)
        val quads = listOf("Ac", "Ad", "Ah", "As", "Kd", "2c", "3h").map(Card::parse)
        val fullHouse = listOf("Ks", "Kd", "Kh", "9c", "9d", "2s", "3s").map(Card::parse)
        val flush = listOf("Ac", "Tc", "7c", "4c", "2c", "Kd", "Qh").map(Card::parse)
        val wheelStraight = listOf("As", "2d", "3c", "4h", "5s", "Kd", "Qc").map(Card::parse)
        val trips = listOf("Qs", "Qd", "Qh", "Ac", "9s", "4d", "2c").map(Card::parse)
        val twoPair = listOf("Js", "Jd", "8c", "8h", "As", "4d", "2c").map(Card::parse)
        val onePair = listOf("Ts", "Td", "Ac", "Kh", "7s", "4d", "2c").map(Card::parse)
        val highCard = listOf("As", "Kd", "Qc", "9h", "5s", "3d", "2c").map(Card::parse)

        val scores = listOf(
            royalFlush, wheelSf, quads, fullHouse, flush,
            wheelStraight, trips, twoPair, onePair, highCard
        ).map(PokerEvaluator::evaluateCards)

        assertEquals(HandCategory.STRAIGHT_FLUSH, HandCategory.fromScore(scores[0]))
        assertEquals(HandCategory.STRAIGHT_FLUSH, HandCategory.fromScore(scores[1]))
        assertEquals(HandCategory.FOUR_OF_A_KIND, HandCategory.fromScore(scores[2]))
        assertEquals(HandCategory.FULL_HOUSE, HandCategory.fromScore(scores[3]))
        assertEquals(HandCategory.FLUSH, HandCategory.fromScore(scores[4]))
        assertEquals(HandCategory.STRAIGHT, HandCategory.fromScore(scores[5]))
        assertEquals(HandCategory.THREE_OF_A_KIND, HandCategory.fromScore(scores[6]))
        assertEquals(HandCategory.TWO_PAIR, HandCategory.fromScore(scores[7]))
        assertEquals(HandCategory.ONE_PAIR, HandCategory.fromScore(scores[8]))
        assertEquals(HandCategory.HIGH_CARD, HandCategory.fromScore(scores[9]))

        for (i in 0 until scores.lastIndex) {
            assertTrue("Expected score[$i] > score[${i + 1}]", scores[i] > scores[i + 1])
        }
    }

    @Test
    fun preflopSeedingCoversAll3042SpotsAcrossStacks() {
        var totalSpots = 0
        for (stack in GtoPreflopRepository.SUPPORTED_STACKS) {
            for (pos in Position.entries) {
                for (sc in PreflopScenario.entries) {
                    val matrix = GtoPreflopRepository.getMatrix(sc, pos, stackBb = stack)
                    assertEquals(169, matrix.size)
                    assertEquals(1326, matrix.sumOf { it.combos })
                    totalSpots += matrix.size
                }
            }
        }
        assertEquals(9126, totalSpots) // 3 stacks x 6 positions x 3 scenarios x 169 hands
    }

    @Test
    fun rangeParserParsesPairsPlusDashAndExactCards() {
        val parsed = RangeParser.parse("AA, QQ+, AKs, AsKd")
        // QQ+ = QQ(6) + KK(6) + AA(6) = 18; AKs = 4; AsKd = 1 (already not in AKs) => 23 combos
        assertEquals(23, parsed.combos.size)
        assertTrue(parsed.unrecognizedTokens.isEmpty())

        val dash = RangeParser.parse("99-77")
        assertEquals(18, dash.combos.size)
    }

    @Test
    fun equityAndRiverCfrFallbackProduceValidResults() {
        val hero = RangeParser.parse("AsAh").combos
        val vil = RangeParser.parse("KsKh").combos
        val eq = HoldemNativeBridge.simulateEquity(hero, vil, emptyList(), trials = 5000, seed = 42L)
        assertTrue("AA vs KK equity expected ~82%, got ${eq.heroEquityPct}", eq.heroEquityPct in 77.0..87.0)

        val board = listOf("Ks", "Qd", "7c", "4h", "2s").map(Card::parse)
        val boardIds = board.map { it.id }.toSet()
        val oop = RangeParser.parse("KK, AK, A5s", boardIds).combos
        val ip = RangeParser.parse("AA, KQ, 98s", boardIds).combos
        val cfr = HoldemNativeBridge.solveRiverCfr(board, oop, ip, potSize = 18.0, effectiveStack = 50.0, betFraction = 0.75, iterations = 150)
        assertEquals(oop.size, cfr.oopStrategies.size)
        assertEquals(ip.size, cfr.ipStrategies.size)
        // Constant-sum game check: oopRangeEv + ipRangeEv == potSize (18.0)
        assertTrue("EV sum mismatch: ${cfr.oopRangeEv + cfr.ipRangeEv}", abs((cfr.oopRangeEv + cfr.ipRangeEv) - 18.0) < 0.05)

        val advice = PostflopGtoAdvisor.advise(Card.parse("As") to Card.parse("Ks"), board.take(3), PostflopSpot.FACING_BET_50, 52.0)
        assertEquals(67, advice.mdfPct)
        assertEquals(25, advice.potOddsPct)
    }
}
