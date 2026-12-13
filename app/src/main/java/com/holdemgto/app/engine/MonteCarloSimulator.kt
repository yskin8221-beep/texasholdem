package com.holdemgto.app.engine

import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.HandType
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import kotlin.random.Random

sealed class VillainTarget(val displayName: String) {
    data class ExactHand(val cards: Pair<Card, Card>) :
        VillainTarget("${cards.first.display}${cards.second.display}")

    data class RangePreset(
        val label: String,
        val scenario: PreflopScenario,
        val position: Position,
        val vsPosition: Position? = null
    ) : VillainTarget(label)
}

data class EquityResult(
    val heroWinPct: Double,
    val tiePct: Double,
    val villainWinPct: Double,
    val heroEquityPct: Double,
    val trials: Int,
    val elapsedMs: Long,
    val heroCategoryTop: List<Pair<HandCategory, Double>>
)

object MonteCarloSimulator {

    fun expandRangeCombos(
        preset: VillainTarget.RangePreset,
        excludedIds: Set<Int>
    ): List<Pair<Int, Int>> {
        val cells = GtoPreflopRepository.getMatrix(preset.scenario, preset.position, preset.vsPosition)
        val combos = ArrayList<Pair<Int, Int>>(400)
        for (cell in cells) {
            if (cell.freq.vpip < 0.20f) continue
            val r1 = cell.highRank.idx
            val r2 = cell.lowRank.idx
            when (cell.handType) {
                HandType.PAIR -> {
                    for (s1 in 0..3) {
                        for (s2 in (s1 + 1)..3) {
                            val c1 = r1 * 4 + s1
                            val c2 = r2 * 4 + s2
                            if (c1 !in excludedIds && c2 !in excludedIds) {
                                combos.add(c1 to c2)
                            }
                        }
                    }
                }
                HandType.SUITED -> {
                    for (s in 0..3) {
                        val c1 = r1 * 4 + s
                        val c2 = r2 * 4 + s
                        if (c1 !in excludedIds && c2 !in excludedIds) {
                            combos.add(c1 to c2)
                        }
                    }
                }
                HandType.OFFSUIT -> {
                    for (s1 in 0..3) {
                        for (s2 in 0..3) {
                            if (s1 == s2) continue
                            val c1 = r1 * 4 + s1
                            val c2 = r2 * 4 + s2
                            if (c1 !in excludedIds && c2 !in excludedIds) {
                                combos.add(c1 to c2)
                            }
                        }
                    }
                }
            }
        }
        return combos
    }

    fun simulate(
        heroCards: Pair<Card, Card>,
        villain: VillainTarget,
        board: List<Card>,
        trials: Int = 5000,
        seed: Long? = null
    ): EquityResult {
        val startMs = System.currentTimeMillis()
        val rng = if (seed != null) Random(seed) else Random.Default

        val h1 = heroCards.first.id
        val h2 = heroCards.second.id
        val boardIds = board.map { it.id }

        val baseExcluded = HashSet<Int>(10)
        baseExcluded.add(h1)
        baseExcluded.add(h2)
        baseExcluded.addAll(boardIds)

        val villainPool: List<Pair<Int, Int>> = when (villain) {
            is VillainTarget.ExactHand -> {
                val v1 = villain.cards.first.id
                val v2 = villain.cards.second.id
                require(v1 !in baseExcluded && v2 !in baseExcluded && v1 != v2) {
                    "빌런 핸드가 히어로 또는 보드 카드와 중복됩니다."
                }
                listOf(v1 to v2)
            }
            is VillainTarget.RangePreset -> {
                expandRangeCombos(villain, baseExcluded).ifEmpty {
                    // Fallback to any non-colliding random pair
                    emptyList()
                }
            }
        }

        val effectiveTrials = if (board.size == 5 && villain is VillainTarget.ExactHand) 1 else trials

        var wins = 0
        var ties = 0
        var losses = 0
        val catCounts = IntArray(HandCategory.entries.size)

        val heroSeven = IntArray(7)
        val villainSeven = IntArray(7)
        heroSeven[0] = h1
        heroSeven[1] = h2
        for (i in boardIds.indices) {
            heroSeven[2 + i] = boardIds[i]
            villainSeven[2 + i] = boardIds[i]
        }

        val deckArr = IntArray(52) { it }
        val neededBoard = 5 - boardIds.size

        for (t in 0 until effectiveTrials) {
            val (v1, v2) = if (villainPool.isNotEmpty()) {
                villainPool[rng.nextInt(villainPool.size)]
            } else {
                // Random 2 cards not in baseExcluded
                var a: Int
                var b: Int
                do { a = rng.nextInt(52) } while (a in baseExcluded)
                do { b = rng.nextInt(52) } while (b in baseExcluded || b == a)
                a to b
            }
            villainSeven[0] = v1
            villainSeven[1] = v2

            // Draw remaining board cards via partial Fisher-Yates on valid deck indices
            if (neededBoard > 0) {
                var drawn = 0
                var cursor = 51
                while (drawn < neededBoard) {
                    val idx = rng.nextInt(cursor + 1)
                    val picked = deckArr[idx]
                    // swap to end
                    deckArr[idx] = deckArr[cursor]
                    deckArr[cursor] = picked
                    cursor--

                    if (picked != h1 && picked != h2 && picked != v1 && picked != v2 && !boardIds.contains(picked)) {
                        val slot = 2 + boardIds.size + drawn
                        heroSeven[slot] = picked
                        villainSeven[slot] = picked
                        drawn++
                    }
                }
            }

            val hScore = PokerEvaluator.evaluate7(heroSeven)
            val vScore = PokerEvaluator.evaluate7(villainSeven)
            catCounts[HandCategory.fromScore(hScore).ordinal]++

            when {
                hScore > vScore -> wins++
                hScore == vScore -> ties++
                else -> losses++
            }
        }

        val total = effectiveTrials.toDouble()
        val winPct = (wins / total) * 100.0
        val tiePct = (ties / total) * 100.0
        val lossPct = (losses / total) * 100.0
        val equityPct = ((wins + ties * 0.5) / total) * 100.0

        val topCats = HandCategory.entries
            .map { it to (catCounts[it.ordinal] / total) * 100.0 }
            .filter { it.second >= 0.5 }
            .sortedByDescending { it.second }
            .take(5)

        return EquityResult(
            heroWinPct = winPct,
            tiePct = tiePct,
            villainWinPct = lossPct,
            heroEquityPct = equityPct,
            trials = effectiveTrials,
            elapsedMs = System.currentTimeMillis() - startMs,
            heroCategoryTop = topCats
        )
    }
}
