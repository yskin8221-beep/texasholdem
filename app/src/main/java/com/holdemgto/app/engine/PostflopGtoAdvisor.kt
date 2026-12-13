package com.holdemgto.app.engine

import com.holdemgto.app.data.AppStrings
import com.holdemgto.app.model.Card
import com.holdemgto.app.model.Rank
import kotlin.math.roundToInt

enum class PostflopSpot(val label: String) {
    IP_CBET("IP 어그레서 (C-Bet)"),
    OOP_CBET("OOP 어그레서 (C-Bet)"),
    FACING_BET_50("상대 50% 벳 직면"),
    FACING_BET_75("상대 75% 벳 직면")
}

data class BoardTexture(
    val wetnessLabel: String,
    val suitLabel: String,
    val pairedLabel: String,
    val highCardRank: Rank,
    val isMonotone: Boolean,
    val isTwoTone: Boolean,
    val isPaired: Boolean,
    val isConnected: Boolean
)

data class PostflopAdvice(
    val texture: BoardTexture,
    val madeHandLabel: String,
    val drawLabel: String?,
    val actions: List<Pair<String, Int>>, // e.g. "Bet 33%" to 55, "Bet 75%" to 20, "Check" to 25
    val mdfPct: Int?,
    val potOddsPct: Int?,
    val rationale: String
)

object PostflopGtoAdvisor {

    fun analyzeBoard(board: List<Card>, strings: AppStrings = AppStrings.KOREAN): BoardTexture {
        require(board.size >= 3) { "보드는 최소 3장(플랍)이어야 합니다." }
        val suitCounts = board.groupingBy { it.suit }.eachCount()
        val maxSuit = suitCounts.values.maxOrNull() ?: 1
        val isMonotone = maxSuit >= 3 && board.size == 3 || maxSuit >= 4
        val isTwoTone = !isMonotone && maxSuit >= 2

        val suitLabel = when {
            isMonotone -> strings.suitMonotone
            isTwoTone -> strings.suitTwoTone
            else -> strings.suitRainbow
        }

        val rankCounts = board.groupingBy { it.rank }.eachCount()
        val isPaired = rankCounts.values.any { it >= 2 }
        val pairedLabel = if (isPaired) strings.pairedBoard else strings.unpairedBoard

        val sortedRanks = board.map { it.rank.value }.distinct().sorted()
        var closeGaps = 0
        for (i in 0 until sortedRanks.lastIndex) {
            if (sortedRanks[i + 1] - sortedRanks[i] <= 2) closeGaps++
        }
        val isConnected = closeGaps >= 2

        val wetnessLabel = when {
            isMonotone || (isTwoTone && isConnected) -> strings.textureWet
            isConnected || isTwoTone -> strings.textureSemiWet
            else -> strings.textureDry
        }

        return BoardTexture(
            wetnessLabel = wetnessLabel,
            suitLabel = suitLabel,
            pairedLabel = pairedLabel,
            highCardRank = board.maxBy { it.rank.value }.rank,
            isMonotone = isMonotone,
            isTwoTone = isTwoTone,
            isPaired = isPaired,
            isConnected = isConnected
        )
    }

    /** 메이드 핸드 분류. 표시 문구가 아닌 구조화된 종류로 분기해 언어와 무관하게 판정이 유지된다. */
    private enum class MadeKind {
        STRONG_CATEGORY, SET_TRIPS, TWO_PAIR_MADE, OVERPAIR,
        TOP_PAIR_STRONG, TOP_PAIR_WEAK, MIDDLE_UNDER, ACE_HIGH, HIGH_CARD
    }

    private enum class DrawKind { NONE, FLUSH, COMBO, OESD, GUTSHOT }

    private data class DrawDetection(val kind: DrawKind, val label: String?)

