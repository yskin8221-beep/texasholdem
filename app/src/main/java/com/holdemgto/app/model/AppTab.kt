package com.holdemgto.app.model

/**
 * 앱 메인 탭 정의와 표시 순서 인코딩.
 *
 * 순서 편집(드래그) 결과를 문자열로 저장했다가 복원하기 위한 순수 Kotlin 로직이라
 * Android/Desktop/JVM 테스트 어디서나 동일하게 동작한다.
 * 저장 형식: enum name을 쉼표로 연결 (예: "POT_ODDS,RANGE,TRAINER,...")
 */
enum class AppTab(val title: String) {
    RANGE("GTO 검색"),
    TRAINER("실전 연습"),
    SIMULATOR("승률 시뮬"),
    RIVER("리버 솔버"),
    GLOSSARY("용어 정리"),
    POT_ODDS("팟 오즈")
}

object TabOrder {

    /** 기본 표시 순서. 새 탭을 추가하면 여기 마지막에 넣으면 기존 저장 순서와도 호환된다. */
    val DEFAULT_ORDER: List<AppTab> = AppTab.entries.toList()

    /**
     * 저장된 문자열을 순서 리스트로 복원한다.
     * - 알 수 없는 이름은 무시한다.
     * - 중복은 처음 등장한 것만 남긴다.
     * - 누락된 탭(구 버전 저장본 등)은 기본 순서의 상대 순서를 유지하며 뒤에 붙인다.
     * - null/빈 문자열이면 기본 순서.
     */
    fun decode(saved: String?): List<AppTab> {
        if (saved.isNullOrBlank()) return DEFAULT_ORDER
        val seen = LinkedHashSet<AppTab>()
        for (token in saved.split(",")) {
            val tab = AppTab.entries.firstOrNull { it.name == token.trim().uppercase() }
            if (tab != null) seen.add(tab)
        }
        // 누락된 탭을 기본 순서대로 뒤에 채운다
        for (tab in DEFAULT_ORDER) seen.add(tab)
        return seen.toList()
    }

    fun encode(order: List<AppTab>): String =
        order.joinToString(",") { it.name }

    /** from 위치의 탭을 to 위치로 옮긴 새 리스트를 반환한다 (드래그 스왑/이동 공용). */
    fun moved(order: List<AppTab>, from: Int, to: Int): List<AppTab> {
        if (from !in order.indices || to !in order.indices || from == to) return order
        val result = order.toMutableList()
        val item = result.removeAt(from)
        result.add(to, item)
        return result
    }
}
