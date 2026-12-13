package com.holdemgto.app.model

enum class Suit(val code: String, val symbol: String, val idx: Int) {
    SPADE("s", "♠", 0),
    HEART("h", "♥", 1),
    DIAMOND("d", "♦", 2),
    CLUB("c", "♣", 3);

    companion object {
        fun fromIdx(idx: Int): Suit = entries[idx]
        fun fromCode(code: String): Suit = entries.first { it.code.equals(code, ignoreCase = true) }
    }
}

enum class Rank(val value: Int, val symbol: String, val idx: Int) {
    TWO(2, "2", 0),
    THREE(3, "3", 1),
    FOUR(4, "4", 2),
    FIVE(5, "5", 3),
    SIX(6, "6", 4),
    SEVEN(7, "7", 5),
    EIGHT(8, "8", 6),
    NINE(9, "9", 7),
    TEN(10, "T", 8),
    JACK(11, "J", 9),
    QUEEN(12, "Q", 10),
    KING(13, "K", 11),
    ACE(14, "A", 12);

    companion object {
        val DESCENDING = entries.reversed()
        fun fromIdx(idx: Int): Rank = entries[idx]
        fun fromSymbol(ch: Char): Rank = entries.first { it.symbol.equals(ch.toString(), ignoreCase = true) }
    }
}

data class Card(val rank: Rank, val suit: Suit) {
    val id: Int get() = rank.idx * 4 + suit.idx
    val shortCode: String get() = "${rank.symbol}${suit.code}"
    val display: String get() = "${rank.symbol}${suit.symbol}"

    companion object {
        val FULL_DECK: List<Card> = Rank.DESCENDING.flatMap { r ->
            Suit.entries.map { s -> Card(r, s) }
        }

        fun fromId(id: Int): Card = Card(Rank.fromIdx(id / 4), Suit.fromIdx(id % 4))

        fun parse(code: String): Card {
            require(code.length == 2) { "Invalid card code: $code" }
            return Card(Rank.fromSymbol(code[0]), Suit.fromCode(code[1].toString()))
        }
    }
}

enum class Position(val shortName: String, val korDesc: String, val order: Int) {
    UTG("UTG", "언더 더 건 (EP)", 0),
    HJ("HJ", "하이잭 (MP)", 1),
    CO("CO", "컷오프 (LP)", 2),
    BTN("BTN", "버튼 (Dealer)", 3),
    SB("SB", "스몰 블라인드", 4),
    BB("BB", "빅 블라인드", 5)
}

enum class PreflopScenario(val title: String, val subtitle: String) {
    RFI("RFI (오픈)", "선제 오픈 레이즈 레인지"),
    VS_RFI("vs RFI (방어)", "상대 오픈 대비 3-Bet / 콜 / 폴드"),
    VS_3BET("vs 3-Bet (대응)", "내 오픈 후 3-Bet 직면 시 4-Bet / 콜 / 폴드")
}

enum class HandType(val korLabel: String, val combos: Int) {
    PAIR("포켓 페어", 6),
    SUITED("수딧 (동일 무늬)", 4),
    OFFSUIT("오프수딧 (다른 무늬)", 12)
}

enum class DominantAction(val label: String) {
    RAISE("레이즈 / 벳"),
    CALL("콜"),
    FOLD("폴드"),
    MIXED("혼합 전략")
}

data class ActionFreq(
    val raise: Float,
    val call: Float,
    val fold: Float
) {
    init {
        val sum = raise + call + fold
        require(sum in 0.98f..1.02f) { "Frequencies must sum to 1.0, got $sum" }
    }

    val raisePct: Int get() = (raise * 100).toInt()
    val callPct: Int get() = (call * 100).toInt()
    val foldPct: Int get() = (100 - raisePct - callPct).coerceAtLeast(0)

    val vpip: Float get() = (raise + call).coerceIn(0f, 1f)
    val isMixed: Boolean get() = listOf(raise, call, fold).count { it >= 0.08f } >= 2

    val dominantAction: DominantAction
        get() = when {
            isMixed && maxOf(raise, call, fold) < 0.75f -> DominantAction.MIXED
            raise >= call && raise >= fold -> DominantAction.RAISE
            call >= raise && call >= fold -> DominantAction.CALL
            else -> DominantAction.FOLD
        }

    companion object {
        val FOLD = ActionFreq(0f, 0f, 1f)
        val PURE_RAISE = ActionFreq(1f, 0f, 0f)
        val PURE_CALL = ActionFreq(0f, 1f, 0f)

        fun normalized(raise: Float, call: Float): ActionFreq {
            val r = raise.coerceIn(0f, 1f)
            val c = call.coerceIn(0f, 1f - r)
            val f = (1f - r - c).coerceIn(0f, 1f)
            val total = r + c + f
            return ActionFreq(r / total, c / total, f / total)
        }
    }
}

data class HandCell(
    val row: Int,
    val col: Int,
    val label: String,
    val highRank: Rank,
    val lowRank: Rank,
    val handType: HandType,
    val freq: ActionFreq,
    val note: String
) {
    val combos: Int get() = handType.combos
}

data class RangeSummary(
    val vpipPct: Double,
    val raisePct: Double,
    val callPct: Double,
    val totalPlayableCombos: Double
)
