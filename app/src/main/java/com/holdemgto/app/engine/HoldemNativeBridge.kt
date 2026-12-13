package com.holdemgto.app.engine

import com.holdemgto.app.model.Card
import kotlin.math.max
import kotlin.math.min
import kotlin.random.Random

data class NativeEquityOutput(
    val heroWinPct: Double,
    val tiePct: Double,
    val villainWinPct: Double,
    val heroEquityPct: Double,
    val validTrials: Int,
    val elapsedMs: Double,
    val usedNative: Boolean,
    val categoryPcts: List<Pair<HandCategory, Double>>
)

data class OopComboStrategy(
    val c1: Card,
    val c2: Card,
    val checkFreq: Double,
    val betFreq: Double,
    val ev: Double
) {
    val label: String get() = "${c1.display}${c2.display}"
}

data class IpComboStrategy(
    val c1: Card,
    val c2: Card,
    val vsCheckCheckFreq: Double,
    val vsCheckBetFreq: Double,
    val vsBetFoldFreq: Double,
    val vsBetCallFreq: Double,
    val vsBetRaiseFreq: Double,
    val ev: Double
) {
    val label: String get() = "${c1.display}${c2.display}"
}

data class RiverSolverOutput(
    val elapsedMs: Double,
    val oopRangeEv: Double,
    val ipRangeEv: Double,
    val potSize: Double,
    val betSize: Double,
    val usedNative: Boolean,
    val oopStrategies: List<OopComboStrategy>,
    val ipStrategies: List<IpComboStrategy>
)

object HoldemNativeBridge {

    val isNativeLoaded: Boolean = try {
        System.loadLibrary("holdem_gto_native")
        true
    } catch (_: UnsatisfiedLinkError) {
        false
    }

    private external fun nativeEvaluate7(cards: IntArray): Int

    private external fun nativeSimulateEquity(
        heroCombos: IntArray,
        villainCombos: IntArray,
        board: IntArray,
        trials: Int,
        seed: Long
    ): DoubleArray

    private external fun nativeSolveRiverCfr(
        board: IntArray,
        oopCombos: IntArray,
        ipCombos: IntArray,
        potSize: Double,
        effectiveStack: Double,
        betFraction: Double,
        iterations: Int
    ): DoubleArray

    fun evaluate7(cards: IntArray): Int {
        return if (isNativeLoaded) nativeEvaluate7(cards) else PokerEvaluator.evaluate7(cards)
    }

    fun simulateEquity(
        heroCombos: List<Pair<Card, Card>>,
        villainCombos: List<Pair<Card, Card>>,
        board: List<Card>,
        trials: Int = 500_000,
        seed: Long = System.nanoTime()
    ): NativeEquityOutput {
        val boardIds = IntArray(board.size) { board[it].id }
        val hArr = IntArray(heroCombos.size * 2)
        heroCombos.forEachIndexed { i, (a, b) ->
            hArr[i * 2] = a.id
            hArr[i * 2 + 1] = b.id
        }
        val vArr = IntArray(villainCombos.size * 2)
        villainCombos.forEachIndexed { i, (a, b) ->
            vArr[i * 2] = a.id
            vArr[i * 2 + 1] = b.id
        }

        if (isNativeLoaded) {
            val raw = nativeSimulateEquity(hArr, vArr, boardIds, trials, seed)
            if (raw.size >= 15) {
                val cats = HandCategory.entries.mapIndexed { idx, cat ->
                    cat to raw[6 + idx]
                }.filter { it.second >= 0.3 }.sortedByDescending { it.second }.take(5)
                return NativeEquityOutput(
                    heroWinPct = raw[0],
                    tiePct = raw[1],
                    villainWinPct = raw[2],
                    heroEquityPct = raw[3],
                    validTrials = raw[4].toInt(),
                    elapsedMs = raw[5],
                    usedNative = true,
                    categoryPcts = cats
                )
            }
        }

        return simulateEquityKotlinFallback(heroCombos, villainCombos, board, min(trials, 25_000), seed)
    }

