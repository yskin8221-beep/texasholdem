package com.holdemgto.app

import com.holdemgto.app.data.SavedRiverSolver
import com.holdemgto.app.data.SavedRiverSolvers
import com.holdemgto.app.data.SolverCombos
import com.holdemgto.app.data.SolverStartStreet
import com.holdemgto.app.data.TournamentPhase
import com.holdemgto.app.model.Card
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SavedRiverSolverTest {

    private fun sample(id: String, name: String) = SavedRiverSolver(
        id = id,
        name = name,
        createdAtMillis = 1730000000000L,
        boardCodes = listOf("Ks", "Qd", "7c", "4h", "2s"),
        oopRange = "KK, QQ, AK, KQ, A5s",
        ipRange = "AA, AKs, QJs",
        potText = "18",
        stackText = "50",
        betFrac = 0.75,
        betSize = 13.5,
        oopRangeEv = 8.25,
        ipRangeEv = 9.75,
        elapsedMs = 42.5,
        startStreet = SolverStartStreet.FLOP,
        phase = TournamentPhase.HARD_BUBBLE,
        usePreflopRanges = true,
        oopPositionName = "BB",
        ipPositionName = "BTN",
        oopStackText = "80",
        ipStackText = "120",
        betFracText = "125"
    )

    @Test
    fun roundTripPreservesEntries() {
        val list = listOf(sample("1", "기본 솔버"), sample("2", "두 번째; 파이프|포함\\이름"))
        val decoded = SavedRiverSolvers.decode(SavedRiverSolvers.encode(list))
        assertEquals(list, decoded)
    }

    @Test
    fun emptyAndMalformedDecodeToEmpty() {
        assertTrue(SavedRiverSolvers.decode(null).isEmpty())
        assertTrue(SavedRiverSolvers.decode("").isEmpty())
        assertTrue(SavedRiverSolvers.decode("not|enough").isEmpty())
        assertEquals("", SavedRiverSolvers.encode(emptyList()))
    }

    @Test
    fun boardLabelJoinsCodes() {
        assertEquals("Ks Qd 7c 4h 2s", sample("1", "x").boardLabel)
    }

    @Test
    fun bubblePhaseFilterKeepsStrongestHands() {
        val board = listOf("Ks", "Qd", "7c", "4h", "2s").map(Card::parse)
        val combos = listOf(
            Card.parse("As") to Card.parse("Ah"),
            Card.parse("7d") to Card.parse("7s"),
            Card.parse("2d") to Card.parse("3c"),
            Card.parse("9d") to Card.parse("8c")
        )
        assertEquals(combos, SolverCombos.filterByPhase(combos, board, TournamentPhase.NORMAL))
        val filtered = SolverCombos.filterByPhase(combos, board, TournamentPhase.HARD_BUBBLE)
        assertEquals(2, filtered.size)
        // AA는 어떤 경우에도 유지된다.
        assertTrue(filtered.contains(combos[0]))
        val bubble = SolverCombos.filterByPhase(combos, board, TournamentPhase.BUBBLE)
        assertEquals(3, bubble.size)
        assertTrue(bubble.contains(combos[0]))
    }
}
