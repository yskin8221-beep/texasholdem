package com.holdemgto.app.data

/**
 * 홀덤 용어 정리 데이터.
 *
 * Android / Desktop(Compose for Desktop) / JVM 단위 테스트가 동일 파일을 공유한다.
 * 이 파일은 Android 의존성이 없는 순수 Kotlin으로 유지해야 데스크탑(:desktopApp)에서도 컴파일된다.
 */
enum class GlossaryCategory(val label: String, val description: String) {
    BASIC("기본 & 액션", "베팅의 가장 기본 단위"),
    POSITION("포지션", "앉은 자리와 정보 우위"),
    HAND_RANGE("핸드·레인지·프리플랍", "내 패를 범위로 생각하기"),
    BOARD_STREET("보드·스트릿·포스트플랍", "플랍 이후 전개와 액션"),
    MATH_GTO("수학·GTO·솔버", "확률, 기대값, 믹스 전략"),
    COMMON_MISTAKES("자주 틀리는 개념", "혼동하기 쉬운 개념과 슬랭")
}

enum class GlossaryLevel(val label: String) {
    BEGINNER("입문"),
    INTERMEDIATE("중급"),
    ADVANCED("고급")
}

/** 용어 1개 항목의 언어별 현지화 본문 (한국어 원문은 [GlossaryEntry] 필드에 있다). */
data class GlossaryText(
    val name: String,
    val shortDefinition: String,
    val detail: String,
    val example: String
)

data class GlossaryEntry(
    val id: String,
    val term: String,
    val abbreviation: String = "",
    val koreanName: String,
    val category: GlossaryCategory,
    val level: GlossaryLevel,
    val shortDefinition: String,
    val detail: String,
    val example: String,
    val aliases: List<String> = emptyList(),
    val relatedIds: List<String> = emptyList(),
    /** 언어별 번역 본문. GlossaryTranslations 병합본으로 채워진다 (없으면 한국어 원문 폴백). */
    val translations: Map<AppLanguage, GlossaryText> = emptyMap()
) {
    fun nameIn(language: AppLanguage): String =
        translations[language]?.name
            ?: if (language == AppLanguage.KO) koreanName else term

    fun shortIn(language: AppLanguage): String =
        translations[language]?.shortDefinition ?: shortDefinition

    fun detailIn(language: AppLanguage): String =
        translations[language]?.detail ?: detail

    fun exampleIn(language: AppLanguage): String =
        translations[language]?.example ?: example
}

object GlossaryData {