    fun solveRiverCfr(
        board: List<Card>,
        oopCombos: List<Pair<Card, Card>>,
        ipCombos: List<Pair<Card, Card>>,
        potSize: Double,
        effectiveStack: Double,
        betFraction: Double = 0.75,
        iterations: Int = 800
    ): RiverSolverOutput {
        require(board.size == 5) { "리버 솔버는 보드 5장이 필요합니다." }
        val boardMask = board.fold(0L) { acc, c -> acc or (1L shl c.id) }
        val cleanOop = oopCombos.filter { (a, b) ->
            a.id != b.id && ((boardMask and ((1L shl a.id) or (1L shl b.id))) == 0L)
        }
        val cleanIp = ipCombos.filter { (a, b) ->
            a.id != b.id && ((boardMask and ((1L shl a.id) or (1L shl b.id))) == 0L)
        }

        val betSize = min(effectiveStack, max(1.0, potSize * betFraction))

        if (cleanOop.isEmpty() || cleanIp.isEmpty()) {
            return RiverSolverOutput(0.0, 0.0, 0.0, potSize, betSize, isNativeLoaded, emptyList(), emptyList())
        }

        if (isNativeLoaded) {
            val bArr = IntArray(5) { board[it].id }
            val oArr = IntArray(cleanOop.size * 2)
            cleanOop.forEachIndexed { idx, (a, b) -> oArr[idx * 2] = a.id; oArr[idx * 2 + 1] = b.id }
            val iArr = IntArray(cleanIp.size * 2)
            cleanIp.forEachIndexed { idx, (a, b) -> iArr[idx * 2] = a.id; iArr[idx * 2 + 1] = b.id }

            val raw = nativeSolveRiverCfr(bArr, oArr, iArr, potSize, effectiveStack, betFraction, iterations)
            if (raw.size >= 5) {
                val nOop = raw[3].toInt()
                val nIp = raw[4].toInt()
                if (raw.size >= 5 + nOop * 3 + nIp * 6 && nOop == cleanOop.size && nIp == cleanIp.size) {
                    var ptr = 5
                    val oopOut = ArrayList<OopComboStrategy>(nOop)
                    for (i in 0 until nOop) {
                        oopOut.add(
                            OopComboStrategy(
                                c1 = cleanOop[i].first,
                                c2 = cleanOop[i].second,
                                checkFreq = raw[ptr++],
                                betFreq = raw[ptr++],
                                ev = raw[ptr++]
                            )
                        )
                    }
                    val ipOut = ArrayList<IpComboStrategy>(nIp)
                    for (j in 0 until nIp) {
                        ipOut.add(
                            IpComboStrategy(
                                c1 = cleanIp[j].first,
                                c2 = cleanIp[j].second,
                                vsCheckCheckFreq = raw[ptr++],
                                vsCheckBetFreq = raw[ptr++],
                                vsBetFoldFreq = raw[ptr++],
                                vsBetCallFreq = raw[ptr++],
                                vsBetRaiseFreq = raw[ptr++],
                                ev = raw[ptr++]
                            )
                        )
                    }
                    return RiverSolverOutput(
                        elapsedMs = raw[0],
                        oopRangeEv = raw[1],
                        ipRangeEv = raw[2],
                        potSize = potSize,
                        betSize = betSize,
                        usedNative = true,
                        oopStrategies = oopOut,
                        ipStrategies = ipOut
                    )
                }
            }
        }

        return solveRiverCfrKotlinFallback(board, cleanOop, cleanIp, potSize, effectiveStack, betFraction, min(iterations, 250))
    }

