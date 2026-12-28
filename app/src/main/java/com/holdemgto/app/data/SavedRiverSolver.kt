package com.holdemgto.app.data

/**
 * 사용자가 저장한 리버 솔버 한 건.
 *
 * 전략 전체를 저장하는 대신 솔버 설정(보드/레인지/팟/스택/벳 비율)과
 * 결과 요약(EV/벳 사이즈)만 저장한다. 불러오면 설정을 복원해 다시 계산하므로
 * 저장 크기가 작고, 솔버가 개선돼도 최신 로직으로 다시 볼 수 있다.
 */
data class SavedRiverSolver(
    val id: String,
    val name: String,
    val createdAtMillis: Long,
    val boardCodes: List<String>,
    val oopRange: String,
    val ipRange: String,
    val potText: String,
    val stackText: String,
    val betFrac: Double,
    val betSize: Double,
    val oopRangeEv: Double,
    val ipRangeEv: Double,
    val elapsedMs: Double,
    // rev5: 솔버 설정 확장 필드 (구 저장본 디코드 시 기본값)
    val startStreet: SolverStartStreet = SolverStartStreet.RIVER,
    val phase: TournamentPhase = TournamentPhase.NORMAL,
    val usePreflopRanges: Boolean = false,
    val oopPositionName: String = "BB",
    val ipPositionName: String = "BTN",
    val oopStackText: String = "100",
    val ipStackText: String = "100",
    val betFracText: String = "75"
) {
    /** 목록 표시용 기본 이름: "Ks Qd 7c 4h 2s · Pot 18BB" */
    val boardLabel: String get() = boardCodes.joinToString(" ")
}

/**
 * SavedRiverSolver 목록 직렬화 (SharedPreferences 저장용).
 *
 * 레코드 구분자 ';', 필드 구분자 '|', 이스케이프 문자 '\'.
 * 레인지 문자열의 쉼표/플러스 등은 구분자가 아니어서 그대로 들어간다.
 * Android 의존성이 없어 JVM 단위 테스트로 검증한다.
 */
object SavedRiverSolvers {

    fun encode(list: List<SavedRiverSolver>): String =
        list.joinToString(RECORD_SEP) { encodeOne(it) }

    fun decode(saved: String?): List<SavedRiverSolver> {
        if (saved.isNullOrBlank()) return emptyList()
        return splitEscaped(saved, RECORD_SEP).mapNotNull { decodeOne(it) }
    }

    fun encodeOne(s: SavedRiverSolver): String {
        val fields = listOf(
            s.id,
            s.name,
            s.createdAtMillis.toString(),
            s.boardCodes.joinToString(","),
            s.oopRange,
            s.ipRange,
            s.potText,
            s.stackText,
            s.betFrac.toString(),
            s.betSize.toString(),
            s.oopRangeEv.toString(),
            s.ipRangeEv.toString(),
            s.elapsedMs.toString(),
            s.startStreet.name,
            s.phase.name,
            if (s.usePreflopRanges) "1" else "0",
            s.oopPositionName,
            s.ipPositionName,
            s.oopStackText,
            s.ipStackText,
            s.betFracText
        )
        return fields.joinToString(FIELD_SEP) { escape(it) }
    }

    fun decodeOne(record: String): SavedRiverSolver? {
        val f = splitEscaped(record, FIELD_SEP).map { unescape(it) }
        if (f.size < 13) return null
        return SavedRiverSolver(
            id = f[0],
            name = f[1],
            createdAtMillis = f[2].toLongOrNull() ?: 0L,
            boardCodes = f[3].split(",").map { it.trim() }.filter { it.isNotEmpty() },
            oopRange = f[4],
            ipRange = f[5],
            potText = f[6],
            stackText = f[7],
            betFrac = f[8].toDoubleOrNull() ?: 0.75,
            betSize = f[9].toDoubleOrNull() ?: 0.0,
            oopRangeEv = f[10].toDoubleOrNull() ?: 0.0,
            ipRangeEv = f[11].toDoubleOrNull() ?: 0.0,
            elapsedMs = f[12].toDoubleOrNull() ?: 0.0,
            // 구 포맷(13필드) 호환: 없으면 기본값
            startStreet = f.getOrNull(13)?.let { runCatching { SolverStartStreet.valueOf(it.trim()) }.getOrNull() } ?: SolverStartStreet.RIVER,
            phase = f.getOrNull(14)?.let { runCatching { TournamentPhase.valueOf(it.trim()) }.getOrNull() } ?: TournamentPhase.NORMAL,
            usePreflopRanges = f.getOrNull(15) == "1",
            oopPositionName = f.getOrNull(16)?.takeIf { it.isNotBlank() } ?: "BB",
            ipPositionName = f.getOrNull(17)?.takeIf { it.isNotBlank() } ?: "BTN",
            oopStackText = f.getOrNull(18)?.takeIf { it.isNotBlank() } ?: "100",
            ipStackText = f.getOrNull(19)?.takeIf { it.isNotBlank() } ?: "100",
            betFracText = f.getOrNull(20)?.takeIf { it.isNotBlank() } ?: "75"
        )
    }

    private const val RECORD_SEP = ";"
    private const val FIELD_SEP = "|"
    private const val ESCAPE = '\\'

    private fun escape(value: String): String = buildString {
        for (ch in value) {
            if (ch == ESCAPE || ch == FIELD_SEP[0] || ch == RECORD_SEP[0]) append(ESCAPE)
            append(ch)
        }
    }

    private fun unescape(value: String): String = buildString {
        var i = 0
        while (i < value.length) {
            val ch = value[i]
            if (ch == ESCAPE && i + 1 < value.length) {
                append(value[i + 1])
                i += 2
            } else {
                append(ch)
                i++
            }
        }
    }

    /** 이스케이프된 구분자로만 나눈다. */
    private fun splitEscaped(value: String, sep: String): List<String> {
        val out = ArrayList<String>()
        val current = StringBuilder()
        var i = 0
        while (i < value.length) {
            val ch = value[i]
            if (ch == ESCAPE && i + 1 < value.length) {
                current.append(ch).append(value[i + 1])
                i += 2
            } else if (sep.length == 1 && ch == sep[0]) {
                out.add(current.toString())
                current.setLength(0)
                i++
            } else {
                current.append(ch)
                i++
            }
        }
        out.add(current.toString())
        return out
    }
}