    private val baseEntries: List<GlossaryEntry> = listOf(

        // ---------------------------------------------------------------- BASIC
        GlossaryEntry(
            id = "texas-holdem",
            term = "Texas Hold'em",
            koreanName = "텍사스 홀덤",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "각자 홀카드 2장을 받고, 모두의 공동 카드(보드) 5장이 공개되는 게임. 내 카드 2장과 보드 5장, 총 7장 중 가장 좋은 5장 조합으로 승부를 겨룬다.",
            detail = "스트릿은 프리플랍 → 플랍(보드 3장) → 턴(보드 4장) → 리버(보드 5장) 순서로 진행된다. 마지막에 남은 플레이어끼리 7장 중 베스트 파이브를 공개(쇼다운)하거나, 상대가 전부 폴드하면 팟을 가져간다.",
            example = "내 홀카드가 As Kd이고 보드가 Ac 9s 4h 2c 7d라면, 베스트 파이브는 A 페어(A·A·K·9·7)이다.",
            aliases = listOf("홀덤", "홀뎀", "Holdem", "No Limit Hold'em", "NLHE")
        ),
        GlossaryEntry(
            id = "blind",
            term = "Blind",
            abbreviation = "SB / BB",
            koreanName = "블라인드",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "카드가 돌려지기 전에 강제로 넣는 베팅. 스몰 블라인드(SB)와 빅 블라인드(BB)가 있다.",
            detail = "블라인드는 첫 베팅 라운드의 기준이 된다. 예를 들어 1/2 블라인드 게임이면 SB가 1, BB가 2를 강제 투입하고, 이후 최소 레이즈는 BB의 2배인 4 이상이 된다.",
            example = "1/2 게임에서 BTN이 6으로 오픈하면, SB는 이미 1을 넣었으므로 콜하려면 5만 추가하면 된다.",
            aliases = listOf("SB", "BB", "Small Blind", "Big Blind", "스몰 블라인드", "빅 블라인드"),
            relatedIds = listOf("small-blind", "big-blind", "ante")
        ),
        GlossaryEntry(
            id = "ante",
            term = "Ante",
            koreanName = "앤티",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "블라인드와 별도로 모든 플레이어가 프리플랍 전에 강제 투입하는 칩. 팟을 키워 액션을 강제하는 장치다.",
            detail = "앤티 게임은 전원이 이미 팟에 돈을 넣은 상태라, 콜링의 팟 오즈가 좋아져 넓은 레인지로 플레이하게 된다. BB 앤티 방식처럼 한 명이 전원 몫을 내는 경우도 있다.",
            example = "BB 앤티 2인 1/2 게임: BB는 2를 내고, 팟은 이미 1+2+2=5부터 시작한다.",
            aliases = listOf("앤티", "BB Ante", "빅 블라인드 앤티"),
            relatedIds = listOf("blind", "pot")
        ),
        GlossaryEntry(
            id = "pot",
            term = "Pot",
            koreanName = "팟",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "테이블 중앙에 모인 칩의 총합. 이 팟을 누가 가져가느냐가 게임의 목표다.",
            detail = "팟 크기는 모든 의사결정의 기준이다. 벳 사이징, 팟 오즈, SPR, MDF 등 이 앱의 수학 용어 대부분은 현재 팟을 기준으로 계산된다.",
            example = "팟 100에 상대가 50을 벳했다면 총 팟은 150이 되고, 콜하려면 50을 내야 하므로 팟 오즈는 50/(100+50+50) 로 계산한다.",
            aliases = listOf("팟", "Pot Size"),
            relatedIds = listOf("pot-odds", "spr", "effective-stack")
        ),
        GlossaryEntry(
            id = "bet",
            term = "Bet",
            koreanName = "벳",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "아직 아무도 베팅하지 않은 차례에 처음 돈을 넣는 행위.",
            detail = "벳할 차례가 왔을 때만 할 수 있다. 상대가 이미 벳한 뒤에는 그 금액에 맞춰야 콜/레이즈/폴드를 선택한다.",
            example = "플랍에서 내가 먼저라면 40을 벳(vs 체크)할 수 있고, 상대는 콜·레이즈·폴드로 대응한다.",
            aliases = listOf("벳", "Betting"),
            relatedIds = listOf("check", "raise", "call")
        ),
        GlossaryEntry(
            id = "call",
            term = "Call",
            koreanName = "콜",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "상대의 벳/레이즈 금액과 동일하게 맞춰서 팟에 참여하는 행위.",
            detail = "콜하면 다음 스트릿으로 넘어간다. 단, 콜은 팟을 키우기만 할 뿐 주도권을 가져오지는 않으므로, 콜할 때는 팟 오즈와 내 핸드의 포스트플랍 플레이 가능성을 함께 본다.",
            example = "상대가 30을 벳했고 팟이 90이라면, 콜하려면 30을 넣으면 된다.",
            aliases = listOf("콜", "Calling", "콜링"),
            relatedIds = listOf("bet", "raise", "pot-odds", "limp")
        ),
        GlossaryEntry(
            id = "raise",
            term = "Raise",
            koreanName = "레이즈",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "상대의 벳/레이즈보다 더 큰 금액으로 베팅하는 행위. 주도권을 가져오고 상대를 압박한다.",
            detail = "노리밋 홀덤에서는 현재까지의 총 베팅액의 최소 2배 이상으로 레이즈해야 한다(규칙에 따라 예외 적용). 레이즈할 수 있는 차례가 다시 돌아오면 액션은 리오픈된다.",
            example = "상대가 10으로 오픈하면 최소 20 이상으로 3벳(재레이즈)할 수 있다.",
            aliases = listOf("레이즈", "Raise", "팅크"),
            relatedIds = listOf("bet", "three-bet", "four-bet")
        ),
        GlossaryEntry(
            id = "fold",
            term = "Fold",
            koreanName = "폴드",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "팟을 포기하고 카드를 버리는 행위. 이미 넣은 칩은 되돌려받지 못한다.",
            detail = "폴드는 패배가 아니라 손실을 제한하는 기술이다. GTO에서는 레인지 전체를 레이즈/콜/폴드 비율로 나눠, 약한 하단부를 자연스럽게 폴드하게 설계한다.",
            example = "리버에서 상대가 큰 벳을 했고 내 핸드가 블러프 캐쳐 수준이라면, 팟 오즈가 맞지 않을 때 폴드가 정답이 될 수 있다.",
            aliases = listOf("폴드", "Fold", "다이")
        ),
        GlossaryEntry(
            id = "check",
            term = "Check",
            koreanName = "체크",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "베팅할 금액이 없을 때, 칩을 넣지 않고 차례를 넘기는 행위.",
            detail = "체크는 '패스를 선언한다'는 뜻이 아니다. 상대가 벳하면 콜/레이즈/폴드를 다시 선택해야 한다. 체크-레이즈 같은 트랩도 여기서 출발한다.",
            example = "플랍에서 내가 먼저 체크하고, 상대가 30을 벳하면 나는 콜·레이즈·폴드 중 하나를 선택한다.",
            aliases = listOf("체크", "Check", "패스"),
            relatedIds = listOf("check-raise", "bet")
        ),
        GlossaryEntry(
            id = "all-in",
            term = "All-in",
            abbreviation = "ALL-IN",
            koreanName = "올인",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "보유 칩 전부를 팟에 넣는 것. 상대도 올인해야 승부가 완전히 갈린다.",
            detail = "올인은 상대 스택보다 작을 수 있으며, 이 경우 메인 팟과 사이드 팟으로 나뉜다. 사이드 팟은 해당 구간에 기여한 플레이어들끼리만 경쟁한다.",
            example = "내 스택이 50이고 상대가 100을 올인하면, 나는 50까지만 메인 팟에 참여하고 나머지는 상대끼리(나 없이) 경쟁하는 별도 팟이 된다.",
            aliases = listOf("올인", "All In", "올인 선언"),
            relatedIds = listOf("effective-stack", "equity")
        ),
        GlossaryEntry(
            id = "showdown",
            term = "Showdown",
            koreanName = "쇼다운",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "리버 베팅이 끝난 뒤 남은 플레이어가 카드를 공개해 승자를 가리는 최종 단계.",
            detail = "쇼다운까지 가면 베스트 파이브로 승부가 갈린다. 쇼다운 밸류(showdown value)는 별도 베팅 없이 끝까지 가서 이기는 확률적 가치로, 블러프 캐쳐처럼 약하게 이기는 핸드를 지칭할 때도 쓰인다.",
            example = "리버에서 둘 다 체크하면 쇼다운으로 넘어가며, 더 높은 페어를 가진 쪽이 팟을 가져간다.",
            aliases = listOf("쇼다운", "Show Down", "카드 공개"),
            relatedIds = listOf("showdown-value", "muck")
        ),
        GlossaryEntry(
            id = "muck",
            term = "Muck",
            koreanName = "먹 (카드 버리기)",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "승부를 포기하고 카드를 버리는 것. 쇼다운에서 질 것이 확실할 때 카드를 공개하지 않고 버리는 행위를 가리킨다.",
            detail = "규칙에 따라, 이긴 핸드라도 선언하지 않으면 패자로 처리될 수 있다. 상대가 먼저 카드를 보여줘야 내 카드를 보여줄 수 있는 의무가 생기는 식이다.",
            example = "상대가 카드를 공개했고 내 핸드가 지는 것을 확인하면, 나는 카드를 공개하지 않고 먹할 수 있다.",
            aliases = listOf("먹", "Muck", "카드 버리기", "패")
        ),
        GlossaryEntry(
            id = "limp",
            term = "Limp",
            koreanName = "림프",
            category = GlossaryCategory.BASIC,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "오픈 레이즈 없이, 기본 블라인드 금액만 콜해서 팟에 진입하는 것.",
            detail = "BB에서 공짜로 보는 체크는 림프가 아니다. 림프는 주도권 없이 팟에 들어가기 쉬워 현대 GTO에서는 대부분 기피하지만, SB에서 콜하거나 약한 페어로 멀티웨이 팟을 노리는 특수 상황이 있다.",
            example = "전원이 폴드한 뒤 SB가 1만 더 넣어 BB와 헤즈업으로 가는 것이 전형적인 SB 림프다.",
            aliases = listOf("림프", "Limp", "Limping", "미니 콜"),
            relatedIds = listOf("open-raise", "rfi", "small-blind")
        ),

        // ---------------------------------------------------------------- POSITION
        GlossaryEntry(
            id = "position",
            term = "Position",
            koreanName = "포지션",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "베팅 라운드에서 마지막에 행동하는 쪽이 가진 정보 우위. IP(인 포지션)와 OOP(아웃 오브 포지션)로 나뉜다.",
            detail = "행동이 늦을수록 상대의 액션을 보고 결정할 수 있어 유리하다. 프리플랍 이후 스트릿에서는 BTN이 가장 마지막에 행동한다. 포지션 우위는 같은 핸드의 가치를 크게 높인다.",
            example = "BTN vs BB 헤즈업에서, 플랍 이후에는 BB가 먼저 행동하므로 BTN이 IP, BB가 OOP다.",
            aliases = listOf("포지션", "IP", "OOP", "In Position", "Out of Position"),
            relatedIds = listOf("button", "cutoff")
        ),
        GlossaryEntry(
            id = "button",
            term = "Button",
            abbreviation = "BTN",
            koreanName = "버튼 (딜러)",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "딜러 버튼 자리. 프리플랍에서는 SB·BB 다음에 행동하고, 포스트플랍에서는 마지막에 행동하는 가장 유리한 자리다.",
            detail = "BTN은 가장 넓게 오픈할 수 있고, 포스트플랍에서는 항상 마지막에 결정하므로 레인지 전체의 가치가 가장 높다. 오른쪽 자리의 SB는 포스트플랍에서 OOP가 된다.",
            example = "전원이 폴드하고 BTN 차례라면, 약한 핸드까지 오픈 레이즈해 블라인드를 훔칠 수 있다.",
            aliases = listOf("BTN", "Button", "버튼", "딜러"),
            relatedIds = listOf("cutoff", "small-blind", "position")
        ),
        GlossaryEntry(
            id = "small-blind",
            term = "Small Blind",
            abbreviation = "SB",
            koreanName = "스몰 블라인드",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "버튼 바로 왼쪽 자리. 프리플랍에 BB의 절반을 강제 투입하고, 포스트플랍에서는 OOP가 된다.",
            detail = "SB는 이미 돈을 넣었지만 자리 자체는 불리하다. 그래서 vs BTN 오픈에서는 콜보다 3벳을 더 많이 섞는 게 일반적이며, 콜하더라도 플랍 이후 OOP 난이도를 감안해야 한다.",
            example = "1/2 게임에서 SB는 1을 강제 투입한다. BTN이 6으로 오픈하면 SB는 5만 더 넣으면 콜이다.",
            aliases = listOf("SB", "Small Blind", "스몰 블라인드"),
            relatedIds = listOf("big-blind", "blind-defense", "limp")
        ),
        GlossaryEntry(
            id = "big-blind",
            term = "Big Blind",
            abbreviation = "BB",
            koreanName = "빅 블라인드",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "SB 왼쪽 자리. 프리플랍 기준 베팅 단위(1BB)를 결정하고 강제 투입한다. 이미 팟에 들어 있어 방어할 때 추가 콜 금액이 적다.",
            detail = "BB는 프리플랍에 '공짜로 체크'할 수 있고, 오픈을 상대할 때 이미 1BB를 냈기 때문에 콜의 팟 오즈가 좋다. 그래서 BB 방어 레인지는 포지션들보다 넓다.",
            example = "BTN이 2.5BB로 오픈하면 BB는 1.5BB만 추가하면 콜이 된다.",
            aliases = listOf("BB", "Big Blind", "빅 블라인드"),
            relatedIds = listOf("small-blind", "blind-defense", "vpip")
        ),
        GlossaryEntry(
            id = "utg",
            term = "Under the Gun",
            abbreviation = "UTG",
            koreanName = "언더 더 건",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "BB 바로 왼쪽, 프리플랍에 가장 먼저 행동하는 자리. 6인 테이블에서는 얼리 포지션(EP)에 해당한다.",
            detail = "UTG는 뒤에 다섯 명이 남아 있어 가장 타이트하게 오픈해야 한다. 이 앱의 GTO 검색 탭에서 UTG RFI는 BTN보다 훨씬 좁은 레인지로 나타난다.",
            example = "6인 테이블에서 UTG RFI는 대략 상위 10~13% 레인지로 시작하는 경우가 많다.",
            aliases = listOf("UTG", "언더 더 건", "EP", "얼리 포지션"),
            relatedIds = listOf("hijack", "cutoff", "rfi")
        ),
        GlossaryEntry(
            id = "hijack",
            term = "Hijack",
            abbreviation = "HJ",
            koreanName = "하이잭",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "버튼의 두 칸 왼쪽 자리로, 미들 포지션(MP)에 속한다. CO와 BTN이 아직 남아 있어 타이트한 오픈이 요구된다.",
            detail = "6인 테이블에서 HJ는 UTG 다음으로 강하게 플레이해야 하는 자리다. 9인 테이블의 MP1/MP2와 비슷하게 취급한다.",
            example = "HJ 오픈 후 CO가 3벳하면, HJ는 콜보다 폴드/4벳을 더 자주 선택하게 된다.",
            aliases = listOf("HJ", "하이잭", "MP", "미들 포지션"),
            relatedIds = listOf("utg", "cutoff", "rfi")
        ),
        GlossaryEntry(
            id = "cutoff",
            term = "Cutoff",
            abbreviation = "CO",
            koreanName = "컷오프",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "버튼 바로 오른쪽 자리. BTN 다음으로 유리한 레이트 포지션(LP)으로, 넓은 오픈이 가능하다.",
            detail = "CO는 BTN이 남아 있어 UTG/HJ보다 신중해야 하지만, SB/BB만 상대하면 BTN처럼 넓게 플레이할 수 있다. 스틸(블라인드 스틸)도 주로 여기서 시작한다.",
            example = "전원이 폴드하고 CO 차례라면, BTN보다 약간 타이트하게, 그러나 EP보다는 훨씬 넓게 오픈한다.",
            aliases = listOf("CO", "컷오프", "LP", "레이트 포지션"),
            relatedIds = listOf("button", "hijack", "open-raise")
        ),
        GlossaryEntry(
            id = "early-middle-late",
            term = "Early / Middle / Late Position",
            abbreviation = "EP / MP / LP",
            koreanName = "얼리·미들·레이트 포지션",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "테이블 자리의 그룹 이름. 6인 테이블 기준 UTG=EP, HJ=MP, CO/BTN=LP, SB/BB는 블라인드 그룹으로 묶는 경우가 많다.",
            detail = "9인 테이블에서는 EP(UTG, UTG+1, MP1), MP(MP2 등), MP/HJ, LP(CO, BTN)로 세분한다. 이 그룹이 바뀔수록 오픈 레인지가 넓어지는 원리를 기억하면 위치별 레인지를 외우기 쉽다.",
            example = "같은 AKo라도 EP에서는 오픈이 기본이지만, LP에서는 3벳 비율이 훨씬 올라가는 식으로 대응이 달라진다.",
            aliases = listOf("EP", "MP", "LP", "얼리 포지션", "미들 포지션", "레이트 포지션"),
            relatedIds = listOf("utg", "button", "range")
        ),
        GlossaryEntry(
            id = "blind-defense",
            term = "Blind Defense",
            koreanName = "블라인드 방어",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "SB/BB 자리에서 상대의 오픈 레이즈에 콜·3벳으로 대응해 블라인드를 지키는 플레이 전체.",
            detail = "이미 블라인드를 냈으므로 콜의 추가 비용이 적고, BB는 공짜 체크 기회도 있어 넓게 방어한다. 단 SB는 포스트플랍 OOP라는 핸디캡 때문에 콜보다 3벳 비중을 높게 설계한다.",
            example = "BTN이 2.5BB 오픈 시 BB는 약 30~40% 레인지로 콜/3벳해 방어하는 식이다.",
            aliases = listOf("블라인드 방어", "Blind Defense", "BB Defense", "SB Defense"),
            relatedIds = listOf("big-blind", "small-blind", "three-bet", "vs-rfi")
        ),
        GlossaryEntry(
            id = "vs-rfi",
            term = "vs RFI",
            koreanName = "vs RFI (대응)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "상대가 Raise First In(처음 오픈 레이즈)했을 때의 대응 시나리오. 콜·3벳·폴드로 나눠 의사결정한다.",
            detail = "이 앱의 'vs RFI (방어)' 탭이 바로 이 상황이다. 상대 포지션보다 내 포지션이 이로울수록 콜 비중이 올라가고, 불리하면 3벳이나 폴드를 늘린다.",
            example = "BTN의 오픈에 BB가 대응하면 콜이 많고, UTG의 오픈에 SB가 대응하면 콜이 급격히 줄어든다.",
            aliases = listOf("vs RFI", "대응", "방어"),
            relatedIds = listOf("rfi", "blind-defense", "three-bet")
        ),

        // ---------------------------------------------------------------- HAND RANGE
        GlossaryEntry(
            id = "hole-cards",
            term = "Hole Cards",
            koreanName = "홀카드",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "각 플레이어에게 앞면이 보이지 않게(뒤집어) 나누는 개인 카드 2장.",
            detail = "홀카드는 상대에게 보이지 않으며, 보드와 조합해 최종 7장을 만든다. 프리플랍 레인지는 홀카드 2장의 랭크와 수트 관계로 분류된다.",
            example = "As Kd는 에이스-킹 오프수딧(AKo) 홀카드다.",
            aliases = listOf("홀카드", "Hole Card", "내 패")
        ),
        GlossaryEntry(
            id = "hand-rankings",
            term = "Hand Rankings",
            koreanName = "핸드 랭킹 (족보)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "포커 핸드의 강자 순서. 위에서 아래로 로열 플러시 > 스트레이트 플러시 > 포카드 > 풀하우스 > 플러시 > 스트레이트 > 트립스 > 투페어 > 원페어 > 하이카드.",
            detail = "홀덤에서는 내 홀카드 2장과 보드 5장, 총 7장 중 가장 좋은 5장을 뽑아 비교한다. 타이(무승부)는 베스트 파이브가 완전히 동점일 때만 발생하며 팟을 나눈다.",
            example = "보드가 Ks Qd 7c 4h 2s이고 내 카드가 Kh 3d라면, 핸드는 K 원페어다.",
            aliases = listOf("족보", "핸드 랭킹", "Hand Ranking", "베스트 파이브"),
            relatedIds = listOf("texas-holdem", "nut")
        ),
        GlossaryEntry(
            id = "suited",
            term = "Suited",
            abbreviation = "s",
            koreanName = "수딧 (동일 무늬)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "홀카드 2장의 무늬가 같은 조합. 표기에서는 's'를 붙인다. 예: AKs, 76s.",
            detail = "수딧 핸드는 4가지 무늬 조합이 존재하므로 총 4콤보를 차지한다. 플러시 드로우와 스트레이트 플러시 가능성이 있어 오프수딧보다 상대적으로 높은 가치가 평가된다.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc — 총 4콤보가 AKs다.",
            aliases = listOf("수딧", "Suited", "s", "같은 무늬"),
            relatedIds = listOf("offsuit", "combo", "draw")
        ),
        GlossaryEntry(
            id = "offsuit",
            term = "Offsuit",
            abbreviation = "o",
            koreanName = "오프수딧 (다른 무늬)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "홀카드 2장의 무늬가 다른 조합. 표기에서는 'o'를 붙인다. 예: AKo, QJo.",
            detail = "오프수딧은 무늬 선택이 4×3=12가지라 총 12콤보를 차지한다. 수딧보다 플러시 가능성이 없어 보통 더 약하게 평가되며, 강한 오프수딧(AKo 등)은 예외적으로 강하게 취급된다.",
            example = "As Kd처럼 무늬가 다르면 AKo이며 12콤보이다.",
            aliases = listOf("오프수딧", "Offsuit", "o", "다른 무늬"),
            relatedIds = listOf("suited", "combo")
        ),
        GlossaryEntry(
            id = "pocket-pair",
            term = "Pocket Pair",
            koreanName = "포켓 페어",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "홀카드 2장의 랭크가 같은 패. 예: 77, QQ, AA.",
            detail = "포켓 페어는 6가지 무늬 조합(4콤보 선택)이라 6콤보를 차지한다. 플랍에서 세트(set)로 발전할 가능성이 있고, 높은 페어는 오버페어로 강하게 플레이된다.",
            example = "77은 7♠7♥, 7♦7♣ 등 총 6콤보이며, 플랍에 7이 등장하면 세트가 된다.",
            aliases = listOf("포켓 페어", "Pocket Pair", "페어", "핸드 페어"),
            relatedIds = listOf("overpair", "combo", "set")
        ),
        GlossaryEntry(
            id = "set",
            term = "Set",
            koreanName = "세트",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "내 포켓 페어와 보드 카드가 만나 랭크 3장이 된 것(포켓 페어로부터의 트립스).",
            detail = "보드상의 페어와 내 카드 1장으로 완성되는 트립스(trips)와 구분한다. 세트는 상대가 눈치채기 어렵고, 보드 페어를 이용하는 트립스보다 보통 더 숨겨진 강한 핸드로 취급된다.",
            example = "내 홀카드 99, 보드 9♥ 4♣ 2♠ → 9 세트.",
            aliases = listOf("세트", "Set", "셋오브어카인드"),
            relatedIds = listOf("pocket-pair", "hand-rankings")
        ),
        GlossaryEntry(
            id = "combo",
            term = "Combo",
            koreanName = "콤보",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "레인지 표기에서 실제 카드 조합의 개수 단위. 전체 덱은 52장 중 2장을 뽑는 조합이라 총 1,326콤보다.",
            detail = "핸드 타입 169개(페어 13 + 수딧 78 + 오프수딧 78)가 서로 다른 콤보 수를 가진다: 페어 6콤보, 수딧 4콤보, 오프수딧 12콤보. 13×6 + 78×4 + 78×12 = 1,326 이다.",
            example = "AA는 6콤보, AKs는 4콤보, AKo는 12콤보로, AK 전체는 16콤보다.",
            aliases = listOf("콤보", "Combo", "Combination"),
            relatedIds = listOf("range", "suited", "offsuit", "pocket-pair")
        ),
        GlossaryEntry(
            id = "range",
            term = "Range",
            koreanName = "레인지 (범위)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "하나의 핸드가 아니라, 그 시점의 플레이가 가능한 모든 핸드의 집합. 상대의 가능한 핸드 전체를 '범위'로 추정한다.",
            detail = "포커 실력은 내 핸드 하나를 외우는 것이 아니라 상대 레인지와 내 레인지의 관계를 보는 데서 온다. 이 앱의 13×13 매트릭스가 바로 레인지 시각화 도구이며, 색상 분포가 레이즈·콜·폴드 비율을 나타낸다.",
            example = "'BTN 오픈 레인지'는 버튼 자리에서 오픈할 수 있는 약 상위 30~45% 핸드 전체를 가리킨다.",
            aliases = listOf("레인지", "Range", "범위", "핸드 레인지"),
            relatedIds = listOf("combo", "rfi", "vpip", "blockers")
        ),
        GlossaryEntry(
            id = "vpip",
            term = "VPIP",
            abbreviation = "VPIP",
            koreanName = "VPIP (자발적 팟 참여율)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "Voluntarily Put money In Pot의 약자. 프리플랍에 스스로 돈을 넣어 팟에 참여한 비율.",
            detail = "BB에서 공짜로 체크한 경우나 강제 블라인드는 VPIP에 세지 않는다. 콜·레이즈로 들어간 비율이므로, 타이트한 플레이어는 VPIP가 낮고/loose한 플레이어는 높다. 이 앱 GTO 검색 탭 상단의 VPIP %가 해당 스팟 레인지의 참여율이다.",
            example = "BTN RFI 레인지의 VPIP가 42%라면, 버튼 자리에서는 덱의 42%에 해당하는 콤보로 팟에 들어간다는 뜻이다.",
            aliases = listOf("VPIP", "팟 참여율", "Voluntarily Put In Pot"),
            relatedIds = listOf("pfr", "range", "big-blind")
        ),
        GlossaryEntry(
            id = "pfr",
            term = "PFR",
            abbreviation = "PFR",
            koreanName = "PFR (프리플랍 레이즈율)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "Pre-Flop Raise의 약자. 프리플랍에 레이즈한 비율. VPIP에서 콜 비중을 빼면 PFR이 된다.",
            detail = "VPIP와 PFR의 차이(Gap)는 콜 성향을 보여준다. 콜링 스테이션은 VPIP는 높지만 PFR이 낮으며, 어그레시브한 플레이어는 둘의 간격이 좁다.",
            example = "VPIP 25%, PFR 20%인 플레이어는 들어간 팟의 대부분을 레이즈로 열었다는 뜻이다.",
            aliases = listOf("PFR", "프리플랍 레이즈율", "Preflop Raise"),
            relatedIds = listOf("vpip", "rfi")
        ),
        GlossaryEntry(
            id = "rfi",
            term = "RFI",
            abbreviation = "RFI",
            koreanName = "RFI (선제 오픈)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "Raise First In. 아무도 들어오지 않은 팟에서 처음으로 레이즈해 오픈하는 것, 또는 그 레인지.",
            detail = "포지션별로 RFI 레인지가 완전히 달라진다. UTG는 타이트하게, BTN은 넓게 오픈한다. 이 앱 GTO 검색 탭의 'RFI' 시나리오가 포지션·스택별 선제 오픈 레인지다.",
            example = "BTN RFI는 대략 상위 40% 안팎까지 넓게 가져가는 한편, UTG RFI는 상위 12% 수준에서 시작한다.",
            aliases = listOf("RFI", "선제 오픈", "Raise First In", "오픈 레인지"),
            relatedIds = listOf("open-raise", "vs-rfi", "vpip")
        ),
        GlossaryEntry(
            id = "open-raise",
            term = "Open Raise",
            koreanName = "오픈 레이즈",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "팟에 아무도 콜하지 않은 상태에서 기준 베팅(블라인드)보다 크게 레이즈해 첫 액션을 여는 것.",
            detail = "일반적으로 2~2.5BB 정도로 오픈한다. 오픈 사이즈는 레인지 전체에 일관되게 적용해야 상대가 내 핸드를 좁히기 어렵다.",
            example = "100BB 스택에서 BTN 오픈을 2.5BB로 통일하면, 콜에서는 강약한 핸드를 섞어 플레이할 수 있다.",
            aliases = listOf("오픈", "Open", "Open Raise", "오픈 레이즈"),
            relatedIds = listOf("rfi", "raise", "three-bet")
        ),
        GlossaryEntry(
            id = "three-bet",
            term = "3-Bet",
            koreanName = "3-벳 (재레이즈)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "오픈 레이즈 이후의 재레이즈. 베팅을 세는 방식상 1벳(BB)·2벳(오픈)에 이은 세 번째 벳이라 3벳이라 부른다.",
            detail = "3벳 레인지는 밸류 핸드와 블러프 핸드를 섞어 구성한다. 상대가 BB 방어처럼 넓게 콜하면 3벳터는 IP에서 주도권을 쥐고, IP가 아니면 콜보다 폴드를 늘린다.",
            example = "BTN이 2.5BB 오픈하면 BB의 3벳은 대략 9~10BB 사이즈로 레이즈하는 경우가 많다.",
            aliases = listOf("3벳", "3-Bet", "재레이즈", "쓰리벳"),
            relatedIds = listOf("four-bet", "vs-rfi", "blind-defense", "squeeze")
        ),
        GlossaryEntry(
            id = "four-bet",
            term = "4-Bet",
            koreanName = "4-벳",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "3벳 이후의 재레이즈. 보통 오픈 → 3벳 → 4벳으로 이어지며, 프리플랍에서 가장 큰 베팅 단계 중 하나다.",
            detail = "4벳 레인지는 매우 타이트하다(AA, KK, AKs 등). 5벳이 나오면 사실상 올인 대결에 가깝다. 스택이 얕을 때는 4벳이 사실상 올인과 같은 커밋이 된다.",
            example = "UTG 오픈에 BTN이 3벳하고 UTG가 4벳하면, 대부분 AA/KK/AKs 대결로 좁혀진다.",
            aliases = listOf("4벳", "4-Bet", "포벳"),
            relatedIds = listOf("three-bet", "all-in", "effective-stack")
        ),
        GlossaryEntry(
            id = "squeeze",
            term = "Squeeze",
            koreanName = "스퀴즈",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "한 명이 오픈하고 다른 한 명이 콜한 뒤, 뒤에서 3벳으로 끼어드는 플레이. 두 선수의 콜 금액을 함께 압박한다는 뜻이다.",
            detail = "스퀴즈는 오픈너와 콜러 양쪽 모두에게 부담을 준다. 멀티웨이 팟에서 콜보다 3벳으로 줄이는 편이 유리한 경우가 많아 고급 포지션 플레이의 대표 기술이다.",
            example = "UTG 오픈, HJ가 콜한 뒤 BTN이 중간 강도 핸드까지 스퀴즈 3벳을 넣는다.",
            aliases = listOf("스퀴즈", "Squeeze", "스퀴즈 플레이"),
            relatedIds = listOf("three-bet", "position")
        ),
        GlossaryEntry(
            id = "suited-connectors",
            term = "Suited Connectors",
            koreanName = "수딧 커넥터",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "수트가 같고 랭크가 연속인 핸드. 예: 76s, T9s, JTs.",
            detail = "낮은 페어보다 플랍 적중 시 이길 확률은 낮지만, 스트레이트·플러시·투페어까지 발전할 수 있어 함대 에퀴티(realization)가 좋다. 특히 IP에서는 콜 가치가 상대적으로 높다.",
            example = "T9s가 8♥ 7♥ J♥ 플랍을 맞히면 너츠 스트레이트 플러시까지 발전할 수 있다.",
            aliases = listOf("수딧 커넥터", "Suited Connector", "커넥터"),
            relatedIds = listOf("suited", "broadway", "equity")
        ),
        GlossaryEntry(
            id = "broadway",
            term = "Broadway",
            koreanName = "브로드웨이",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "숙 랭크 T·J·Q·K·A를 포함하는 핸드들의 총칭. 스트레이트의 최고 구간을 이룬다.",
            detail = "브로드웨이 핸드는 상대적으로 강한 하이카드/원페어를 만들며, A를 포함하면 키커 우위도 챙긴다. 커뮤니티에서는 '브로드웨이 레인지'처럼 강한 구간을 지칭할 때 사용한다.",
            example = "KQo, JTo, ATs 등은 모두 브로드웨이에 속한다.",
            aliases = listOf("브로드웨이", "Broadway"),
            relatedIds = listOf("kicker", "suited-connectors")
        ),
        GlossaryEntry(
            id = "kicker",
            term = "Kicker",
            koreanName = "키커",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "페어 등 동점 핸드 구간에서 승부를 가르는 나머지 높은 카드. 예: A 페어에서 내 두 번째 카드가 강하면 키커 우위.",
            detail = "같은 원페어라도 키커가 높으면 이긴다. AK vs AQ처럼 A 페어가 나왔을 때, 킹 키커가 퀸 키커를 이기는 식이다. 도미넌스(dominated) 핸드는 보통 키커나 상대보다 낮은 높은 카드 때문에 지는 경우를 말한다.",
            example = "보드 A♠ 9♦ 4♣ 2♠ 7♥, 내 카드 A♥ K♦ vs 상대 A♥ Q♦ → K 키커 승리.",
            aliases = listOf("키커", "Kicker", "세컨드 카드"),
            relatedIds = listOf("broadway", "hand-rankings")
        ),
        GlossaryEntry(
            id = "domination",
            term = "Domination",
            koreanName = "도미넌스 (지배 당함)",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "내 높은 카드가 상대의 높은 카드와 겹치고 상대 키커가 더 강해, 상대가 나올 때마다 지는 관계.",
            detail = "예: 내 AQ vs 상대 AK. 에이스가 나올수록 둘 다 A 페어가 되지만 키커에서 지고, Q가 나와도 AK 쪽이 투페어로 앞선다. 도미넌스 핸드는 에퀴티가 크게 깎이므로 콜할 때 조심해야 한다.",
            example = "K9s vs AKo (상대), 보드에 K가 나오면 상대가 K 페어+A 키커로 이긴다.",
            aliases = listOf("도미넌스", "Domination", "Dominated", "휩쓸림")
        ),

        // ---------------------------------------------------------------- BOARD / STREET
        GlossaryEntry(
            id = "streets",
            term = "Streets",
            koreanName = "스트릿 (라운드)",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "게임이 진행되는 단계. 프리플랍 → 플랍 → 턴 → 리버 순으로, 총 다섯 구간을 스트릿이라 부른다.",
            detail = "각 스트릿이 끝날 때마다 베팅 라운드가 닫히고 새 보드 카드가 공개된다. 턴과 리버를 각각 Fourth Street, Fifth Street라고도 부른다.",
            example = "'턴에 벳했다'는 것은 보드가 4장 공개된 상태에서 베팅했다는 뜻이다.",
            aliases = listOf("스트릿", "Street", "라운드", "베팅 라운드"),
            relatedIds = listOf("flop", "turn", "river", "preflop")
        ),
        GlossaryEntry(
            id = "preflop",
            term = "Pre-flop",
            koreanName = "프리플랍",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "보드가 공개되기 전, 홀카드만으로 베팅하는 첫 구간.",
            detail = "이 앱의 GTO 탭 13×13 매트릭스 전체가 프리플랍 의사결정이다. 프리플랍에서 이미 잃을 레인지/콜/폴드를 정확히 나누면 이후 스트릿이 훨씬 쉬워진다.",
            example = "UTG에서 72o를 폴드하는 것이 프리플랍의 기본적인 첫 결정이다.",
            aliases = listOf("프리플랍", "Pre-flop", "Preflop"),
            relatedIds = listOf("streets", "flop", "rfi")
        ),
        GlossaryEntry(
            id = "flop",
            term = "Flop",
            koreanName = "플랍",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "보드 3장이 한꺼번에 공개되는 두 번째 스트릿.",
            detail = "플랍에서 텍스처(texture): 레인이 얼마나 웻(wet)한가, 투톤인지, 페어가 있는지를 읽어야 한다. 건조한 보드(dry board)에서는 강자 위주의 작은 벳, 웻 보드에서는 밸류와 드로우를 함께 섞는다.",
            example = "7♦ 2♣ 4♠ 같은 건조한 플랍에서는 오버페어의 작은 벳이, J♥ T♥ 8♠ 같은 웻 플랍에서는 더 신중한 접근이 필요하다.",
            aliases = listOf("플랍", "Flop"),
            relatedIds = listOf("turn", "river", "board-texture", "c-bet")
        ),
        GlossaryEntry(
            id = "board-texture",
            term = "Board Texture",
            koreanName = "보드 텍스처",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "보드의 성격. 건조한지(dry) 젖었는지(wet), 무늬가 겹치는지, 페어가 있는지 등으로 보드를 읽는 관점.",
            detail = "텍스처는 누가 더 강하게 벳할 수 있는지를 결정한다. 예: 레인즈드 팟에서는 건조한 보드가 프레플랍 어그레서에게 유리하고, 웻한 보드는 콜러의 레인지가 강해지는 경향이 있다.",
            example = "A♠ 7♦ 2♣ (건조)에서는 에이스 레인지가 강하고, 9♥ 8♥ 7♣ (웻)에서는 스트레이트/플러시 드로우가 많아진다.",
            aliases = listOf("보드 텍스처", "Texture", "Board Texture", "젖은 보드", "마른 보드")
        ),
        GlossaryEntry(
            id = "turn",
            term = "Turn",
            koreanName = "턴",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "플랍 뒤 보드 4번째 카드가 공개되는 구간. Fourth Street라고도 한다.",
            detail = "턴은 남은 아웃이 반으로 줄어드는 지점이다. 플랍에서 2·4 규칙 ×4였던 드로우가 턴부터는 ×2로 계산해야 한다. 오버카드가 강해지고 쇼다운 밸류의 의미가 커진다.",
            example = "플랍 9 아웃 플러시 드로우는 턴에 여전히 9 아웃이지만, 리버까지의 확률은 ×4가 아니라 ×2로 본다.",
            aliases = listOf("턴", "Turn", "Fourth Street"),
            relatedIds = listOf("river", "outs", "flop")
        ),
        GlossaryEntry(
            id = "river",
            term = "River",
            koreanName = "리버",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "보드 5번째이자 마지막 카드가 공개되는 구간. 이 스트릿의 베팅이 끝나면 쇼다운으로 간다.",
            detail = "리버는 더 이상 보드가 보완되지 않으므로, 상대의 전체 레인지를 놓고 블러프/콜 비율을 정확히 세는 구간이다. 이 앱의 '리버 솔버' 탭이 바로 이 구간을 CFR+로 계산한다.",
            example = "리버에서 팟의 75%를 벳하면, 상대는 MDF 기준 최소 약 57% 레인지를 방어해야 손해가 없다.",
            aliases = listOf("리버", "River", "Fifth Street"),
            relatedIds = listOf("turn", "showdown", "mdf", "river-solver")
        ),
        GlossaryEntry(
            id = "c-bet",
            term = "Continuation Bet",
            abbreviation = "C-Bet",
            koreanName = "씨벳 (콘티뉴에이션 벳)",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "프리플랍 마지막 어그레서(레이저)가 플랍에서 계속해서 벳하는 것.",
            detail = "씨벳은 프리플랍 주도권을 포스트플랍으로 이어가는 기술이다. 밸류 레인지뿐 아니라 블러프를 함께 섞어, 상대가 콜할 때마다 나중에 큰 팟을 만들며 계속 압박할 수 있다.",
            example = "BTN이 오픈 레이즈하고 플랍 A♦ 7♣ 2♠가 나오면, BTN이 계속 벳하는 것이 씨벳이다.",
            aliases = listOf("씨벳", "C-Bet", "Continuation Bet", "컨티뉴에이션벳"),
            relatedIds = listOf("barrel", "open-raise", "semi-bluff")
        ),
        GlossaryEntry(
            id = "barrel",
            term = "Barrel",
            koreanName = "배럴 (더블/트리플 배럴)",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "씨벳 이후 턴에도 벳하는 '더블 배럴', 리버까지 벳하면 '트리플 배럴'.",
            detail = "배럴은 상대의 콜링 레인지를 계속 좁혀 가는 압박이다. 보드가 강해질수록 밸류 비율을 높이고, 무서울 때만 블러프를 섞는 식으로 설계한다. 무작정 세 번 벳하는 것은 흔한 실수다.",
            example = "플랍 씨벳 → 턴 배럴 → 리버 블러프까지 이어지는 연속 벳이 트리플 배럴이다.",
            aliases = listOf("배럴", "Barrel", "더블 배럴", "트리플 배럴"),
            relatedIds = listOf("c-bet", "semi-bluff")
        ),
        GlossaryEntry(
            id = "semi-bluff",
            term = "Semi-bluff",
            koreanName = "세미블러프",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "지금은 지고 있지만 좋아질 가능성이 있는 드로우 핸드로 벳/레이즈하는 것.",
            detail = "세미블러프는 두 가지로 이긴다: 상대가 폴드하거나, 다음 스트릿에서 핸드가 완성되는 경우다. 플러시/스트레이트 드로우가 대표적이다.",
            example = "턴에서 플러시 드로우로 레이지하면, 상대가 폴드할 수도 있고 리버에 완성되어 이길 수도 있다.",
            aliases = listOf("세미블러프", "Semi-bluff", "드로우 벳"),
            relatedIds = listOf("draw", "barrel", "bluff")
        ),
        GlossaryEntry(
            id = "bluff",
            term = "Bluff",
            koreanName = "블러프",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "지금의 핸드로는 이기지 못하지만, 강한 핸드인 것처럼 벳/레이즈해 상대를 폴드하게 만드는 플레이.",
            detail = "블러프는 상대의 폴드 능력(콜할 만한 핸드가 없을 때)과 내 벳의 스토리를 근거로 한다. 무턱대고 벳하는 것이 아니라, 밸류 레인지와 비율을 맞춰 설계한다.",
            example = "리버에서 내 핸드가 하이카드뿐이지만 보드 텍스처상 내가 강해 보이는 구간에서만 블러프를 넣는다.",
            aliases = listOf("블러프", "Bluff", "뻥카"),
            relatedIds = listOf("semi-bluff", "value-bet", "mdf")
        ),
        GlossaryEntry(
            id = "value-bet",
            term = "Value Bet",
            koreanName = "밸류 벳",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "지금 이기고 있다고 판단되는 핸드로, 상대의 콜을 유도하기 위해 벳하는 것.",
            detail = "밸류 벳의 목적은 팟을 키우는 것이다. 너무 크게 벳하면 약한 핸드가 폴드해 밸류를 잃고, 너무 작으면 최대 가치를 뽑지 못한다. 상대의 콜 레인지를 예상해 사이즈를 정한다.",
            example = "스트레이트가 완성됐을 때, 상대가 콜할 수 있는 투페어/세트 범위를 보고 팟의 75%를 벳한다.",
            aliases = listOf("밸류 벳", "Value Bet", "밸류 베팅"),
            relatedIds = listOf("bluff", "semi-bluff")
        ),
        GlossaryEntry(
            id = "float",
            term = "Float",
            koreanName = "플로팅",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "IP에서 씨벳을 콜한 뒤 바로 레이즈하지 않고, 다음 스트릿에서 주도권을 잡겠다는 콜.",
            detail = "플로팅은 '다음 스트릿에서 블러프를 이어갈 계획으로 콜한다'는 뜻이다. 쇼다운 밸류가 있는 미들 페어나 백도어 드로우로 주로 플로팅한다. OOP에서는 잘 쓰지 않는다.",
            example = "BTN이 씨벳한 플랍에서 HJ가 미들 페어로 콜하고, 턴에 상대가 체크하면 그때 블러프를 노린다.",
            aliases = listOf("플로팅", "Float", "플로트"),
            relatedIds = listOf("c-bet", "position")
        ),
        GlossaryEntry(
            id = "donk-bet",
            term = "Donk Bet",
            koreanName = "동크 벳",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "포스트플랍에서 OOP인 선수가, 프리플랍 어그레서(IP)의 차례가 오기 전에 먼저 벳하는 것.",
            detail = "이름과 달리 동크 벳은 실수가 아니다. 특정 보드 텍스처에서 OOP 레인지가 더 강할 때(예: 상대 레이즈 팟, 웻한 보드) 주도적으로 벳하는 솔버 플레이가 존재한다.",
            example = "BB가 콜한 플랍 J♥ T♥ 8♠에서 BB가 먼저 동크 벳하는 식이다.",
            aliases = listOf("동크 벳", "Donk Bet", "리드 벳"),
            relatedIds = listOf("probe-bet", "c-bet")
        ),
        GlossaryEntry(
            id = "probe-bet",
            term = "Probe Bet",
            koreanName = "프로브 벳",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "플랍에서 IP가 체크하거나 상대가 패스한 뒤, 턴에 먼저 벳해 상대 레인지를 테스트하는 것.",
            detail = "프로브 벳은 약한 쇼다운 밸류 핸드나 블러프를 섞어, 상대가 턴에서 체크한 구간을 공략한다. 플로팅과 짝을 이뤄 턴 주도권을 설계할 때 쓴다.",
            example = "플럽 체크-체크 이후 턴에 IP가 프로브 벳하면, 상대 콜 레인지의 약한 핸드들이 폴드한다.",
            aliases = listOf("프로브 벳", "Probe Bet"),
            relatedIds = listOf("float", "donk-bet")
        ),
        GlossaryEntry(
            id = "check-raise",
            term = "Check-raise",
            koreanName = "체크-레이즈",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "체크한 뒤 상대의 벳에 레이즈하는 액션. 밸류 트랩과 블러프 양쪽 모두로 쓸 수 있다.",
            detail = "체크-레이즈는 상대에게 강한 인상을 주지만, 이후 스트릿 주도권을 잃기 쉬워 레인지 설계가 중요하다. 프리플랍 BB의 체크-3벳도 체크-레이즈의 한 형태다.",
            example = "플랍에서 체크했다가 상대 씨벳에 레이즈하면, 강한 핸드와 세미블러프 드로우를 함께 섞을 수 있다.",
            aliases = listOf("체크-레이즈", "Check-raise", "체크레이즈"),
            relatedIds = listOf("check", "semi-bluff")
        ),
        GlossaryEntry(
            id = "draw",
            term = "Draw",
            koreanName = "드로우",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "지금은 완성되지 않았지만, 다음 카드로 강해질 수 있는 미완성 핸드.",
            detail = "대표적 드로우: 플러시 드로우(같은 무늬 4장, 아웃 9개), 오픈엔디드 스트레이트 드로우(OESD, 양쪽 아웃 8개), 거트샷(안쪽 아웃 4개). 드로우는 콜/세미블러프/플로팅의 근거가 된다.",
            example = "보드 J♥ 9♥ 4♣, 내 카드 A♥ K♥라면 하트 리버/턴 한 장으로 플러시가 완성되는 플러시 드로우다.",
            aliases = listOf("드로우", "Draw", "플러시 드로우", "스트레이트 드로우", "OESD", "거트샷"),
            relatedIds = listOf("outs", "semi-bluff", "backdoor")
        ),
        GlossaryEntry(
            id = "backdoor",
            term = "Backdoor",
            koreanName = "백도어",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "턴과 리버 두 장이 모두 맞아야 완성되는 드로우. 턴에 한 장만 맞으면 '백도어' 확률이 실현되지 않는다.",
            detail = "백도어 플러시/스트레이트는 플랍에서 콜할 근거가 약하지만, 턴에 백도어가 되면 리버 배럴 블러프의 근거가 된다. 플로팅의 이유 중 하나다.",
            example = "플랍에 하트 2장이 있는 상황에서 하트 턴이 떨어지면, 상대가 체크할 때 리버 블러프를 계획할 수 있다.",
            aliases = listOf("백도어", "Backdoor", "백도어 드로우"),
            relatedIds = listOf("draw", "float")
        ),
        GlossaryEntry(
            id = "overpair",
            term = "Overpair",
            koreanName = "오버페어",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "보드에서 가장 높은 랭크보다 높은 포켓 페어. 예: 보드 K♦ 9♣ 4♠에서 AA.",
            detail = "오버페어는 플랍에서는 매우 강하지만, 턴/리버에 오버카드가 쌓이면 가치가 떨어진다. '언더페어(underpair)'는 보드의 높은 카드보다 낮은 포켓 페어를 뜻한다.",
            example = "99 포켓으로 K♦ 9♣ 4♠ 플랍에서 나는 세트이고, KK 포켓은 오버페어가 된다.",
            aliases = listOf("오버페어", "Overpair", "오버카드 페어"),
            relatedIds = listOf("pocket-pair", "set")
        ),
        GlossaryEntry(
            id = "nut",
            term = "The Nuts",
            koreanName = "넛 (최강 핸드)",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "현재 보드에서 만들 수 있는 가장 강한 핸드. 이길 수 있는 최대 핸드를 가리킨다.",
            detail = "넛은 보드 구성에 따라 바뀐다. 보드에 플러시가 완성돼 있으면 포켓 페어로는 넛이 아니고, 가장 높은 플러시를 가진 핸드가 넛이 된다. '너츠'라고도 한다.",
            example = "보드 A♠ K♠ Q♠ J♠에 T♠를 가진 선수는 로열 플러시로 넛이다.",
            aliases = listOf("넛", "Nuts", "The Nuts", "너츠", "최강 핸드"),
            relatedIds = listOf("hand-rankings", "made-hand")
        ),

        // ---------------------------------------------------------------- MATH / GTO
        GlossaryEntry(
            id = "made-hand",
            term = "Made Hand",
            koreanName = "메이드 핸드",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "지금 바로 쇼다운해도 완성된 핸드(페어 이상). 드로우와 대비되는 개념이다.",
            detail = "메이드 핸드는 현재 가치로 승부하는 핸드고, 드로우는 미래 가치로 승부하는 핸드다. 포스트플랍 의사결정에서 이 구분이 콜/벳 선택의 출발점이 된다.",
            example = "보드 Ks Qd 7c에서 K를 가진 핸드는 K 페어의 메이드 핸드이고, J♠ T♠는 스트레이트 드로우다.",
            aliases = listOf("메이드 핸드", "Made Hand", "완성 핸드"),
            relatedIds = listOf("draw", "showdown-value")
        ),
        GlossaryEntry(
            id = "equity",
            term = "Equity",
            koreanName = "에퀴티 (승률·지분)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "쇼다운까지 갔을 때 팟에서 내 지분. 보통 승률(%)로 표현한다.",
            detail = "에퀴티는 무승부까지 지분을 나눈 값이다. 예: AA vs KK 프리플랍 올인은 대략 AA 82% : KK 18% 에퀴티다. 이 앱의 '승률 시뮬' 탭이 몬테카를로로 이 지분을 계산한다.",
            example = "팟이 100이고 내 에퀴티가 60%라면, 이 팟의 내 몫은 기대값 기준으로 60이다.",
            aliases = listOf("에퀴티", "Equity", "승률", "핸드 에퀴티"),
            relatedIds = listOf("expected-value", "pot-odds", "simulator")
        ),
        GlossaryEntry(
            id = "simulator",
            term = "Monte Carlo",
            koreanName = "몬테카를로 시뮬레이션",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "무작위 시뮬레이션을 반복해 에퀴티를 추정하는 방법. 보드 카드가 아직 정해지지 않았다면 나머지를 무작위로 돌려 승률을 근사한다.",
            detail = "이 앱의 승률 시뮬 탭은 기본값으로 500,000회 트라이얼을 돌려 오차를 줄이고, 네이티브 C++이 없을 때는 JVM 폴백으로 같은 계산을 수행한다(데스크탑 QA에서도 동일하게 동작).",
            example = "AsKd vs QQ+ 레인지를 50만 번 시뮬하면 AK 쪽 에퀴티가 대략 35~40% 부근으로 수렴한다.",
            aliases = listOf("몬테카를로", "Monte Carlo", "시뮬레이션", "승률 시뮬"),
            relatedIds = listOf("equity", "outs")
        ),
        GlossaryEntry(
            id = "pot-odds",
            term = "Pot Odds",
            koreanName = "팟 오즈",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "콜에 필요한 금액 대비, 콜해서 얻을 수 있는 팟의 비율. 내 에퀴티가 이 비율보다 높으면 콜이 EV상 유리하다.",
            detail = "공식: 필요한 에퀴티 = 콜 금액 / (팟 + 상대 벳 + 내 콜). 예: 팟 100, 상대 벳 50 → 콜 50이 필요하므로 필요 에퀴티는 50/(100+50+50)=25%다. 내 드로우 확률이 25%보다 높으면 콜한다.",
            example = "팟 90에 상대가 30 벳 → 필요 에퀴티 30/(90+30+30)=20%. 9 아웃 드로우는 턴에서 약 19%이므로 콜/폴드가 경계에 있다.",
            aliases = listOf("팟 오즈", "Pot Odds", "콜 비율"),
            relatedIds = listOf("equity", "outs", "mdf")
        ),
        GlossaryEntry(
            id = "outs",
            term = "Outs (Rule of 2 and 4)",
            koreanName = "아웃츠 (2·4의 규칙)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "드로우를 완성시키는 카드의 개수(아웃). 플랍에서는 아웃×4, 턴에서는 아웃×2로 승률(%)을 대략 계산한다.",
            detail = "플러시 드로우 9아웃은 플랍에서 약 36%, 턴에서 약 18% 완성된다. 이는 두 장/한 장 남은 카드에 대한 근사로, 팟 오즈와 비교해 콜 여부를 빠르게 판단할 때 쓴다.",
            example = "오픈엔디드 스트레이트 드로우(8아웃)의 플랍 승률은 약 32%라서, 필요 에퀴티 25%인 팟에서는 콜이 유리하다.",
            aliases = listOf("아웃츠", "Outs", "2·4 룰", "Rule of 2 and 4", "아웃"),
            relatedIds = listOf("draw", "pot-odds", "equity")
        ),
        GlossaryEntry(
            id = "expected-value",
            term = "Expected Value",
            abbreviation = "EV",
            koreanName = "기대값 (EV)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "각 선택이 장기 평균적으로 얼마를 벌거나 잃는지를 나타낸 값. EV가 양(+)인 선택을 반복하면 결국 이득이 된다.",
            detail = "EV = (이길 확률 × 이기는 금액) − (질 확률 × 잃는 금액). GTO와 솔버의 모든 액션은 결국 EV를 최대화/균형화하는 선택들로 표현된다.",
            example = "60% 확률로 100을 이기고 40% 확률로 50을 잃는 콜의 EV는 0.6×100 − 0.4×50 = +40 이다.",
            aliases = listOf("EV", "기대값", "Expected Value", "기댓값"),
            relatedIds = listOf("equity", "pot-odds", "gto")
        ),
        GlossaryEntry(
            id = "mdf",
            term = "Minimum Defense Frequency",
            abbreviation = "MDF",
            koreanName = "MDF (최소 방어 빈도)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "상대의 벳에 대해 최소한 이 비율만큼은 콜을 유지해야 블러프에 의해 무력화되지 않는 빈도.",
            detail = "공식: MDF = 팟 / (팟 + 상대 벳). 예: 팟 100에 상대가 100 벳 → MDF 50%, 즉 레인지의 절반 이상을 콜해야 한다. 이보다 적게 방어하면 상대는 어떤 핸드로든 자동블러프로 이익을 낸다.",
            example = "팟 100, 상대 벳 75 → MDF ≈ 57%. 콜 레인지 하단부 약한 핸드까지 포함해 57%를 지켜야 한다.",
            aliases = listOf("MDF", "최소 방어 빈도", "Minimum Defense Frequency", "디펜스 빈도"),
            relatedIds = listOf("pot-odds", "bluff", "river-solver")
        ),
        GlossaryEntry(
            id = "spr",
            term = "Stack-to-Pot Ratio",
            abbreviation = "SPR",
            koreanName = "SPR (스택 팟 비율)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "유효 스택을 현재 팟으로 나눈 값. 스택이 팟 대비 얼마나 깊은지를 나타낸다.",
            detail = "SPR가 낮으면(예: 3 이하) 강한 핸드로 커밋하기 쉽고, SPR가 높으면(10 이상) 함대 핸드(셋, 투페어, 스트레이트) 중심으로 천천히 플레이한다. 프리플랍 스팟의 스택 깊이(25BB 등)도 SPR에 영향을 준다.",
            example = "유효 스택 200, 팟 40이면 SPR=5. 플랍 이후 큰 팟을 만들기 전에 핸드 강도를 더 꼼꼼히 봐야 한다.",
            aliases = listOf("SPR", "스택 팟 비율", "Stack-to-Pot Ratio"),
            relatedIds = listOf("effective-stack", "pot", "four-bet")
        ),
        GlossaryEntry(
            id = "effective-stack",
            term = "Effective Stack",
            koreanName = "유효 스택",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "두 플레이어 스택 중 더 작은 쪽. 실제로 대결 가능한 최대 금액을 결정한다.",
            detail = "내 스택이 200이고 상대가 50이라면 유효 스택은 50이다. 에퀴티, 올인 EV, SPR는 모두 유효 스택 기준으로 계산해야 정확하다.",
            example = "100BB 대 30BB 대결에서는 유효 스택 30BB로 프리플랍 레인지를 읽어야 한다.",
            aliases = listOf("유효 스택", "Effective Stack"),
            relatedIds = listOf("spr", "all-in")
        ),
        GlossaryEntry(
            id = "gto",
            term = "GTO",
            abbreviation = "GTO",
            koreanName = "GTO (게임이론 최적 전략)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "Game Theory Optimal. 상대가 어떻게 대응하든 손해 보지 않는 균형 전략. 블러프와 밸류의 비율을 맞춰 무력화 불가능한 상태를 만든다.",
            detail = "GTO는 '항상 따라야 하는 정답'이 아니라, 상대가 내 전략을 어떻게 맞써도 기대값을 잃지 않는 최소 보장 전략이다. 이 앱의 레인지와 CFR+ 솔버 결과는 이 균형 해법을 근사한다.",
            example = "리버에서 밸류와 블러프를 일정 비율로 믹스하면, 상대가 콜을 많이 해도 덜 해도 나는 설계된 EV를 유지한다.",
            aliases = listOf("GTO", "Game Theory Optimal", "게임이론", "균형 전략"),
            relatedIds = listOf("solver", "mixed-strategy", "mdf")
        ),
        GlossaryEntry(
            id = "solver",
            term = "Solver",
            koreanName = "솔버 (CFR+ 계산기)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "특정 스팟에서 GTO 균형 해를 계산하는 프로그램. 반복 시뮬레이션(CFR+)으로 각 핸드의 벳/콜/폴드 빈도를 구한다.",
            detail = "이 앱의 '리버 솔버' 탭은 보드 5장과 양쪽 레인지를 입력받아 CFR+ 근사 해를 구한다. 솔버 결과는 '항상 이렇게 해라'가 아니라, 균형에 가까운 빈도와 EV를 보여주는 참고값으로 쓴다.",
            example = "보드 Ks Qd 7c 4h 2s, 팟 18에 OOP가 75% 벳할 때의 솔버 해가 이 앱 리버 탭의 기본 출력이다.",
            aliases = listOf("솔버", "Solver", "CFR+", "CFR")
        ),
        GlossaryEntry(
            id = "river-solver",
            term = "River Solver",
            koreanName = "리버 솔버",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "리버 스팟 전용 솔버. 보드 5장이 고정된 상태에서 두 레인지의 벳/콜/폴드 빈도와 EV를 계산한다.",
            detail = "리버는 카드가 더 이상 열리지 않으므로 게임이 고정합(constant-sum)에 가깝다. OOP 레인지 EV + IP 레인지 EV = 팟 크기가 되어야 하며, 이는 솔버 정합성 검증에도 쓰인다.",
            example = "팟 18인 리버 스팟에서 양쪽 레인지 EV 합이 18에 가까우면 계산이 정합하다.",
            aliases = listOf("리버 솔버", "River Solver", "리버 계산기"),
            relatedIds = listOf("solver", "river", "mdf")
        ),
        GlossaryEntry(
            id = "mixed-strategy",
            term = "Mixed Strategy",
            koreanName = "혼합 전략 (믹스)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "같은 핸드로 때로는 벳하고 때로는 체크하는 등, 확률적으로 액션을 분배하는 전략.",
            detail = "이 앱 매트릭스 셀의 분할 색상이나 솔버 빈도가 바로 믹스다. 예를 들어 AKs를 70% 레이즈·30% 콜로 나누면 상대가 내 핸드를 특정하기 어렵고 EV도 균형을 이룬다.",
            example = "QQ를 3벳 스팟에서 60% 3벳·40% 콜로 나누는 것이 혼합 전략이다.",
            aliases = listOf("혼합 전략", "Mixed Strategy", "믹스", "빈도 전략"),
            relatedIds = listOf("gto", "solver", "range")
        ),
        GlossaryEntry(
            id = "blockers",
            term = "Blockers",
            koreanName = "블로커",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "내 카드가 상대의 강한 핸드(또는 약한 콜링 핸드)의 콤보 수를 줄이는 효과. 블러프와 콜의 근거가 된다.",
            detail = "예: 보드에 A가 있을 때 내가 A를 들고 있으면 상대의 A 콤보가 줄어 블러프가 성공하기 쉽다. 반대로 상대가 콜할 핸드를 막고 있으면 블러프 캐치 확률이 내려간다.",
            example = "리버 블러프에서 상대의 콜링 레인지를 대표하는 A 카드들을 내가 들고 있으면 블러프 성공률이 올라간다.",
            aliases = listOf("블로커", "Blockers", "Blocker", "카드 차단")
        ),
        GlossaryEntry(
            id = "equity-realization",
            term = "Equity Realization",
            koreanName = "에퀴티 리얼라이제이션 (실현율)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "내 에퀴티 중 실제 쇼다운/팟 획득으로 이어지는 비율. 포지션과 플레이 능력에 따라 실현율이 달라진다.",
            detail = "Raw equity가 같아도 OOP에서는 상대가 팟을 포기하게 만들거나 내 드로우를 막아 실현율이 떨어진다. 플로팅과 레이즈는 실현율을 높이는 수단이 된다.",
            example = "같은 55% 에퀴티라도 IP에서는 대부분을 실현하지만, OOP에서는 70%만 실현되는 식이다.",
            aliases = listOf("에퀴티 리얼라이제이션", "Equity Realization", "실현율"),
            relatedIds = listOf("equity", "position", "float")
        ),

        // ---------------------------------------------------------------- COMMON MISTAKES / SLANG
        GlossaryEntry(
            id = "showdown-value",
            term = "Showdown Value",
            koreanName = "쇼다운 밸류",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "베팅 없이 끝까지 가서 이길 수 있는 정도. 약한 페어처럼 쇼다운까지만 이기는 핸드를 가리킨다.",
            detail = "쇼다운 밸류가 있는 핸드는 체크콜로 조용히 이길 수 있지만, 크게 벳하면 더 강한 핸드만 남겨 손해 본다. 반대로 블러프 캐치와 혼동하기 쉬운 개념이다.",
            example = "보드 A Q 7 4 2에서 K 페어(미들 페어)는 쇼다운 밸류가 있어 체크콜이 주로 정답이 된다.",
            aliases = listOf("쇼다운 밸류", "Showdown Value", "쇼다운 가치")
        ),
        GlossaryEntry(
            id = "bluff-catcher",
            term = "Bluff Catcher",
            koreanName = "블러프 캐쳐",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "상대의 블러프만 이길 수 있는 핸드. 리버에서 콜 근거가 되는 약한 쇼다운 핸드를 가리킨다.",
            detail = "블러프 캐쳐는 상대 블러프 구간을 이기지만, 밸류 구간에는 모두 진다. 그래서 팟 오즈와 MDF를 따져 '얼마나 자주' 콜해야 하는지로만 판단해야 한다. 감으로 항상 콜하는 것이 아니다.",
            example = "팟 100에 상대가 리버 50 벳할 때 MDF가 67%라면, 블러프 캐쳐 상위 구간은 콜하고 하위는 폴드한다.",
            aliases = listOf("블러프 캐쳐", "Bluff Catcher", "캐쳐"),
            relatedIds = listOf("showdown-value", "mdf", "bluff")
        ),
        GlossaryEntry(
            id = "tilt",
            term = "Tilt",
            koreanName = "틸트",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "연패·배드비트 등 감정적 동요로 평소보다 나쁜 결정을 반복하는 상태.",
            detail = "틸트는 실력 문제가 아니라 관리 문제다. 스톱로스(예: 일정 손실 시 휴식), 세션 시간 제한, 결과와 무관한 의사결정 복기 같은 규칙이 틸트를 줄인다.",
            example = "연속으로 지고 나서 도미넌스 핸드로 무리하게 콜을 반복하는 것이 틸트의 전형이다.",
            aliases = listOf("틸트", "Tilt", "멘탈 흔들림")
        ),
        GlossaryEntry(
            id = "bad-beat",
            term = "Bad Beat",
            koreanName = "배드비트",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "압도적으로 유리한 상황에서 역전당해 지는 것. 확률상 드물지만 크게 느끼는 패배.",
            detail = "배드비트는 올바른 플레이의 결과가 아니다. 장기 기대값은 맞으므로, 결과만으로 결정을 평가하면 안 된다('resulting' 오류). 핸드 복기는 결과보다 결정 시점의 EV로 judgement해야 한다.",
            example = "AA vs 22, 보드에 2가 두 장 떨어져 포켓 투가 이기는 경우처럼 95:5 에퀴티에서 역전당하는 것이 배드비트다.",
            aliases = listOf("배드비트", "Bad Beat", "역전패")
        ),
        GlossaryEntry(
            id = "cooler",
            term = "Cooler",
            koreanName = "쿨러",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "둘 다 매우 강한 핸드라 피할 수 없이 큰 팟을 잃는 상황. '쿨러 쓴다(cold deck)'고 표현하기도 한다.",
            detail = "쿨러는 플레이 실수와 무관한 구조적 상황이다. AA vs KK, 셋 vs 상위 셋, 플러시 vs 더 높은 플러시 같은 대결이 대표적이다. 쿨러를 막을 방법은 없고, 긴 안목으로 EV를 쌓는 수밖에 없다.",
            example = "내 KK vs 상대 AA가 프리플랍 올인으로 만나면, 양쪽 다 잘 플레이해도 한쪽은 쿨러를 맞는다.",
            aliases = listOf("쿨러", "Cooler", "냉각", "차가운 덱")
        ),
        GlossaryEntry(
            id = "call-station",
            term = "Calling Station",
            koreanName = "콜링 스테이션",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "너무 자주, 너무 약하게 콜만 하는 플레이어 유형에 붙는 슬랭. 밸류 벳에는 취약하지만 블러프에는 잘 폴드하지 않는다.",
            detail = "콜링 스테이션을 상대할 때는 블러프는 줄이고, 이보다 조금 더 두꺼운 밸류(얇은 밸류 포함)를 벳하는 것이 정공법이다. VPIP는 높은데 PFR이 낮은 패턴이 전형이다.",
            example = "리버 블러프를 거두는 대신, 내가 이길 때는 크게 벳해 콜을 유도하는 것이 콜링 스테이션 공략이다.",
            aliases = listOf("콜링 스테이션", "Calling Station", "스테이션", "콜만 하는 사람"),
            relatedIds = listOf("vpip", "pfr", "value-bet", "bluff")
        ),
        GlossaryEntry(
            id = "protection",
            term = "Protection",
            koreanName = "핸드 프로텍션 (보호 벳)",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "내가 이기고 있지만 뒤집힐 아웃이 많은 핸드를 지키기 위해 벳하는 것. 상대 드로우에 값을 물리는 목적이다.",
            detail = "프로텍션은 '더 좋은 핸드가 콜할 수 있게' 만드는 것이 아니라, 약한 드로우가 공짜로 완성되지 못하게 하는 방어 벳이다. 다만 항상 이득은 아니며, 현대 솔버는 밸류와 블러프 비율 설계로 대체 설명한다.",
            example = "탑 페어에 플러시 드로우 보드에서 중간 벳으로 상대 드로우의 팟 오즈를 나쁘게 만든다.",
            aliases = listOf("프로텍션", "Protection", "보호 벳", "디펜딩 벳"),
            relatedIds = listOf("value-bet", "draw", "pot-odds")
        ),

        // ---------------------------------------------------------------- EXPANDED (v2.1 추가)
        GlossaryEntry(
            id = "implied-odds",
            term = "Implied Odds",
            koreanName = "암시적 오즈",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "콜한 뒤 다음 스트릿에서 상대에게서 더 많은 칩을 딸 수 있는 가능성까지 포함해 계산하는 콜의 실제 보상.",
            detail = "팟 오즈는 현재 팟만 보지만 암시적 오즈는 미래 스트릿에서 이길 때 얻을 금액을 더한다. 셋 마이닝이나 드로우 콜에서 셋/플러시를 맞혔을 때 상대 스택 전체를 딸 수 있으면 현재 오즈보다 콜이 유리해질 수 있다.",
            example = "팟 100에 25를 콜해야 하는 셋 드로우 상황에서, 맞히면 상대 스택 300을 딸 수 있다면 암시적 오즈까지 고려한 콜이 정당화된다.",
            aliases = listOf("암시적 오즈", "Implied Odds"),
            relatedIds = listOf("pot-odds", "outs", "equity")
        ),
        GlossaryEntry(
            id = "reverse-implied-odds",
            term = "Reverse Implied Odds",
            koreanName = "역암시적 오즈",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "드로우를 완성해도 상대의 더 강한 핸드에 져서 오히려 더 잃는 상황. 암시적 오즈의 반대다.",
            detail = "낮은 플러시나 스트레이트 드로우는 완성되더라도 상대가 더 높은 플러시/스트레이트를 갖고 있을 수 있다. 역암시적 오즈가 크면 현재 팟 오즈가 맞아 보여도 콜이 손해가 된다.",
            example = "보드 J♥ T♥ 8♠에서 낮은 하트 드로우로 콜했지만 리버 하트가 떨어지자 상대가 더 높은 플러시를 갖고 있는 경우가 역암시적 오즈의 예다.",
            aliases = listOf("역암시적 오즈", "Reverse Implied Odds"),
            relatedIds = listOf("implied-odds", "pot-odds", "draw")
        ),
        GlossaryEntry(
            id = "bet-sizing",
            term = "Bet Sizing",
            koreanName = "벳 사이징",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "상황에 맞게 베팅 금액을 정하는 기술. 같은 핸드라도 사이즈에 따라 상대의 콜/폴드 분포가 달라진다.",
            detail = "솔버는 보통 몇 가지 표준 사이즈(예: 팟의 33%, 75%, 125%)로 상대 레인지를 나눠 생각한다. 사이즈를 레인지 전체에 일관되게 쓰면 상대가 내 핸드를 좁히기 어렵다.",
            example = "오픈 레이즈를 항상 2.5BB로 통일하면 강한 핸드와 블러프를 섞어도 상대가 읽을 수 없다.",
            aliases = listOf("벳 사이징", "Bet Sizing", "베팅 사이즈"),
            relatedIds = listOf("pot", "value-bet", "overbet")
        ),
        GlossaryEntry(
            id = "overbet",
            term = "Overbet",
            koreanName = "오버벳",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "팟보다 큰 금액으로 베팅하는 것. 보통 팟의 125% 이상을 오버벳이라 부른다.",
            detail = "오버벳은 폴드 에퀴티를 극대화해 상대의 중간 강도 레인지를 압박한다. 리버에서 넛 어드밴티지가 있을 때 주로 쓰이며, 상대에게는 콜/폴드라는 어려운 결정을 남긴다.",
            example = "리버에서 내가 만들 수 있는 최고 핸드가 많고 상대 레인지가 약할 때 팟의 150%를 벳하는 것이 대표적이다.",
            aliases = listOf("오버벳", "Overbet", "오버베팅"),
            relatedIds = listOf("bet-sizing", "value-bet", "bluff")
        ),
        GlossaryEntry(
            id = "pot-control",
            term = "Pot Control",
            koreanName = "팟 컨트롤",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "쇼다운 밸류는 있지만 큰 팟을 만들기엔 애매한 핸드로 팟이 커지는 것을 막는 플레이.",
            detail = "체크 백이나 작은 벳으로 팟을 작게 유지하면, 강한 핸드를 가진 상대에게 큰 팟을 지는 일을 막을 수 있다. 미들 페어처럼 이길 수는 있어도 큰 베팅을 콜하기엔 부담스러운 핸드에 쓴다.",
            example = "턴에 미들 페어인 내 핸드로 체크해 팟을 작게 유지하는 것이 팟 컨트롤이다.",
            aliases = listOf("팟 컨트롤", "Pot Control"),
            relatedIds = listOf("showdown-value", "check", "thin-value")
        ),
        GlossaryEntry(
            id = "thin-value",
            term = "Thin Value",
            koreanName = "씬 밸류",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "얇게 따먹는 밸류 벳. 이길 확률은 높지만 상대가 콜하면 대부분 더 강한 핸드일 때만 하는 작은 밸류 벳.",
            detail = "씬 밸류는 상대의 약한 콜링 레인지까지 상대로 삼는 벳이다. 너무 자주 하면 블러프 캐쳐에게 반복해서 지고, 너무 안 하면 수익을 놓친다. 솔버는 밸류 레인지 하단부를 얇게 설계해 균형을 맞춘다.",
            example = "리버에서 탑 페어로 팟의 25%만 벳해 상대의 블러프 캐쳐와 약한 페어를 콜하게 하는 것이 씬 밸류다.",
            aliases = listOf("씬 밸류", "Thin Value", "얇은 밸류"),
            relatedIds = listOf("value-bet", "hero-call", "pot-control")
        ),
        GlossaryEntry(
            id = "hero-call",
            term = "Hero Call",
            koreanName = "히어로 콜",
            category = GlossaryCategory.BOARD_STREET,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "직감과 상대 분석을 근거로, 수학적으로는 애매한 핸드를 큰 금액에 콜해 블러프를 잡는 콜.",
            detail = "히어로 콜은 상대가 블러프를 자주 넣는다는 관찰이 있어야 정당화된다. GTO 기준으로는 콜 빈도에 포함되는 경계 핸드지만, 실전에서는 상대 성향 읽기가 핵심이다.",
            example = "리버 큰 벳에 하이카드 수준의 핸드를 콜해 상대의 지속적인 블러프를 잡는 것이 히어로 콜이다.",
            aliases = listOf("히어로 콜", "Hero Call", "영웅 콜"),
            relatedIds = listOf("bluff-catcher", "thin-value", "pot-odds")
        ),
        GlossaryEntry(
            id = "range-advantage",
            term = "Range Advantage",
            koreanName = "레인지 어드밴티지",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "프리플랍 어그레서처럼 상대보다 전반적으로 강한 레인지를 가진 상태에서 오는 우위.",
            detail = "어그레서는 플랍에서 상대보다 강한 핸드를 더 많이 갖고 있어 더 자주/크게 벳할 수 있다. 반대 개념인 넛 어드밴티지(최고 핸드 보유 비율)와 함께 솔버 사이징의 근거가 된다.",
            example = "BTN 오픈 후 플랍 A K 2가 나오면 BTN 레인지에 AK가 많아 BB보다 레인지 어드밴티지가 있다.",
            aliases = listOf("레인지 어드밴티지", "Range Advantage"),
            relatedIds = listOf("range", "nut-advantage", "solver")
        ),
        GlossaryEntry(
            id = "nut-advantage",
            term = "Nut Advantage",
            koreanName = "넛 어드밴티지",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "보드에서 만들 수 있는 최고 핸드(넛)를 상대보다 많이 갖고 있는 정도의 우위.",
            detail = "넛 어드밴티지가 크면 큰 사이즈 벳이나 오버벳으로 상대를 압박할 수 있고, 작으면 작은 사이즈나 체크로 균형을 맞춘다. 솔버는 이 지표를 보고 사이즈를 고른다.",
            example = "모노톤 보드에서 플러시를 가진 확률이 상대보다 높으면 넛 어드밴티지가 내 쪽에 있다.",
            aliases = listOf("넛 어드밴티지", "Nut Advantage"),
            relatedIds = listOf("nut", "range-advantage", "overbet")
        ),
        GlossaryEntry(
            id = "range-narrowing",
            term = "Range Narrowing",
            koreanName = "레인지 좁히기",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "상대의 액션(콜/레이즈/폴드)을 볼 때마다 상대 레인지를 좁혀나가는 과정.",
            detail = "모든 액션은 정보를 제공한다. 상대가 콜하면 약한 핸드와 강한 드로우가 남고, 레이즈하면 강한 구간이 남는 식이다. 레인지를 좁힐수록 이후 결정의 정확도가 올라간다.",
            example = "상대가 3벳을 하면 그 레인지는 프리미엄과 블러프 일부로 좁혀진다.",
            aliases = listOf("레인지 좁히기", "Range Narrowing"),
            relatedIds = listOf("range", "blockers", "vpip")
        ),
        GlossaryEntry(
            id = "polarized-range",
            term = "Polarized Range",
            koreanName = "폴라라이즈드 레인지",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "강한 밸류 핸드와 블러프만으로 구성된 레인지. 중간 핸드는 거의 없다.",
            detail = "폴라라이즈드 레인지는 큰 벳과 잘 맞는다. 상대는 강한 핸드에는 콜해야 하고 약한 핸드는 폴드해야 하는데, 중간 핸드가 없어 결정을 한쪽으로 몰아넣을 수 있기 때문이다. 4벳 레인지가 대표적이다.",
            example = "4벳 레인지는 AA/KK/AKs와 블러프 일부만 있어 전형적인 폴라라이즈드 레인지다.",
            aliases = listOf("폴라라이즈드 레인지", "Polarized Range", "폴라라이즈"),
            relatedIds = listOf("merged-range", "four-bet", "bluff")
        ),
        GlossaryEntry(
            id = "merged-range",
            term = "Merged Range",
            koreanName = "머지드 레인지",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "강한 핸드부터 중간 핸드까지 끊기지 않고 이어진 레인지.",
            detail = "머지드 레인지는 작은 벳이나 콜 위주 플레이와 잘 맞는다. 중간 핸드도 이길 수 있어 상대가 블러프만 넣기 어렵게 만들고, 스스로도 다양한 핸드로 계속 플레이할 수 있다.",
            example = "BB 방어 레인지는 약한 페어부터 브로드웨이까지 머지드하게 이어지는 경우가 많다.",
            aliases = listOf("머지드 레인지", "Merged Range", "머지드"),
            relatedIds = listOf("polarized-range", "blind-defense", "range")
        ),
        GlossaryEntry(
            id = "equity-denial",
            term = "Equity Denial",
            koreanName = "에퀴티 디나이얼",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "상대 드로우가 공짜로 완성되지 못하게 벳해 상대의 에퀴티 실현을 막는 것.",
            detail = "드로우를 가진 상대에게 무료 카드를 주면 상대 에퀴티가 그대로 실현된다. 벳해서 콜하게 만들거나 폴드하게 하면 상대 에퀴티를 깎을 수 있다. 프로텍션과 비슷한 개념이지만 에퀴티 관점에서 설명한 것이다.",
            example = "플러시 드로우 보드에서 탑 페어로 벳해 상대 드로우의 팟 오즈를 나쁘게 만드는 것이 에퀴티 디나이얼이다.",
            aliases = listOf("에퀴티 디나이얼", "Equity Denial", "에퀴티 거부"),
            relatedIds = listOf("equity", "draw", "protection")
        ),
        GlossaryEntry(
            id = "multiway",
            term = "Multiway Pot",
            koreanName = "멀티웨이 팟",
            category = GlossaryCategory.HAND_RANGE,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "한 팟에 3명 이상이 참여한 상태. 헤즈업과 달리 상대 레인지가 겹쳐 플레이가 달라진다.",
            detail = "멀티웨이에서는 상대가 여럿이라 강한 핸드의 가치는 올라가지만 블러프는 성공하기 어렵다. 셋 마이닝처럼 맞히면 큰 팟을 노리는 플레이와, 위치가 좋을 때의 플로팅이 빛난다.",
            example = "UTG 오픈, HJ 콜, BTN 콜인 멀티웨이 팟에서는 원페어로 큰 팟을 만들기 어렵다.",
            aliases = listOf("멀티웨이", "Multiway", "멀티웨이 팟"),
            relatedIds = listOf("squeeze", "range", "position")
        ),
        GlossaryEntry(
            id = "heads-up",
            term = "Heads-Up",
            koreanName = "헤즈업",
            category = GlossaryCategory.POSITION,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "플레이어 2명으로만 겨루는 대결. 또는 2인만 남은 팟 상황.",
            detail = "헤즈업에서는 블라인드 구조와 포지션 개념이 달라져 거의 모든 핸드가 플레이 대상이 된다. 버튼이 블라인드를 번갈아 내며, 포스트플랍에는 BTN이 IP, BB가 OOP가 된다.",
            example = "토너먼트가 2인만 남으면 모든 핸드가 넓게 플레이되는 헤즈업 단계가 된다.",
            aliases = listOf("헤즈업", "Heads-Up", "HU"),
            relatedIds = listOf("position", "button", "blind")
        ),
        GlossaryEntry(
            id = "icm",
            term = "ICM",
            abbreviation = "ICM",
            koreanName = "ICM (독립 칩 모델)",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.ADVANCED,
            shortDefinition = "토너먼트에서 칩의 가치가 페이아웃 구조에 따라 달라지는 것을 모델링한 계산. 칩 EV와 실제 돈 EV를 구분한다.",
            detail = "토너먼트 후반에는 칩 1장이 실제 상금으로 환산되는 비율이 계속 바뀐다. 그래서 파이널 테이블에서는 약간 유리한 올인도 버블 압력(ICM pressure) 때문에 EV가 음수가 될 수 있다.",
            example = "버블에서 큰 스택에게는 콜이 쉬워도, 탈락하면 상금 없이 끝나는 중간 스택에게는 같은 콜이 ICM상 손해일 수 있다.",
            aliases = listOf("ICM", "Independent Chip Model", "아이씨엠"),
            relatedIds = listOf("bubble", "expected-value", "equity")
        ),
        GlossaryEntry(
            id = "bubble",
            term = "Bubble",
            koreanName = "버블",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "토너먼트에서 상금 지급 인원 직전의 단계. 버블이 터지면 남은 전원에게 상금이 보장된다.",
            detail = "버블에서는 탈락 비용이 커져 타이트하게 플레이하게 되고, 큰 스택은 이를 이용해 압박한다. ICM이 가장 중요해지는 구간이다.",
            example = "상금 100명에 101명이 남은 상황에서도 칩 리더는 약한 핸드로도 프리플랍 압박을 걸 수 있다.",
            aliases = listOf("버블", "Bubble"),
            relatedIds = listOf("icm", "all-in", "effective-stack")
        ),
        GlossaryEntry(
            id = "variance",
            term = "Variance",
            koreanName = "분산",
            category = GlossaryCategory.MATH_GTO,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "실력과 무관하게 결과가 얼마나 크게 흔들리는지 나타내는 변동성.",
            detail = "기대값이 양수라도 단기 결과는 분산 때문에 크게 오르내린다. 분산이 큰 게임일수록 긴 샘플에서 평균으로 수렴하므로, 짧은 결과만으로 실력을 판단하면 안 된다.",
            example = "올인을 자주 거는 토너먼트는 캐시게임보다 분산이 커서 연패가 길게 이어질 수 있다.",
            aliases = listOf("분산", "Variance", "변동성"),
            relatedIds = listOf("expected-value", "downswing", "bankroll")
        ),
        GlossaryEntry(
            id = "bankroll",
            term = "Bankroll Management",
            koreanName = "뱅크롤 관리",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "플레이 자금(뱅크롤)을 스테이크에 맞게 나누고 지키는 자금 관리 기술.",
            detail = "뱅크롤이 스테이크 대비 적으면 실력과 무관하게 파산할 수 있다. 보통 바이인 최소 20~30개 이상을 권장하며, 분산이 큰 토너먼트는 더 많이 잡는다.",
            example = "뱅크롤 200만원으로 10만원 바이인 게임만 하면 분산을 버티기 어렵다.",
            aliases = listOf("뱅크롤", "Bankroll", "뱅크롤 관리"),
            relatedIds = listOf("variance", "tilt", "downswing")
        ),
        GlossaryEntry(
            id = "downswing",
            term = "Downswing",
            koreanName = "다운스윙",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "기대와 달리 결과가 계속 나쁘게 이어지는 하락 구간.",
            detail = "다운스윙은 실력 하락이 아니라 분산의 결과인 경우가 많다. 이 시기에는 스테이크를 낮추고 복기 빈도를 높이는 것이 정석이며, 감정적으로 따라 치면 틸트로 이어진다.",
            example = "올인 EV가 계속 불운하게 나오며 10바이인을 잃는 구간이 다운스윙이다.",
            aliases = listOf("다운스윙", "Downswing", "슬럼프"),
            relatedIds = listOf("variance", "tilt", "bankroll")
        ),
        GlossaryEntry(
            id = "regular",
            term = "Regular (Reg)",
            koreanName = "레귤러",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "같은 게임에 자주 등장하는 실력 있는 단골 플레이어에 대한 호칭.",
            detail = "레귤러끼리의 대결은 밸런스와 상대 읽기가 중요하다. 서로의 레인지를 좁혀가며 플레이하므로 피쉬에 비해 기대값을 벌기 어렵다.",
            example = "고스테이크 테이블의 레귤러들은 서로의 3벳 빈도와 블러프 빈도를 익히고 있다.",
            aliases = listOf("레귤러", "Regular", "Reg"),
            relatedIds = listOf("fish", "nit", "vpip")
        ),
        GlossaryEntry(
            id = "fish",
            term = "Fish",
            koreanName = "피쉬",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.BEGINNER,
            shortDefinition = "실력이 부족해 상대에게 기대값을 쉽게 내주는 플레이어에 대한 슬랭.",
            detail = "피쉬는 레인지를 넓게 플레이하고 콜을 많이 하며, 큰 실수를 반복한다. 피쉬를 상대로는 블러프를 줄이고 두꺼운 밸류를 반복하는 것(약한 상대 공략)이 수익의 핵심이다.",
            example = "아무 핸드나 콜하는 콜링 스테이션은 대표적인 피쉬 유형이다.",
            aliases = listOf("피쉬", "Fish"),
            relatedIds = listOf("regular", "call-station", "value-bet")
        ),
        GlossaryEntry(
            id = "nit",
            term = "Nit",
            koreanName = "니트",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "너무 타이트하게만 플레이해 블러프가 거의 없는 플레이어 유형.",
            detail = "니트는 강한 핸드만 플레이하므로 상대 레인지는 좁고 예측 가능하다. 대신 블러프를 넣으면 대부분 폴드해 당장은 이득이지만, 니트끼리 맞붙으면 팟이 작아진다.",
            example = "VPIP 8%인 니트에게 큰 벳을 하면 대부분 폴드한다.",
            aliases = listOf("니트", "Nit"),
            relatedIds = listOf("regular", "fish", "vpip")
        ),
        GlossaryEntry(
            id = "punt",
            term = "Punt",
            koreanName = "푼트",
            category = GlossaryCategory.COMMON_MISTAKES,
            level = GlossaryLevel.INTERMEDIATE,
            shortDefinition = "명백히 손해인 큰 실수 플레이를 저지르는 것. '펀트하다'고 표현한다.",
            detail = "푼트는 EV를 크게 잃는 콜이나 무모한 블러프를 가리킨다. 틸트 상태에서 자주 나오며, 복기할 때 가장 먼저 고쳐야 할 패턴이다.",
            example = "리버에서 읽히지도 않는 에어 핸드로 큰 오버벳 블러프를 하는 것이 푼트다.",
            aliases = listOf("푼트", "Punt", "스피우"),
            relatedIds = listOf("tilt", "variance", "expected-value")
        )
    )