    fun advise(
        hero: Pair<Card, Card>,
        board: List<Card>,
        spot: PostflopSpot,
        equityPct: Double,
        strings: AppStrings = AppStrings.KOREAN
    ): PostflopAdvice {
        val texture = analyzeBoard(board, strings)
        val combined = listOf(hero.first, hero.second) + board
        val score = PokerEvaluator.evaluateCards(combined)
        val cat = HandCategory.fromScore(score)
        val boardHigh = texture.highCardRank.value

        val madeKind = when (cat) {
            HandCategory.STRAIGHT_FLUSH, HandCategory.FOUR_OF_A_KIND, HandCategory.FULL_HOUSE,
            HandCategory.FLUSH, HandCategory.STRAIGHT -> MadeKind.STRONG_CATEGORY
            HandCategory.THREE_OF_A_KIND -> MadeKind.SET_TRIPS
            HandCategory.TWO_PAIR -> MadeKind.TWO_PAIR_MADE
            HandCategory.ONE_PAIR -> {
                val h1 = hero.first.rank.value
                val h2 = hero.second.rank.value
                when {
                    h1 == h2 && h1 > boardHigh -> MadeKind.OVERPAIR
                    h1 == boardHigh || h2 == boardHigh -> {
                        val kicker = if (h1 == boardHigh) h2 else h1
                        if (kicker >= 11) MadeKind.TOP_PAIR_STRONG else MadeKind.TOP_PAIR_WEAK
                    }
                    else -> MadeKind.MIDDLE_UNDER
                }
            }
            HandCategory.HIGH_CARD ->
                if (hero.first.rank == Rank.ACE || hero.second.rank == Rank.ACE) MadeKind.ACE_HIGH else MadeKind.HIGH_CARD
        }

        val madeLabel = when (madeKind) {
            MadeKind.STRONG_CATEGORY -> strings.handCategoryLabel(cat)
            MadeKind.SET_TRIPS -> strings.madeSetTrips
            MadeKind.TWO_PAIR_MADE -> strings.madeTwoPair
            MadeKind.OVERPAIR -> String.format(
                strings.madeOverpairTemplate,
                "${hero.first.rank.symbol}${hero.second.rank.symbol}"
            )
            MadeKind.TOP_PAIR_STRONG -> strings.madeTopPairStrong
            MadeKind.TOP_PAIR_WEAK -> strings.madeTopPairWeak
            MadeKind.MIDDLE_UNDER -> strings.madeMiddleUnderPair
            MadeKind.ACE_HIGH -> strings.madeAceHigh
            MadeKind.HIGH_CARD -> strings.madeHighCardAir
        }

        val draw = detectDraw(hero, board, cat, strings)
        val drawLabel = draw.label
        val drawSuffix = drawLabel?.let { " + $it" } ?: ""

        return when (spot) {
            PostflopSpot.IP_CBET, PostflopSpot.OOP_CBET -> {
                val isIp = spot == PostflopSpot.IP_CBET
                var bet33 = 0
                var bet75 = 0
                var check = 0

                val strongMade = cat.rankValue >= HandCategory.TWO_PAIR.rankValue || madeKind == MadeKind.OVERPAIR
                val topPairGood = madeKind == MadeKind.TOP_PAIR_STRONG
                val hasStrongDraw = draw.kind == DrawKind.FLUSH || draw.kind == DrawKind.COMBO || draw.kind == DrawKind.OESD

                when {
                    strongMade -> {
                        if (texture.isMonotone || texture.isConnected) {
                            bet75 = if (isIp) 65 else 50
                            bet33 = 20
                        } else {
                            bet33 = if (isIp) 55 else 40
                            bet75 = if (isIp) 30 else 25
                        }
                        check = 100 - bet33 - bet75
                    }
                    topPairGood -> {
                        if (!texture.isConnected && !texture.isMonotone) {
                            bet33 = if (isIp) 65 else 45
                            bet75 = 15
                        } else {
                            bet33 = 30
                            bet75 = 25
                        }
                        check = 100 - bet33 - bet75
                    }
                    hasStrongDraw -> {
                        bet75 = if (isIp) 55 else 40
                        bet33 = 20
                        check = 100 - bet75 - bet33
                    }
                    equityPct >= 45.0 -> {
                        bet33 = if (isIp) 45 else 25
                        bet75 = 10
                        check = 100 - bet33 - bet75
                    }
                    else -> {
                        // Air / weak showdown value
                        val dryHigh = !texture.isConnected && !texture.isMonotone && texture.highCardRank.value >= 12
                        if (isIp && dryHigh) {
                            bet33 = 40
                            bet75 = 5
                            check = 55
                        } else {
                            bet33 = 10
                            bet75 = 10
                            check = 80
                        }
                    }
                }

                val rationale = String.format(
                    if (isIp) strings.advisorCbetIpTemplate else strings.advisorCbetOopTemplate,
                    texture.wetnessLabel, texture.suitLabel, madeLabel, drawSuffix, equityPct
                ) + when {
                    bet33 >= bet75 && bet33 >= check -> strings.advisorCbetRecSmall
                    bet75 > bet33 && bet75 >= check -> strings.advisorCbetRecBig
                    else -> strings.advisorCbetRecCheck
                }

                PostflopAdvice(
                    texture = texture,
                    madeHandLabel = madeLabel,
                    drawLabel = drawLabel,
                    actions = listOf("Bet 33%" to bet33, "Bet 75%" to bet75, "Check" to check),
                    mdfPct = null,
                    potOddsPct = null,
                    rationale = rationale
                )
            }

            PostflopSpot.FACING_BET_50, PostflopSpot.FACING_BET_75 -> {
                val betFrac = if (spot == PostflopSpot.FACING_BET_50) 0.50 else 0.75
                val mdf = ((1.0 / (1.0 + betFrac)) * 100.0).roundToInt()
                val potOdds = ((betFrac / (1.0 + 2.0 * betFrac)) * 100.0).roundToInt()

                val strongMade = cat.rankValue >= HandCategory.TWO_PAIR.rankValue || madeKind == MadeKind.OVERPAIR
                val hasDraw = draw.kind != DrawKind.NONE

                var raise = 0
                var call = 0
                when {
                    strongMade -> {
                        raise = if (texture.isConnected || texture.isTwoTone) 55 else 35
                        call = 100 - raise
                    }
                    equityPct >= potOdds + 15.0 -> {
                        raise = if (hasDraw) 25 else 10
                        call = 90 - raise
                    }
                    equityPct >= potOdds -> {
                        raise = if (draw.kind == DrawKind.FLUSH || draw.kind == DrawKind.COMBO) 15 else 0
                        call = (75 - raise).coerceAtLeast(0)
                    }
                    hasDraw -> {
                        raise = 10
                        call = 30
                    }
                    else -> {
                        raise = 0
                        call = 10
                    }
                }
                val fold = (100 - raise - call).coerceAtLeast(0)

                val rationale = String.format(
                    strings.advisorFacingTemplate,
                    (betFrac * 100).toInt(), mdf, potOdds, equityPct, madeLabel, drawSuffix
                ) + when {
                    fold >= 50 -> strings.advisorFacingRecFold
                    raise >= 30 -> strings.advisorFacingRecRaise
                    else -> strings.advisorFacingRecCall
                }

                PostflopAdvice(
                    texture = texture,
                    madeHandLabel = madeLabel,
                    drawLabel = drawLabel,
                    actions = listOf("Raise" to raise, "Call" to call, "Fold" to fold),
                    mdfPct = mdf,
                    potOddsPct = potOdds,
                    rationale = rationale
                )
            }
        }
    }

