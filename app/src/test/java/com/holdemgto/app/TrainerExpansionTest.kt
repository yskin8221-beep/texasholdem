package com.holdemgto.app

import com.holdemgto.app.data.AppLanguage
import com.holdemgto.app.engine.GtoTrainerEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class TrainerExpansionTest {

    @Test
    fun riverSpotsGenerateWithValidBoardsAcrossSeeds() {
        val boards = mutableSetOf<String>()
        for (seed in 1..4) {
            val spot = GtoTrainerEngine.generateRiverCfrSpot(Random(seed))
            assertEquals("seed=$seed board size", 5, spot.boardCards.size)
            assertTrue("seed=$seed prompt blank", spot.promptText.isNotBlank())
            assertTrue("seed=$seed explanation blank", spot.explanation.isNotBlank())
            val freqSum = spot.gtoFreq.raise + spot.gtoFreq.call + spot.gtoFreq.fold
            assertTrue("seed=$seed freq sum=$freqSum", freqSum in 0.98f..1.02f)
            val boardIds = spot.boardCards.map { it.id }.toSet()
            assertTrue(
                "seed=$seed hero card on board",
                spot.heroCards.first.id !in boardIds && spot.heroCards.second.id !in boardIds
            )
            boards.add(spot.boardCards.joinToString(",") { it.id.toString() })
        }
        assertTrue("river boards did not vary: $boards", boards.size >= 2)
    }

    @Test
    fun generatedPreflopSpotPromptIsLocalized() {
        val spot = GtoTrainerEngine.generatePreflopSpot(100, Random(42), AppLanguage.FR)
        assertTrue("prompt blank", spot.promptText.isNotBlank())
        assertTrue(
            "FR prompt still Korean: ${spot.promptText}",
            spot.promptText.none { it in '\uAC00'..'\uD7A3' }
        )
        assertTrue(
            "explanation still Korean: ${spot.explanation}",
            spot.explanation.none { it in '\uAC00'..'\uD7A3' }
        )
    }
}