    /** 한국어 원문에 언어별 번역(EN/ZH/JA/VI)을 병합한 최종 목록. */
    val entries: List<GlossaryEntry> = baseEntries.map { entry ->
        entry.copy(translations = GlossaryTranslations.byId[entry.id].orEmpty())
    }

    private val byId: Map<String, GlossaryEntry> = entries.associateBy { it.id }

    fun entry(id: String): GlossaryEntry? = byId[id]

    fun entriesIn(category: GlossaryCategory): List<GlossaryEntry> =
        entries.filter { it.category == category }
}

/**
 * 순수 Kotlin 검색 로직. Android/Desktop/JVM 테스트 공통으로 사용한다.
 *
 * - 공백 토큰 AND 검색 (모든 토큰이 어딘가에 포함되어야 매치)
 * - term / 약어 / 한글명 / alias / 정의 본문 대상
 * - 한글 초성 검색 지원 (예: "ㅍㅇㅈ" → 팟오즈)
 */
object GlossaryRepository {

    private const val CHOSEONG = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ"
    private val CHOSEONG_SET = CHOSEONG.toSet()
    // 키 입력마다 정규식을 새로 컴파일하지 않도록 한 번만 만든다.
    private val WHITESPACE_REGEX = Regex("\\s+")
    private val SEPARATOR_REGEX = Regex("[\\s\\-_]+")