    private fun detectDraw(
        hero: Pair<Card, Card>,
        board: List<Card>,
        cat: HandCategory,
        strings: AppStrings
    ): DrawDetection {
        if (cat.rankValue >= HandCategory.FLUSH.rankValue) return DrawDetection(DrawKind.NONE, null)
        val all = listOf(hero.first, hero.second) + board
        val flushDraw = cat.rankValue < HandCategory.FLUSH.rankValue &&
            all.groupingBy { it.suit }.eachCount().values.any { it == 4 }

        val rankSet = all.map { it.rank.value }.toMutableSet()
        if (14 in rankSet) rankSet.add(1) // Wheel Ace
        var maxWindowCount = 0
        for (start in 1..10) {
            var count = 0
            for (v in start..(start + 4)) {
                if (v in rankSet) count++
            }
            if (count > maxWindowCount) maxWindowCount = count
        }

        // Check OESD vs Gutshot roughly via consecutive 4 cards
        var consecutive4 = false
        for (start in 2..11) {
            if ((start..(start + 3)).all { it in rankSet }) {
                consecutive4 = true
                break
            }
        }

        val straightDraw: DrawDetection? = when {
            cat.rankValue >= HandCategory.STRAIGHT.rankValue -> null
            consecutive4 -> DrawDetection(DrawKind.OESD, strings.drawOesd)
            maxWindowCount == 4 -> DrawDetection(DrawKind.GUTSHOT, strings.drawGutshot)
            else -> null
        }

        return when {
            flushDraw && straightDraw != null ->
                DrawDetection(DrawKind.COMBO, String.format(strings.drawComboTemplate, straightDraw.label))
            flushDraw -> DrawDetection(DrawKind.FLUSH, strings.drawFlush)
            straightDraw != null -> straightDraw
            else -> DrawDetection(DrawKind.NONE, null)
        }
    }
}
