package com.holdemgto.app

import com.holdemgto.app.data.SavedRiverSolver
import com.holdemgto.app.data.SavedRiverSolvers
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
        elapsedMs = 42.5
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
}