    fun search(query: String, category: GlossaryCategory? = null): List<GlossaryEntry> {
        val tokens = query.lowercase().split(WHITESPACE_REGEX).filter { it.isNotBlank() }
        return GlossaryData.entries
            .filter { category == null || it.category == category }
            .filter { entry -> tokens.all { token -> matchesToken(entry, token) } }
            .sortedWith(compareBy({ it.category.ordinal }, { it.koreanName }, { it.term.lowercase() }))
    }

    fun filter(
        query: String,
        category: GlossaryCategory?,
        favoritesOnly: Boolean,
        favoriteIds: Set<String>
    ): List<GlossaryEntry> {
        val base = search(query, category)
        return if (favoritesOnly) base.filter { it.id in favoriteIds } else base
    }

    /**
     * 검색 인덱스: 항목별 정규화 텍스트와 초성 텍스트를 한 번만 만들어 캐싱한다.
     * 키 입력마다 전 항목의 본문을 다시 정규화하던 비용을 제거했다.
     */
    private data class SearchIndexEntry(val normalizedText: String, val choseongText: String)

    private val searchIndex: Map<String, SearchIndexEntry> by lazy {
        GlossaryData.entries.associate { entry ->
            val fields = listOf(
                entry.term,
                entry.abbreviation,
                entry.koreanName,
                entry.shortDefinition,
                entry.detail,
                entry.example,
                entry.category.label
            ) + entry.aliases + entry.translations.values.flatMap {
                listOf(it.name, it.shortDefinition, it.detail, it.example)
            }
            val choseongFields = listOf(entry.term, entry.koreanName, entry.abbreviation) + entry.aliases
            entry.id to SearchIndexEntry(
                normalizedText = fields.joinToString("") { normalize(it) },
                choseongText = choseongFields.joinToString("") { normalize(toChoseong(it)) }
            )
        }
    }

