package com.holdemgto.app.engine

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

    fun analyzeBoard(board: List<Card>): BoardTexture {
        require(board.size >= 3) { "보드는 최소 3장(플랍)이어야 합니다." }
        val suitCounts = board.groupingBy { it.suit }.eachCount()
        val maxSuit = suitCounts.values.maxOrNull() ?: 1
        val isMonotone = maxSuit >= 3 && board.size == 3 || maxSuit >= 4
        val isTwoTone = !isMonotone && maxSuit >= 2

        val suitLabel = when {
            isMonotone -> "모노톤 (플러시 보드)"
            isTwoTone -> "투톤 (플러시 드로우 가능)"
            else -> "레인보우"
        }

        val rankCounts = board.groupingBy { it.rank }.eachCount()
        val isPaired = rankCounts.values.any { it >= 2 }
        val pairedLabel = if (isPaired) "페어드 보드" else "언페어드"

        val sortedRanks = board.map { it.rank.value }.distinct().sorted()
        var closeGaps = 0
        for (i in 0 until sortedRanks.lastIndex) {
            if (sortedRanks[i + 1] - sortedRanks[i] <= 2) closeGaps++
        }
        val isConnected = closeGaps >= 2

        val wetnessLabel = when {
            isMonotone || (isTwoTone && isConnected) -> "웨트 (Wet / 다이내믹)"
            isConnected || isTwoTone -> "세미 웨트 (Medium)"
            else -> "드라이 (Dry / 스태틱)"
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

    fun advise(
        hero: Pair<Card, Card>,
        board: List<Card>,
        spot: PostflopSpot,
        equityPct: Double
    ): PostflopAdvice {
        val texture = analyzeBoard(board)
        val combined = listOf(hero.first, hero.second) + board
        val score = PokerEvaluator.evaluateCards(combined)
        val cat = HandCategory.fromScore(score)
        val boardHigh = texture.highCardRank.value

        val madeLabel = when (cat) {
            HandCategory.STRAIGHT_FLUSH, HandCategory.FOUR_OF_A_KIND, HandCategory.FULL_HOUSE,
            HandCategory.FLUSH, HandCategory.STRAIGHT -> cat.korName
            HandCategory.THREE_OF_A_KIND -> "셋 / 트립스"
            HandCategory.TWO_PAIR -> "투 페어"
            HandCategory.ONE_PAIR -> {
                val h1 = hero.first.rank.value
                val h2 = hero.second.rank.value
                when {
                    h1 == h2 && h1 > boardHigh -> "오버페어 (${hero.first.rank.symbol}${hero.second.rank.symbol})"
                    h1 == boardHigh || h2 == boardHigh -> {
                        val kicker = if (h1 == boardHigh) h2 else h1
                        if (kicker >= 11) "탑 페어 (강한 키커)" else "탑 페어 (약한 키커)"
                    }
                    else -> "미들/언더 페어"
                }
            }
            HandCategory.HIGH_CARD -> if (hero.first.rank == Rank.ACE || hero.second.rank == Rank.ACE) "A-하이" else "하이 카드 (에어)"
        }

        val drawLabel = detectDraw(hero, board, cat)

        return when (spot) {
            PostflopSpot.IP_CBET, PostflopSpot.OOP_CBET -> {
                val isIp = spot == PostflopSpot.IP_CBET
                var bet33 = 0
                var bet75 = 0
                var check = 0

                val strongMade = cat.rankValue >= HandCategory.TWO_PAIR.rankValue || madeLabel.startsWith("오버페어")
                val topPairGood = madeLabel.contains("탑 페어 (강한")
                val hasStrongDraw = drawLabel?.contains("플러시") == true || drawLabel?.contains("양차") == true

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

                val rationale = buildString {
                    append(if (isIp) "IP 포지션에서 " else "OOP 포지션으로 보수적으로 ")
                    append("${texture.wetnessLabel} / ${texture.suitLabel} 보드에 진입했습니다. ")
                    append("현재 핸드($madeLabel${drawLabel?.let { " + $it" } ?: ""}) 기준 추정 에퀴티는 ${String.format("%.1f", equityPct)}%이며, ")
                    if (bet33 >= bet75 && bet33 >= check) {
                        append("레인지 어드밴티지를 살려 소액 33% C-Bet 빈도를 높게 가져가는 것이 GTO에 부합합니다.")
                    } else if (bet75 > bet33 && bet75 >= check) {
                        append("드로우 프로텍션 및 폴라라이즈드 밸류 추출을 위해 75% 빅 사이징 벳을 권장합니다.")
                    } else {
                        append("쇼다운 밸류 보존 또는 낮은 에퀴티 실현율로 인해 체크 빈도를 높여 팟을 컨트롤합니다.")
                    }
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

                val strongMade = cat.rankValue >= HandCategory.TWO_PAIR.rankValue || madeLabel.startsWith("오버페어")
                val hasDraw = drawLabel != null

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
                        raise = if (hasDraw && drawLabel!!.contains("플러시")) 15 else 0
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

                val rationale = "상대의 ${(betFrac * 100).toInt()}% 벳에 대한 MDF(최소 방어 빈도)는 $mdf%, 필요 팟 오즈는 $potOdds%입니다. " +
                    "현재 에퀴티 ${String.format("%.1f", equityPct)}%와 핸드($madeLabel${drawLabel?.let { " + $it" } ?: ""}) 기준으로 " +
                    if (fold >= 50) "팟 오즈 대비 에퀴티가 부족하여 폴드 위주 방어가 권장됩니다."
                    else if (raise >= 30) "밸류 또는 세미블러프 레이즈 믹스를 적극 활용하세요."
                    else "충분한 에퀴티 및 임플라이드 오즈로 콜 방어가 정석입니다."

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

    private fun detectDraw(hero: Pair<Card, Card>, board: List<Card>, cat: HandCategory): String? {
        if (cat.rankValue >= HandCategory.FLUSH.rankValue) return null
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

        val straightDraw = when {
            cat.rankValue >= HandCategory.STRAIGHT.rankValue -> null
            consecutive4 -> "양차 스트레이트 드로우 (OESD)"
            maxWindowCount == 4 -> "것샷 스트레이트 드로우"
            else -> null
        }

        return when {
            flushDraw && straightDraw != null -> "콤보 드로우 (플러시 + $straightDraw)"
            flushDraw -> "플러시 드로우 (9 아우츠)"
            else -> straightDraw
        }
    }
}
