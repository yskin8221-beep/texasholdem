package com.holdemgto.app.engine

import com.holdemgto.app.model.Card
import com.holdemgto.app.model.Rank
import com.holdemgto.app.model.Suit

data class ParsedRange(
    val combos: List<Pair<Card, Card>>,
    val normalizedTokens: List<String>,
    val unrecognizedTokens: List<String>
)

object RangeParser {

    // 동일 레인지 문자열+보드 제외 집합의 파싱 결과를 재사용한다 (스팟 변경 시 재실행이 잦다).
    private const val MAX_CACHE_SIZE = 32
    private val cacheLock = Any()
    private val cache = LinkedHashMap<String, ParsedRange>(16, 0.75f, true)

    fun parse(input: String, excludedIds: Set<Int> = emptySet()): ParsedRange {
        val key = input + "|" + excludedIds.sorted().joinToString(",")
        synchronized(cacheLock) { cache[key]?.let { return it } }
        val result = parseUncached(input, excludedIds)
        synchronized(cacheLock) {
            if (cache.size >= MAX_CACHE_SIZE) {
                cache.remove(cache.entries.iterator().next().key)
            }
            cache[key] = result
        }
        return result
    }

    private fun parseUncached(input: String, excludedIds: Set<Int> = emptySet()): ParsedRange {
        val tokens = input.split(',', ' ', ';', '\n', '\t')
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        val comboKeys = LinkedHashMap<Int, Pair<Card, Card>>()
        val okTokens = ArrayList<String>()
        val badTokens = ArrayList<String>()

        fun addPair(a: Card, b: Card) {
            if (a.id == b.id || a.id in excludedIds || b.id in excludedIds) return
            val lo = minOf(a.id, b.id)
            val hi = maxOf(a.id, b.id)
            val key = (lo shl 6) or hi
            if (!comboKeys.containsKey(key)) {
                comboKeys[key] = if (a.rank.value >= b.rank.value) a to b else b to a
            }
        }

        fun addCategory(r1: Rank, r2: Rank, suffix: Char?) {
            if (r1 == r2) {
                for (s1 in 0..3) {
                    for (s2 in (s1 + 1)..3) {
                        addPair(Card(r1, Suit.fromIdx(s1)), Card(r2, Suit.fromIdx(s2)))
                    }
                }
                return
            }
            val high = if (r1.value > r2.value) r1 else r2
            val low = if (r1.value > r2.value) r2 else r1
            when (suffix?.lowercaseChar()) {
                's' -> {
                    for (s in 0..3) addPair(Card(high, Suit.fromIdx(s)), Card(low, Suit.fromIdx(s)))
                }
                'o' -> {
                    for (s1 in 0..3) {
                        for (s2 in 0..3) {
                            if (s1 != s2) addPair(Card(high, Suit.fromIdx(s1)), Card(low, Suit.fromIdx(s2)))
                        }
                    }
                }
                else -> {
                    for (s1 in 0..3) {
                        for (s2 in 0..3) {
                            addPair(Card(high, Suit.fromIdx(s1)), Card(low, Suit.fromIdx(s2)))
                        }
                    }
                }
            }
        }

        for (tok in tokens) {
            // 1. Exact 4-char hand e.g. AsKd, AhKh
            if (tok.length == 4 && isRankChar(tok[0]) && isSuitChar(tok[1]) && isRankChar(tok[2]) && isSuitChar(tok[3])) {
                val c1 = Card(Rank.fromSymbol(tok[0]), Suit.fromCode(tok[1].toString()))
                val c2 = Card(Rank.fromSymbol(tok[2]), Suit.fromCode(tok[3].toString()))
                if (c1.id != c2.id) {
                    addPair(c1, c2)
                    okTokens.add(tok)
                } else {
                    badTokens.add(tok)
                }
                continue
            }

            // 2. Dash range e.g. TT-77, AQs-ATs, KQo-KTo
            if ('-' in tok) {
                val parts = tok.split('-')
                if (parts.size == 2 && expandDash(parts[0], parts[1], ::addCategory)) {
                    okTokens.add(tok)
                } else {
                    badTokens.add(tok)
                }
                continue
            }

            // 3. Plus range e.g. QQ+, ATs+, AJo+, KQ+
            if (tok.endsWith("+")) {
                val base = tok.dropLast(1)
                if (expandPlus(base, ::addCategory)) {
                    okTokens.add(tok)
                } else {
                    badTokens.add(tok)
                }
                continue
            }

            // 4. Single hand notation e.g. AA, AKs, AKo, AK
            val parsed = parseHandAtom(tok)
            if (parsed != null) {
                addCategory(parsed.first, parsed.second, parsed.third)
                okTokens.add(tok)
            } else {
                badTokens.add(tok)
            }
        }

        return ParsedRange(
            combos = comboKeys.values.toList(),
            normalizedTokens = okTokens,
            unrecognizedTokens = badTokens
        )
    }

    private fun isRankChar(c: Char): Boolean = c.uppercaseChar() in "23456789TJQKA"
    private fun isSuitChar(c: Char): Boolean = c.lowercaseChar() in "shdc"

    private fun parseHandAtom(s: String): Triple<Rank, Rank, Char?>? {
        if (s.length !in 2..3) return null
        if (!isRankChar(s[0]) || !isRankChar(s[1])) return null
        val r1 = Rank.fromSymbol(s[0])
        val r2 = Rank.fromSymbol(s[1])
        val suf = if (s.length == 3) s[2].lowercaseChar() else null
        if (suf != null && suf != 's' && suf != 'o') return null
        if (r1 == r2 && suf != null) return null
        return Triple(r1, r2, suf)
    }

    private fun expandPlus(
        base: String,
        emit: (Rank, Rank, Char?) -> Unit
    ): Boolean {
        val atom = parseHandAtom(base) ?: return false
        val (r1, r2, suf) = atom
        if (r1 == r2) {
            for (v in r1.idx..Rank.ACE.idx) {
                val r = Rank.fromIdx(v)
                emit(r, r, null)
            }
            return true
        }
        val high = if (r1.value > r2.value) r1 else r2
        val low = if (r1.value > r2.value) r2 else r1
        for (v in low.idx until high.idx) {
            emit(high, Rank.fromIdx(v), suf)
        }
        return true
    }

    private fun expandDash(
        left: String,
        right: String,
        emit: (Rank, Rank, Char?) -> Unit
    ): Boolean {
        val a = parseHandAtom(left) ?: return false
        val b = parseHandAtom(right) ?: return false
        if (a.first == a.second && b.first == b.second) {
            val lo = minOf(a.first.idx, b.first.idx)
            val hi = maxOf(a.first.idx, b.first.idx)
            for (v in lo..hi) {
                val r = Rank.fromIdx(v)
                emit(r, r, null)
            }
            return true
        }
        val aHigh = maxOf(a.first.idx, a.second.idx)
        val aLow = minOf(a.first.idx, a.second.idx)
        val bHigh = maxOf(b.first.idx, b.second.idx)
        val bLow = minOf(b.first.idx, b.second.idx)
        if (aHigh != bHigh || a.third != b.third) return false
        for (v in minOf(aLow, bLow)..maxOf(aLow, bLow)) {
            emit(Rank.fromIdx(aHigh), Rank.fromIdx(v), a.third)
        }
        return true
    }
}