    internal fun matchesToken(entry: GlossaryEntry, rawToken: String): Boolean {
        val token = normalize(rawToken)
        if (token.isEmpty()) return true
        val index = searchIndex[entry.id]
        if (index != null) {
            if (index.normalizedText.contains(token)) return true
            // 초성(자음)만 입력한 경우: 한글 명칭/용어의 초성 스트링과 비교
            if (token.all { it in CHOSEONG_SET }) {
                return index.choseongText.contains(token)
            }
            return false
        }
        // 인덱스에 없는 항목(테스트용 가짜 항목 등)은 기존 방식대로 직접 비교한다.
        val haystacks = listOf(
            entry.term,
            entry.abbreviation,
            entry.koreanName,
            entry.shortDefinition,
            entry.detail,
            entry.example,
            entry.category.label
        ) + entry.aliases + entry.translations.values.flatMap {
            listOf(it.name, it.shortDefinition, it.detail, it.example)
        }
        if (haystacks.any { normalize(it).contains(token) }) return true
        if (token.all { it in CHOSEONG_SET }) {
            val targets = listOf(entry.term, entry.koreanName, entry.abbreviation) + entry.aliases
            return targets.any { normalize(toChoseong(it)).contains(token) }
        }
        return false
    }

    internal fun normalize(text: String): String =
        text.lowercase().replace(SEPARATOR_REGEX, "")

    internal fun toChoseong(text: String): String = buildString {
        for (ch in text) {
            if (ch in '\uAC00'..'\uD7A3') {
                val choseongIdx = (ch.code - 0xAC00) / 588
                append(CHOSEONG[choseongIdx])
            } else {
                append(ch.lowercaseChar())
            }
        }
    }
}
