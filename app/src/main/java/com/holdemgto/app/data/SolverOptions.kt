package com.holdemgto.app.data

import com.holdemgto.app.engine.PokerEvaluator
import com.holdemgto.app.model.Card

/** 솔버 시뮬레이션 시작 시점. 프리플랍/플랍/턴은 남은 보드를 무작위로 완성해 리버까지 진행한다. */
enum class SolverStartStreet {
    PREFLOP, FLOP, TURN, RIVER
}

/** 토너먼트 구간. 버블/하드버블에서는 ICM 압력을 근사해 약한 핸드를 레인지에서 제외한다. */
enum class TournamentPhase {
    NORMAL, BUBBLE, HARD_BUBBLE
}

object SolverCombos {

    /**
     * 버블 구간 필터: 리버 보드 기준 핸드 강도 상위 비율만 남긴다.
     * NORMAL은 그대로, BUBBLE은 상위 85%, HARD_BUBBLE은 상위 70%를 유지한다.
     * (실제 ICM 수학의 근사이며, UI에 근사임을 명시한다.)
     */
    fun filterByPhase(
        combos: List<Pair<Card, Card>>,
        board: List<Card>,
        phase: TournamentPhase
    ): List<Pair<Card, Card>> {
        val keepFraction = when (phase) {
            TournamentPhase.NORMAL -> 1.0
            TournamentPhase.BUBBLE -> 0.85
            TournamentPhase.HARD_BUBBLE -> 0.70
        }
        if (keepFraction >= 1.0 || combos.size <= 1 || board.size != 5) return combos
        val boardIds = board.map { it.id }.toIntArray()
        val scored = combos.map { combo ->
            val ids = intArrayOf(combo.first.id, combo.second.id) + boardIds
            combo to PokerEvaluator.evaluate7(ids)
        }
        val keep = maxOf(1, (combos.size * keepFraction).toInt())
        return scored.sortedByDescending { it.second }.take(keep).map { it.first }
    }
}
