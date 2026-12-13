package com.holdemgto.app.engine

import com.holdemgto.app.model.Card

enum class HandCategory(val rankValue: Int, val korName: String, val engName: String) {
    HIGH_CARD(0, "하이 카드", "High Card"),
    ONE_PAIR(1, "원 페어", "One Pair"),
    TWO_PAIR(2, "투 페어", "Two Pair"),
    THREE_OF_A_KIND(3, "트리플 (셋)", "Three of a Kind"),
    STRAIGHT(4, "스트레이트", "Straight"),
    FLUSH(5, "플러시", "Flush"),
    FULL_HOUSE(6, "풀 하우스", "Full House"),
    FOUR_OF_A_KIND(7, "포 카드", "Four of a Kind"),
    STRAIGHT_FLUSH(8, "스트레이트 플러시", "Straight Flush");

    companion object {
        fun fromScore(score: Int): HandCategory {
            val cat = score ushr 20
            return entries[cat.coerceIn(0, entries.lastIndex)]
        }
    }
}

/**
 * 트레이너 채점 등급. 제목 문구는 언어별로 AppStrings.gradeLabel()에서 제공한다.
 * (Desktop 공유 소스에도 포함되도록 이 파일에 둔다.)
 */
enum class GradeResult(val title: String) {
    OPTIMAL("GTO Best!"),
    MIXED("Mixed Strategy (허용)"),
    INACCURATE("Blunder (EV 손실)")
}

object PokerEvaluator {

    fun evaluateCards(cards: List<Card>): Int {
        val ids = IntArray(cards.size) { cards[it].id }
        return evaluateN(ids, ids.size)
    }

    fun evaluate7(cards: IntArray): Int = evaluateN(cards, 7)

    fun evaluateN(cards: IntArray, count: Int): Int {
        require(count in 5..7) { "Need 5 to 7 cards, got $count" }

        val rankCounts = IntArray(13)
        val suitCounts = IntArray(4)
        val suitMasks = IntArray(4)
        var allRankMask = 0

        for (i in 0 until count) {
            val c = cards[i]
            val r = c ushr 2
            val s = c and 3
            rankCounts[r]++
            suitCounts[s]++
            suitMasks[s] = suitMasks[s] or (1 shl r)
            allRankMask = allRankMask or (1 shl r)
        }

        // Check Flush / Straight Flush
        var flushSuit = -1
        for (s in 0..3) {
            if (suitCounts[s] >= 5) {
                flushSuit = s
                break
            }
        }
        if (flushSuit != -1) {
            val fMask = suitMasks[flushSuit]
            val sfHigh = findStraightHigh(fMask)
            if (sfHigh != -1) {
                return (8 shl 20) or sfHigh
            }
        }

        // Collect quads, trips, pairs, singles
        var quadRank = -1
        var trips1 = -1
        var trips2 = -1
        var pair1 = -1
        var pair2 = -1

        for (r in 12 downTo 0) {
            when (rankCounts[r]) {
                4 -> if (quadRank == -1) quadRank = r
                3 -> {
                    if (trips1 == -1) trips1 = r
                    else if (trips2 == -1) trips2 = r
                }
                2 -> {
                    if (pair1 == -1) pair1 = r
                    else if (pair2 == -1) pair2 = r
                }
            }
        }

        // 7: Four of a Kind
        if (quadRank != -1) {
            var kicker = 0
            for (r in 12 downTo 0) {
                if (r != quadRank && rankCounts[r] >= 1) {
                    kicker = r
                    break
                }
            }
            return (7 shl 20) or (quadRank shl 4) or kicker
        }

        // 6: Full House (trips1 + best of trips2 or pair1)
        if (trips1 != -1 && (trips2 != -1 || pair1 != -1)) {
            val fhPair = maxOf(trips2, pair1)
            return (6 shl 20) or (trips1 shl 4) or fhPair
        }

        // 5: Flush
        if (flushSuit != -1) {
            return (5 shl 20) or topNMaskScore(suitMasks[flushSuit], 5)
        }

        // 4: Straight
        val straightHigh = findStraightHigh(allRankMask)
        if (straightHigh != -1) {
            return (4 shl 20) or straightHigh
        }

        // 3: Three of a Kind
        if (trips1 != -1) {
            var k1 = -1
            var k2 = -1
            for (r in 12 downTo 0) {
                if (r != trips1 && rankCounts[r] >= 1) {
                    if (k1 == -1) k1 = r else {
                        k2 = r
                        break
                    }
                }
            }
            return (3 shl 20) or (trips1 shl 8) or (k1 shl 4) or k2
        }

        // 2: Two Pair
        if (pair1 != -1 && pair2 != -1) {
            var kicker = 0
            for (r in 12 downTo 0) {
                if (r != pair1 && r != pair2 && rankCounts[r] >= 1) {
                    kicker = r
                    break
                }
            }
            return (2 shl 20) or (pair1 shl 8) or (pair2 shl 4) or kicker
        }

        // 1: One Pair
        if (pair1 != -1) {
            var k1 = -1
            var k2 = -1
            var k3 = -1
            for (r in 12 downTo 0) {
                if (r != pair1 && rankCounts[r] >= 1) {
                    when {
                        k1 == -1 -> k1 = r
                        k2 == -1 -> k2 = r
                        else -> {
                            k3 = r
                            break
                        }
                    }
                }
            }
            return (1 shl 20) or (pair1 shl 12) or (k1 shl 8) or (k2 shl 4) or k3
        }

        // 0: High Card
        return topNMaskScore(allRankMask, 5)
    }

    private fun findStraightHigh(mask: Int): Int {
        for (r in 12 downTo 4) {
            val window = 0x1F shl (r - 4)
            if ((mask and window) == window) return r
        }
        if ((mask and 0x100F) == 0x100F) return 3 // Wheel A-2-3-4-5
        return -1
    }

    private fun topNMaskScore(mask: Int, n: Int): Int {
        var score = 0
        var picked = 0
        for (r in 12 downTo 0) {
            if ((mask and (1 shl r)) != 0) {
                score = (score shl 4) or r
                picked++
                if (picked == n) break
            }
        }
        return score
    }
}