    private fun simulateEquityKotlinFallback(
        heroCombos: List<Pair<Card, Card>>,
        villainCombos: List<Pair<Card, Card>>,
        board: List<Card>,
        trials: Int,
        seed: Long
    ): NativeEquityOutput {
        val tStart = System.nanoTime()
        val boardIds = board.map { it.id }
        var boardMask = 0L
        boardIds.forEach { boardMask = boardMask or (1L shl it) }

        val validHero = heroCombos.filter { (a, b) ->
            a.id != b.id && (boardMask and ((1L shl a.id) or (1L shl b.id))) == 0L
        }
        val validVil = villainCombos.filter { (a, b) ->
            a.id != b.id && (boardMask and ((1L shl a.id) or (1L shl b.id))) == 0L
        }
        if (validHero.isEmpty() || validVil.isEmpty()) {
            return NativeEquityOutput(0.0, 0.0, 0.0, 0.0, 0, 0.0, false, emptyList())
        }

        val rng = Random(seed)
        val needed = 5 - board.size
        val h7 = IntArray(7)
        val v7 = IntArray(7)
        boardIds.forEachIndexed { idx, id -> h7[2 + idx] = id; v7[2 + idx] = id }

        var wins = 0; var ties = 0; var losses = 0; var validTrials = 0
        val catCounts = IntArray(9)

        for (t in 0 until trials) {
            var hc = validHero[rng.nextInt(validHero.size)]
            var vc = validVil[rng.nextInt(validVil.size)]
            var attempts = 0
            while ((hc.first.id == vc.first.id || hc.first.id == vc.second.id ||
                    hc.second.id == vc.first.id || hc.second.id == vc.second.id) && attempts < 24
            ) {
                hc = validHero[rng.nextInt(validHero.size)]
                vc = validVil[rng.nextInt(validVil.size)]
                attempts++
            }
            if (hc.first.id == vc.first.id || hc.first.id == vc.second.id ||
                hc.second.id == vc.first.id || hc.second.id == vc.second.id
            ) continue

            h7[0] = hc.first.id; h7[1] = hc.second.id
            v7[0] = vc.first.id; v7[1] = vc.second.id

            var used = boardMask or (1L shl h7[0]) or (1L shl h7[1]) or (1L shl v7[0]) or (1L shl v7[1])
            for (d in 0 until needed) {
                var c: Int
                do { c = rng.nextInt(52) } while ((used and (1L shl c)) != 0L)
                used = used or (1L shl c)
                val slot = 2 + board.size + d
                h7[slot] = c
                v7[slot] = c
            }

            val hs = PokerEvaluator.evaluate7(h7)
            val vs = PokerEvaluator.evaluate7(v7)
            catCounts[hs ushr 20]++
            when {
                hs > vs -> wins++
                hs == vs -> ties++
                else -> losses++
            }
            validTrials++
        }

        val elapsed = (System.nanoTime() - tStart) / 1_000_000.0
        val tot = max(1, validTrials).toDouble()
        val cats = HandCategory.entries.mapIndexed { idx, cat ->
            cat to (catCounts[idx] / tot) * 100.0
        }.filter { it.second >= 0.3 }.sortedByDescending { it.second }.take(5)

        return NativeEquityOutput(
            heroWinPct = (wins / tot) * 100.0,
            tiePct = (ties / tot) * 100.0,
            villainWinPct = (losses / tot) * 100.0,
            heroEquityPct = ((wins + ties * 0.5) / tot) * 100.0,
            validTrials = validTrials,
            elapsedMs = elapsed,
            usedNative = false,
            categoryPcts = cats
        )
    }

    private fun solveRiverCfrKotlinFallback(
        board: List<Card>,
        oop: List<Pair<Card, Card>>,
        ip: List<Pair<Card, Card>>,
        pot: Double,
        stack: Double,
        betFrac: Double,
        iterations: Int
    ): RiverSolverOutput {
        val tStart = System.nanoTime()
        val nOop = oop.size
        val nIp = ip.size
        val bIds = board.map { it.id }
        val oopStr = IntArray(nOop) { idx ->
            PokerEvaluator.evaluate7(intArrayOf(oop[idx].first.id, oop[idx].second.id, bIds[0], bIds[1], bIds[2], bIds[3], bIds[4]))
        }
        val ipStr = IntArray(nIp) { idx ->
            PokerEvaluator.evaluate7(intArrayOf(ip[idx].first.id, ip[idx].second.id, bIds[0], bIds[1], bIds[2], bIds[3], bIds[4]))
        }

        val oopMask = LongArray(nOop) { (1L shl oop[it].first.id) or (1L shl oop[it].second.id) }
        val ipMask = LongArray(nIp) { (1L shl ip[it].first.id) or (1L shl ip[it].second.id) }

        val oopValid = Array(nOop) { ArrayList<Int>() }
        val ipValid = Array(nIp) { ArrayList<Int>() }
        var pairs = 0
        for (i in 0 until nOop) {
            for (j in 0 until nIp) {
                if ((oopMask[i] and ipMask[j]) == 0L) {
                    oopValid[i].add(j)
                    ipValid[j].add(i)
                    pairs++
                }
            }
        }
        val B = min(stack, max(1.0, pot * betFrac))
        if (pairs == 0) {
            return RiverSolverOutput(0.0, 0.0, 0.0, pot, B, false, emptyList(), emptyList())
        }

        val invPairs = 1.0 / pairs
        val rOop0 = DoubleArray(nOop * 2); val sOop0 = DoubleArray(nOop * 2); val stOop0 = DoubleArray(nOop * 2)
        val rOop3 = DoubleArray(nOop * 2); val sOop3 = DoubleArray(nOop * 2); val stOop3 = DoubleArray(nOop * 2)
        val rIp1 = DoubleArray(nIp * 2); val sIp1 = DoubleArray(nIp * 2); val stIp1 = DoubleArray(nIp * 2)
        val rIp2 = DoubleArray(nIp * 2); val sIp2 = DoubleArray(nIp * 2); val stIp2 = DoubleArray(nIp * 2)

        fun rm(r: DoubleArray, st: DoubleArray, idx: Int) {
            val r0 = max(0.0, r[idx * 2]); val r1 = max(0.0, r[idx * 2 + 1])
            val s = r0 + r1
            if (s > 1e-12) { st[idx * 2] = r0 / s; st[idx * 2 + 1] = r1 / s }
            else { st[idx * 2] = 0.5; st[idx * 2 + 1] = 0.5 }
        }

        for (t in 1..iterations) {
            val w = t.toDouble()
            for (i in 0 until nOop) { rm(rOop0, stOop0, i); rm(rOop3, stOop3, i) }
            for (j in 0 until nIp) { rm(rIp1, stIp1, j); rm(rIp2, stIp2, j) }

            for (i in 0 until nOop) {
                var evChk = 0.0; var evBet = 0.0; var ev3F = 0.0; var ev3C = 0.0
                for (j in oopValid[i]) {
                    val cmp = oopStr[i].compareTo(ipStr[j])
                    val sd0 = if (cmp > 0) pot else if (cmp == 0) 0.5 * pot else 0.0
                    val sdB = if (cmp > 0) pot + B else if (cmp == 0) 0.5 * pot else -B
                    val ipChk = stIp1[j * 2]; val ipBet = stIp1[j * 2 + 1]
                    val n3 = stOop3[i * 2 + 1] * sdB
                    evChk += invPairs * (ipChk * sd0 + ipBet * n3)
                    ev3C += invPairs * ipBet * sdB
                    evBet += invPairs * (stIp2[j * 2] * pot + stIp2[j * 2 + 1] * sdB)
                }
                val p0c = stOop0[i * 2]; val p0b = stOop0[i * 2 + 1]
                val v0 = p0c * evChk + p0b * evBet
                rOop0[i * 2] = max(0.0, rOop0[i * 2] + evChk - v0)
                rOop0[i * 2 + 1] = max(0.0, rOop0[i * 2 + 1] + evBet - v0)
                sOop0[i * 2] += w * p0c; sOop0[i * 2 + 1] += w * p0b

                val v3 = stOop3[i * 2 + 1] * ev3C
                rOop3[i * 2] = max(0.0, rOop3[i * 2] + ev3F - v3)
                rOop3[i * 2 + 1] = max(0.0, rOop3[i * 2 + 1] + ev3C - v3)
                sOop3[i * 2] += w * p0c * stOop3[i * 2]; sOop3[i * 2 + 1] += w * p0c * stOop3[i * 2 + 1]
            }

            for (i in 0 until nOop) { rm(rOop0, stOop0, i); rm(rOop3, stOop3, i) }

            for (j in 0 until nIp) {
                var ev1c = 0.0; var ev1b = 0.0; var ev2f = 0.0; var ev2c = 0.0
                for (i in ipValid[j]) {
                    val cmp = oopStr[i].compareTo(ipStr[j])
                    val ipSd0 = if (cmp < 0) pot else if (cmp == 0) 0.5 * pot else 0.0
                    val ipSdB = if (cmp < 0) pot + B else if (cmp == 0) 0.5 * pot else -B
                    val oChk = stOop0[i * 2]; val oBet = stOop0[i * 2 + 1]
                    ev1c += invPairs * oChk * ipSd0
                    ev1b += invPairs * oChk * (stOop3[i * 2] * pot + stOop3[i * 2 + 1] * ipSdB)
                    ev2c += invPairs * oBet * ipSdB
                }
                val v1 = stIp1[j * 2] * ev1c + stIp1[j * 2 + 1] * ev1b
                rIp1[j * 2] = max(0.0, rIp1[j * 2] + ev1c - v1)
                rIp1[j * 2 + 1] = max(0.0, rIp1[j * 2 + 1] + ev1b - v1)
                sIp1[j * 2] += w * stIp1[j * 2]; sIp1[j * 2 + 1] += w * stIp1[j * 2 + 1]

                val v2 = stIp2[j * 2 + 1] * ev2c
                rIp2[j * 2] = max(0.0, rIp2[j * 2] + ev2f - v2)
                rIp2[j * 2 + 1] = max(0.0, rIp2[j * 2 + 1] + ev2c - v2)
                sIp2[j * 2] += w * stIp2[j * 2]; sIp2[j * 2 + 1] += w * stIp2[j * 2 + 1]
            }
        }

        fun norm(s: DoubleArray, st: DoubleArray, count: Int) {
            for (k in 0 until count) {
                val tot = s[k * 2] + s[k * 2 + 1]
                if (tot > 1e-12) { st[k * 2] = s[k * 2] / tot; st[k * 2 + 1] = s[k * 2 + 1] / tot }
                else { st[k * 2] = 0.5; st[k * 2 + 1] = 0.5 }
            }
        }
        norm(sOop0, stOop0, nOop); norm(sOop3, stOop3, nOop); norm(sIp1, stIp1, nIp); norm(sIp2, stIp2, nIp)

        var totalOopEv = 0.0
        val oopEv = DoubleArray(nOop)
        val ipEv = DoubleArray(nIp)
        for (i in 0 until nOop) {
            if (oopValid[i].isEmpty()) continue
            val wi = 1.0 / oopValid[i].size
            for (j in oopValid[i]) {
                val cmp = oopStr[i].compareTo(ipStr[j])
                val sd0 = if (cmp > 0) pot else if (cmp == 0) 0.5 * pot else 0.0
                val sdB = if (cmp > 0) pot + B else if (cmp == 0) 0.5 * pot else -B
                val brChk = stIp1[j * 2] * sd0 + stIp1[j * 2 + 1] * (stOop3[i * 2 + 1] * sdB)
                val brBet = stIp2[j * 2] * pot + stIp2[j * 2 + 1] * sdB
                val pev = stOop0[i * 2] * brChk + stOop0[i * 2 + 1] * brBet
                oopEv[i] += wi * pev
                ipEv[j] += (pot - pev) / ipValid[j].size
                totalOopEv += invPairs * pev
            }
        }

        val elapsed = (System.nanoTime() - tStart) / 1_000_000.0
        return RiverSolverOutput(
            elapsedMs = elapsed,
            oopRangeEv = totalOopEv,
            ipRangeEv = pot - totalOopEv,
            potSize = pot,
            betSize = B,
            usedNative = false,
            oopStrategies = oop.indices.map { i ->
                OopComboStrategy(oop[i].first, oop[i].second, stOop0[i * 2], stOop0[i * 2 + 1], oopEv[i])
            },
            ipStrategies = ip.indices.map { j ->
                IpComboStrategy(ip[j].first, ip[j].second, stIp1[j * 2], stIp1[j * 2 + 1], stIp2[j * 2], stIp2[j * 2 + 1], 0.0, ipEv[j])
            }
        )
    }
}
