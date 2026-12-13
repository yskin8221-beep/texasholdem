package com.holdemgto.app.data

object GlossaryTranslationsZh {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "德州扑克",
            shortDefinition = "每人发2张底牌，所有人共用5张公共牌，是一款用7张牌中最好的5张组合决胜负的游戏。",
            detail = "街道顺序为翻牌前 → 翻牌(3张公共牌) → 转牌(4张公共牌) → 河牌(5张公共牌)。最后由剩余玩家用7张中的最佳五张摊牌(showdown)，或当对手全部弃牌时由你赢得底池。",
            example = "若你的底牌是As Kd，公共牌是Ac 9s 4h 2c 7d，最佳五张就是A对子(A·A·K·9·7)。"
        ),
        "blind" to GlossaryText(
            name = "盲注",
            shortDefinition = "发牌前强制投入的下注，分为小盲注(SB)和大盲注(BB)。",
            detail = "盲注是第一轮下注的基准。例如1/2盲注游戏中，SB强制投入1，BB强制投入2，之后的最低加注为BB的2倍即4以上。",
            example = "1/2游戏中BTN用6开池，SB已经投入1，只需再补5即可跟注。"
        ),
        "ante" to GlossaryText(
            name = "底注",
            shortDefinition = "与盲注分开，所有玩家在翻牌前强制投入的筹码，用于放大底池并迫进行动。",
            detail = "底注局中每个人已投入底池，跟注底池赔率变好，因此通常会以更宽的范围游玩。也有由一人(如BB)代所有人支付的BB底注方式。",
            example = "BB底注2的1/2游戏：BB投入2，底池从1+2+2=5开始。"
        ),
        "pot" to GlossaryText(
            name = "底池",
            shortDefinition = "牌桌中央聚集的筹码总和，赢得该底池是游戏的目标。",
            detail = "底池大小是所有决策的基准。下注尺度、底池赔率、SPR、MDF等本应用的大多数数学术语都是以当前底池为基准计算的。",
            example = "底池100，对手下注50，总底池变为150，跟注需投入50，底池赔率按50/(100+50+50)计算。"
        ),
        "bet" to GlossaryText(
            name = "下注",
            shortDefinition = "在尚无人下注轮次时，率先投入资金的行为。",
            detail = "只有轮到自己且无人下注时才能下注。对手已经下注后，则必须在跟注、加注、弃牌之间做出选择。",
            example = "翻牌时若你先行动，可以下注40(而不是过牌)，对手则用跟注、加注或弃牌应对。"
        ),
        "call" to GlossaryText(
            name = "跟注",
            shortDefinition = "跟对手的下注/加注金额相同投入资金参与底池的行为。",
            detail = "跟注后进入下一街道。但跟注只会放大底池而不会夺得主动权，跟注时应同时考虑底池赔率和自己手牌在翻牌后的可打性。",
            example = "对手下注30，底池为90，只需投入30即可跟注。"
        ),
        "raise" to GlossaryText(
            name = "加注",
            shortDefinition = "以比对手下注/加注更大的金额下注的行为。可夺得主动权并给对手施压。",
            detail = "无限德州中，加注至少为当前总下注额的2倍以上(具体依规则有例外)。当再次轮到你行动时，行动重新开放。",
            example = "对手用10开池，可用至少20进行3bet(再加注)。"
        ),
        "fold" to GlossaryText(
            name = "弃牌",
            shortDefinition = "放弃底池并丢弃手牌的行为，已经投入的筹码无法收回。",
            detail = "弃牌不是失败，而是限制损失的技巧。GTO中将整个范围按加注/跟注/弃牌比例划分，让弱势下限自然弃牌。",
            example = "河牌对手大额下注，而你的手牌仅为诈唬捕手水平时，底池赔率不符时弃牌可能是正确答案。"
        ),
        "check" to GlossaryText(
            name = "过牌(让牌)",
            shortDefinition = "没有需要跟注的金额时，不投入筹码而跳过轮次的行为。",
            detail = "过牌并不是'宣告弃权'。对手下注后必须再次选择跟注/加注/弃牌。过牌后加注这类陷阱也源于此。",
            example = "翻牌时我先过牌，对手下注30时，我再从跟注、加注、弃牌中选择一。"
        ),
        "all-in" to GlossaryText(
            name = "全下",
            shortDefinition = "将所持筹码全部投入底池。唯有对手也全下，胜负才完全确定。",
            detail = "全下可小于对手的筹码，此时分为主池和边池。边池仅由在该段贡献筹码的玩家竞争。",
            example = "你的筹码50而对手全下100，你只能参与上限50的主池，余下部分成为仅由对手之间(不包括你)竞争的单独底池。"
        ),
        "showdown" to GlossaryText(
            name = "摊牌",
            shortDefinition = "河牌下注结束后，剩余玩家公开手牌决出胜者的最终阶段。",
            detail = "走到摊牌后，以最佳五张决出胜负。摊牌价值(showdown value)指不额外下注一直打到摊牌的概率价值，也用来指代像诈唬捕手那样弱势获胜的手牌。",
            example = "河牌双方都过牌则进入摊牌，对子更大的一方赢得底池。"
        ),
        "muck" to GlossaryText(
            name = "弃牌不亮牌(Muck)",
            shortDefinition = "放弃胜负并丢弃手牌。特指在摊牌中确信会输时，不公开手牌就丢弃的行为。",
            detail = "根据规则，即使是赢的手牌若不声明也可能被判负。例如对手先亮牌后，你才有义务亮出自己的牌。",
            example = "对手已公开手牌并确认自己是输家时，可以不亮牌直接弃牌(muck)。"
        ),
        "limp" to GlossaryText(
            name = "平跟(Limp)",
            shortDefinition = "不经开池加注，仅跟入基本盲注金额入池。",
            detail = "在BB免费看牌的过牌不属于平跟。平跟因无主动权入池，在现代GTO中大多避忌，但有在SB跟注或用弱对子参与多人池等特殊情况。",
            example = "所有人弃牌后SB再投入1，仅与BB形成单挑局面，即是典型的SB平跟。"
        ),
        "position" to GlossaryText(
            name = "位置",
            shortDefinition = "下注轮中最后行动一方所拥有的信息优势，分为IP(有位置)和OOP(无位置)。",
            detail = "行动越晚，越能看到对手行动后再做决定，越有利。翻牌前之后各街道，BTN总是最后行动。位置优势会大幅提升同一手牌的价值。",
            example = "BTN对BB单挑时，翻牌后BB先行动，所以BTN为IP，BB为OOP。"
        ),
        "button" to GlossaryText(
            name = "按钮位(庄家)",
            shortDefinition = "庄家按钮位。翻牌前在SB、BB之后行动，翻牌后总是最后行动，是最有利的位置。",
            detail = "BTN可以最宽开池，翻牌后总是最后做决定，整个范围价值最高。右侧的SB在翻牌后变为OOP。",
            example = "所有人弃牌轮到BTN时，可用弱手牌开池加注偷盲。"
        ),
        "small-blind" to GlossaryText(
            name = "小盲注",
            shortDefinition = "按钮正左侧的位置。翻牌前强制投入BB的一半，翻牌后变为OOP。",
            detail = "SB虽然已投入资金，但位置本身不利。因此面对BTN开池时通常比起跟注更多混入3bet，即便跟注也要考虑翻牌后OOP的难度。",
            example = "1/2游戏中SB强制投入1。BTN用6开池时，SB再投入5即可跟注。"
        ),
        "big-blind" to GlossaryText(
            name = "大盲注",
            shortDefinition = "SB左侧的位置。以翻牌前下注单位(1BB)为基准并强制投入。由于已在底池中，防守时额外跟注金额较少。",
            detail = "BB在翻牌前可以'免费过牌'，且面对开池时已投入1BB，跟注底池赔率更好。因此BB防守范围比诸位置更宽。",
            example = "BTN用2.5BB开池时，BB只需再补1.5BB即可跟注。"
        ),
        "utg" to GlossaryText(
            name = "枪口位(UTG)",
            shortDefinition = "BB正左侧、翻牌前最先行动的位置。6人桌属于早期位置(EP)。",
            detail = "UTG身后还有五人，必须最紧开池。在本应用GTO查询标签中，UTG的RFI范围比BTN窄得多。",
            example = "6人桌中UTG的RFI多从约前10~13%的范围开始。"
        ),
        "hijack" to GlossaryText(
            name = "劫持位(HJ)",
            shortDefinition = "按钮左侧两格的位置，属于中位(MP)。CO和BTN尚未行动，需要紧开池。",
            detail = "6人桌中HJ是仅次于UTG需要较强打法的位置。9人桌中与MP1/MP2类似对待。",
            example = "HJ开池后CO进行3bet，HJ多会比跟注更常选择弃牌/4bet。"
        ),
        "cutoff" to GlossaryText(
            name = "关煞位(CO)",
            shortDefinition = "按钮正右侧的位置。是仅次于BTN有利的晚期位置(LP)，可宽开池。",
            detail = "CO身后还有BTN，需比UTG/HJ更谨慎，但仅面对SB/BB时可像BTN一样宽打。偷盲(steal)也主要从这里开始。",
            example = "所有人弃牌轮到CO时，比BTN稍紧、但远比EP宽开池。"
        ),
        "early-middle-late" to GlossaryText(
            name = "早期·中期·晚期位置",
            shortDefinition = "牌桌位置的分组名称。以6人桌为例，UTG=EP，HJ=MP，CO/BTN=LP，SB/BB常归为盲注组。",
            detail = "9人桌细分为EP(UTG、UTG+1、MP1)、MP(MP2等)、MP/HJ、LP(CO、BTN)。记住随着分组后延开池范围变宽，有助于记住各位置范围。",
            example = "即使同一AKo，在EP开池是基本，在LP则3bet比例大幅上升，对应方式随之改变。"
        ),
        "blind-defense" to GlossaryText(
            name = "盲注防守",
            shortDefinition = "在SB/BB位面对对手开池时，以跟注、3bet应对守护盲注的整体打法。",
            detail = "由于已投入盲注，跟注额外成本低，且BB还有免费过牌机会，因此宽防守。但SB因翻牌后OOP这一劣势，设计上3bet占比高于跟注。",
            example = "BTN用2.5BB开池时，BB用约30~40%范围跟注/3bet防守。"
        ),
        "vs-rfi" to GlossaryText(
            name = "对抗RFI",
            shortDefinition = "对手Raise First In(首次开池加注)时的应对场景。分跟注、3bet、弃牌做决策。",
            detail = "本应用的'对抗RFI(防守)'标签正是这一情况。我的位置比对手有利时跟注占比上升，不利时增加3bet或弃牌。",
            example = "面对BTN的开池，BB应对时跟注居多；面对UTG的开池，SB应对时跟注大幅减少。"
        ),
        "hole-cards" to GlossaryText(
            name = "底牌",
            shortDefinition = "每位玩家面朝下混派、不可见的2张个人牌。",
            detail = "底牌对手不可见，与公共牌组合形成最终7张。翻牌前范围按底牌2张的点数和花色关系分类。",
            example = "As Kd是A-K不同花(AKo)底牌。"
        ),
        "hand-rankings" to GlossaryText(
            name = "手牌大小顺位(牌型表)",
            shortDefinition = "扑克手牌强弱顺序。由上至下为皇家同花顺 > 同花顺 > 四条 > 葫芦 > 同花 > 顺子 > 三条 > 两对 > 一对 > 高牌。",
            detail = "德州中，从底牌2张和公共牌5张共7张中选出最好的5张比较。平局仅在最佳五张完全同点时发生，均分底池。",
            example = "公共牌Ks Qd 7c 4h 2s，你的牌Kh 3d，手牌为K一对。"
        ),
        "suited" to GlossaryText(
            name = "同花(结构)",
            shortDefinition = "底牌2张花色相同的组合。记法上加's'。例：AKs、76s。",
            detail = "同花手牌有4种花色组合，共占4个组合。因有同花听牌和同花顺可能，通常比非同花评价更高。",
            example = "As Ks、Ah Kh、Ad Kd、Ac Kc——共4个组合构成AKs。"
        ),
        "offsuit" to GlossaryText(
            name = "非同花",
            shortDefinition = "底牌2张花色不同的组合。记法上加'o'。例：AKo、QJo。",
            detail = "非同花有4×3=12种花色选择，共12个组合。因无同花可能通常评价更弱，强非同花如AKo为例外较强。",
            example = "如As Kd花色不同则为AKo，共12个组合。"
        ),
        "pocket-pair" to GlossaryText(
            name = "口袋对子",
            shortDefinition = "底牌2张点数相同的手牌。例：77、QQ、AA。",
            detail = "口袋对子有6种花色组合(任选4取2)，占6个组合。翻牌有发展成三条(set)的可能，高对子常作为超对强打。",
            example = "77共有7♠7♥、7♦7♣等6个组合，翻牌出现7即成为三条。"
        ),
        "set" to GlossaryText(
            name = "三条(Set)",
            shortDefinition = "自己的口袋对子与公共牌相遇形成点数三张(口袋对子形成的三条)。",
            detail = "与公共牌上的对子加自己1张形成的三条(trips)区分。三条对手不易察觉，通常比借用公共牌对子的三条更隐蔽强势。",
            example = "你的底牌99，公共牌9♥ 4♣ 2♠ → 9三条。"
        ),
        "combo" to GlossaryText(
            name = "组合数(Combo)",
            shortDefinition = "范围记法中实际牌组合个数单位。整副52张牌选2张组合共1,326个组合。",
            detail = "手牌类型共169种(对子13 + 同花78 + 非同花78)，各有不同组合数：对子6组合、同花4组合、非同花12组合。13×6 + 78×4 + 78×12 = 1,326。",
            example = "AA为6组合，AKs为4组合，AKo为12组合，AK共16个组合。"
        ),
        "range" to GlossaryText(
            name = "范围(Range)",
            shortDefinition = "不是单个手牌，而是该时点可打的所有手牌集合。把对手可能的全部手牌估为'范围'。",
            detail = "扑克实力不在于背熟自己的一手牌，而在于看对手范围与自己范围的关系。本应用13×13矩阵正是范围可视化工具，颜色分布表示加注、跟注、弃牌比例。",
            example = "'BTN开池范围'指按钮位可开池的约前30~45%手牌整体。"
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Voluntarily Put money In Pot的缩写。翻牌前自愿投入资金参与底池的比例。",
            detail = "在BB免费过牌或强制盲注不计入VPIP。这是跟注、加注进入底池的比例，紧打玩家VPIP低，松打玩家高。本应用GTO查询标签上方的VPIP %就是该节点范围的参与率。",
            example = "BTN的RFI范围VPIP为42%时，意思是按钮位用相当于牌堆42%的组合入池。"
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Pre-Flop Raise的缩写。翻牌前加注的比例。从VPIP中减去跟注占比即为PFR。",
            detail = "VPIP与PFR之差(Gap)显示跟注倾向。跟注站VPIP高但PFR低，激进玩家两者间隔窄。",
            example = "VPIP为25%、PFR为20%的玩家，说明进入的大部分底池都以加注开启。"
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In。无人入池的底池中率先加注开池，或指该范围。",
            detail = "各位置RFI范围完全不同。UTG紧开池，BTN宽开池。本应用GTO查询标签的'RFI'场景就是按位置、筹码深度的先手开池范围。",
            example = "BTN的RFI可宽至约前40%，而UTG的RFI则从前12%左右开始。"
        ),
        "open-raise" to GlossaryText(
            name = "开池加注",
            shortDefinition = "无人跟注底池时，以大于基准下注(盲注)的幅度加注开启第一行动。",
            detail = "通常以2~2.5BB左右开池。开池尺度须对整个范围一致适用，使对手难以缩小你的手牌。",
            example = "100BB筹码时BTN统一用2.5BB开池，跟注时可混打强弱手牌。"
        ),
        "three-bet" to GlossaryText(
            name = "3bet(再加注)",
            shortDefinition = "开池加注之后的再加注。按数下注方式，1bet(BB)、2bet(开池)之后的第三次下注，故称3bet。",
            detail = "3bet范围混合价值手牌和诈唬手牌。若对手像BB防守那样宽跟注，3bet者在有位时握住主动权，无位时则多弃牌而非跟注。",
            example = "BTN用2.5BB开池时，BB的3bet多为约9~10BB尺度加注。"
        ),
        "four-bet" to GlossaryText(
            name = "4bet",
            shortDefinition = "3bet之后的再加注。通常开池 → 3bet → 4bet，属翻牌前最大下注阶段之一。",
            detail = "4bet范围非常紧(AA、KK、AKs等)。出现5bet时基本接近全下对决。筹码浅时4bet实质等于全下承诺。",
            example = "UTG开池后BTN进行3bet，UTG再4bet，则大多收窄为AA/KK/AKs对决。"
        ),
        "squeeze" to GlossaryText(
            name = "挤压(Squeeze)",
            shortDefinition = "一人开池、另一人跟注后，后位以3bet介入的打法。意为同时向两名玩家的跟注金额施压。",
            detail = "挤压同时给开池者和跟注者压力。多人池中以3bet缩小底池多优于跟注，是高级位置打法的代表技术。",
            example = "UTG开池、HJ跟注后，BTN用中等强度手牌挤压3bet。"
        ),
        "suited-connectors" to GlossaryText(
            name = "同花连牌",
            shortDefinition = "花色相同且点数连续的手牌。例：76s、T9s、JTs。",
            detail = "中牌成功率低于低口袋对子，但可发展到顺子、同花、两对，实现率好。尤其有位时跟注价值相对更高。",
            example = "T9s击中8♥ 7♥ J♥翻牌，可发展到坚果同花顺。"
        ),
        "broadway" to GlossaryText(
            name = "大牌(Broadway)",
            shortDefinition = "包含T·J·Q·K·A大点手牌的总称。构成顺子的最高区间。",
            detail = "大牌手牌形成相对较强的高牌/一对，若包含A还兼得踢脚优势。社区指代强区间时用语如'大牌范围'。",
            example = "KQo、JTo、ATs等均属于大牌。"
        ),
        "kicker" to GlossaryText(
            name = "踢脚牌(Kicker)",
            shortDefinition = "对子等同点手牌区间中决定胜负的剩余大牌。例：一对A中自己第二张牌更强则踢脚占优。",
            detail = "即使同一对子，踢脚更高者获胜。如AK对AQ出现A对子时，K踢脚胜Q踢脚。被压制手牌通常指因踢脚或更高的高牌输给对手的情况。",
            example = "公共牌A♠ 9♦ 4♣ 2♠ 7♥，你的牌A♥ K♦ 对手A♥ Q♦ → K踢脚获胜。"
        ),
        "domination" to GlossaryText(
            name = "压制(Domination)",
            shortDefinition = "自己的高牌与对手高牌重合且对手踢脚更强，每次对手出现都输掉的关系。",
            detail = "例：你的AQ对对手AK。A出现时双方均为A对子但踢脚落败，Q出现时AK方以两对领先。被压制手牌权益大幅削减，跟注时须谨慎。",
            example = "K9s对AKo(对手)，公共牌出现K时对手以K对子+A踢脚获胜。"
        ),
        "streets" to GlossaryText(
            name = "街道(轮次)",
            shortDefinition = "游戏进行阶段。按翻牌前 → 翻牌 → 转牌 → 河牌顺序，共五个区间称街道。",
            detail = "每街道结束时下注轮关闭并公开新的公共牌。转牌和河牌也分别称第四街道、第五街道。",
            example = "'在转牌下注'意为公共牌已公开4张时下注。"
        ),
        "preflop" to GlossaryText(
            name = "翻牌前",
            shortDefinition = "公共牌公开前，仅用底牌下注的第一区间。",
            detail = "本应用GTO标签整个13×13矩阵就是翻牌前决策。若在翻牌前准确分好弃牌/跟注/加注范围，之后街道会轻松许多。",
            example = "在UTG弃掉72o是翻牌前的基本第一步决策。"
        ),
        "flop" to GlossaryText(
            name = "翻牌",
            shortDefinition = "公共牌3张一同公开的第二街道。",
            detail = "翻牌时要读纹理(texture)：牌面多湿(wet)、双色还是成对。干燥牌面(dry board)以强牌为主小注，湿牌面则价值与听牌并混。",
            example = "7♦ 2♣ 4♠这样干燥的翻牌宜用超对小注，J♥ T♥ 8♠这样湿的翻牌则需更谨慎应对。"
        ),
        "board-texture" to GlossaryText(
            name = "牌面纹理",
            shortDefinition = "牌面的性质。干燥(dry)还是潮湿(wet)、花色是否重叠、是否有对子等读牌视角。",
            detail = "纹理决定谁能更强势下注。例：在加注池干燥牌面对翻牌前进攻者有利，湿牌面则跟注者范围往往更强。",
            example = "A♠ 7♦ 2♣(干燥)时A范围强，9♥ 8♥ 7♣(湿)时顺子/同花听牌增多。"
        ),
        "turn" to GlossaryText(
            name = "转牌",
            shortDefinition = "翻牌后公共牌第4张公开的区间。也称Fourth Street。",
            detail = "转牌是剩余补牌(out)减半的转折点。翻牌时按2·4规则×4计算的听牌，到转牌起须按×2计算。高牌重要性上升，摊牌价值意义增大。",
            example = "翻牌9张补牌同花听牌，转牌仍是9张补牌，但到河牌的概率看×2而非×4。"
        ),
        "river" to GlossaryText(
            name = "河牌",
            shortDefinition = "公共牌第5张、也是最后一张公开的区间。该街道下注结束后进入摊牌。",
            detail = "河牌不再补牌，是针对对手全部范围精确计算诈唬/跟注比例的区间。本应用的'河牌求解器'标签正是用CFR+计算该区间。",
            example = "河牌下注75%底池，对手按MDF至少须防守约57%范围才不亏。"
        ),
        "c-bet" to GlossaryText(
            name = "持续下注(C-Bet)",
            shortDefinition = "翻牌前最后进攻者(加注者)在翻牌继续下注。",
            detail = "持续下注是将翻牌前主动权延续到翻牌后的技术。除价值范围外混入诈唬，对手每次跟注都能在之后制造大底池并持续施压。",
            example = "BTN开池加注后翻牌A♦ 7♣ 2♠，BTN继续下注即持续下注。"
        ),
        "barrel" to GlossaryText(
            name = "连环下注(Barrel)",
            shortDefinition = "持续下注后转牌再下注称'双连环下注'，打到河牌称'三连环下注'。",
            detail = "连环下注是持续缩小对手跟注范围的施压。牌面越强提高价值比例，只在吓人时混入诈唬。无脑三连下注是常见错误。",
            example = "翻牌持续下注 → 转牌连环下注 → 河牌诈唬的连续下注即三连环下注。"
        ),
        "semi-bluff" to GlossaryText(
            name = "半诈唬",
            shortDefinition = "当下虽落后但有机会改善的听牌手牌下注/加注。",
            detail = "半诈唬靠两种方式获胜：对手弃牌，或下一街道手牌完成。同花/顺子听牌为代表。",
            example = "转牌用同花听牌加注，可能对手弃牌，也可能河牌完成获胜。"
        ),
        "bluff" to GlossaryText(
            name = "诈唬",
            shortDefinition = "当前手牌虽赢不了，却像强牌一样下注/加注迫使对手弃牌。",
            detail = "诈唬基于对手的弃牌能力(无可跟注手牌时)和自己下注的牌面逻辑。不是胡乱下注，而是与价值范围按比例设计。",
            example = "河牌我的手牌仅高牌，但只在牌面纹理使我看起来很强的区间才诈唬。"
        ),
        "value-bet" to GlossaryText(
            name = "价值下注",
            shortDefinition = "判断当前领先，用该手牌下注诱导对手跟注。",
            detail = "价值下注目的是放大底池。下注过大弱牌弃牌失去价值，过小则无法榨取最大价值。应预估对手跟注范围定尺度。",
            example = "顺子完成后，观察对手可跟注的两对/三条范围，下注底池的75%。"
        ),
        "float" to GlossaryText(
            name = "跟注漂流(Float)",
            shortDefinition = "在IP跟注持续下注后不立即加注，打算下一街道夺得主动权的跟注。",
            detail = "漂流意为'打算下一街道延续诈唬而跟注'。多用有摊牌价值的中对子或后门听牌漂流。在OOP少用。",
            example = "BTN持续下注的翻牌上HJ用中对子跟注，转牌对手过牌时再谋划诈唬。"
        ),
        "donk-bet" to GlossaryText(
            name = "唐克下注(Donk Bet)",
            shortDefinition = "翻牌后OOP玩家在翻牌前进攻者(IP)轮次前率先下注。",
            detail = "与名字不同，唐克下注并非失误。在特定牌面纹理OOP范围更强时(例：对手加注池、湿牌面)，主动下注的求解器打法存在。",
            example = "BB跟注后翻牌J♥ T♥ 8♠，BB先行唐克下注的情形。"
        ),
        "probe-bet" to GlossaryText(
            name = "试探下注(Probe Bet)",
            shortDefinition = "翻牌IP过牌或对手让牌后，转牌先行下注测试对手范围。",
            detail = "试探下注混入弱摊牌价值手牌或诈唬，攻克对手在转牌过牌的区间。常与漂流配合设计转牌主动权。",
            example = "翻牌过牌-过牌后转牌IP进行试探下注，对手跟注范围中的弱手牌将弃牌。"
        ),
        "check-raise" to GlossaryText(
            name = "过牌后加注(Check-raise)",
            shortDefinition = "过牌后对对手下注进行加注的行动。价值陷阱与诈唬皆可用。",
            detail = "过牌后加注给对手强印象，但之后街道易失主动，范围设计重要。翻牌前BB的过牌后3bet也是其一种形式。",
            example = "翻牌过牌后对手持续下注时加注，可混强牌与半诈唬听牌。"
        ),
        "draw" to GlossaryText(
            name = "听牌(Draw)",
            shortDefinition = "虽未完成，但下一张牌可变强的未完成手牌。",
            detail = "代表听牌：同花听牌(同花4张，补牌9张)、双头顺子听牌(OESD，两头补牌8张)、卡顺听牌(内侧补牌4张)。听牌是跟注/半诈唬/漂流的依据。",
            example = "公共牌J♥ 9♥ 4♣，你的牌A♥ K♥，差转牌/河牌一张红桃即完成的同花听牌。"
        ),
        "backdoor" to GlossaryText(
            name = "后门听牌(Backdoor)",
            shortDefinition = "需转牌与河牌两张都命中才完成的听牌。转牌仅命中一张则'后门'概率未实现。",
            detail = "后门同花/顺子听牌在翻牌跟注依据弱，但转牌成后门后可成为河牌连环诈唬的依据。也是漂流的原因之一。",
            example = "翻牌有2张红桃时转牌落红桃，对手过牌时可计划河牌诈唬。"
        ),
        "overpair" to GlossaryText(
            name = "超对(Overpair)",
            shortDefinition = "高于公共牌最高点数的口袋对子。例：公共牌K♦ 9♣ 4♠时AA。",
            detail = "超对在翻牌非常强，但转牌/河牌高牌增多后价值下降。'底对(underpair)'指低于公共牌高牌的口袋对子。",
            example = "99口袋对子在K♦ 9♣ 4♠翻牌成三条，KK口袋对子则为超对。"
        ),
        "nut" to GlossaryText(
            name = "坚果(最强手牌)",
            shortDefinition = "当前牌面可组成的最强手牌。指能获胜的最大手牌。",
            detail = "坚果随牌面构成变化。牌面同花已完成时口袋对子不是坚果，持有最高同花的手牌为坚果。也称坚果。",
            example = "公共牌A♠ K♠ Q♠ J♠，持有T♠者以皇家同花顺为坚果。"
        ),
        "made-hand" to GlossaryText(
            name = "成牌(Made Hand)",
            shortDefinition = "当下直接摊牌也已完成的牌型(对子以上)。与听牌相对的概念。",
            detail = "成牌以当前价值决胜，听牌以未来价值决胜。翻牌后决策中此区分是跟注/下注选择的起点。",
            example = "公共牌Ks Qd 7c，持有K为K对子成牌，J♠ T♠为顺子听牌。"
        ),
        "equity" to GlossaryText(
            name = "权益(Equity)",
            shortDefinition = "走到摊牌时在底池中的我的份额。通常用胜率(%)表示。",
            detail = "权益含平局分摊的价值。例：AA对KK翻牌前全下约AA 82% : KK 18%权益。本应用的'胜率模拟'标签用蒙特卡洛计算该份额。",
            example = "底池100，我的权益60%时，该底池中我的份额按期望值计为60。"
        ),
        "simulator" to GlossaryText(
            name = "蒙特卡洛模拟",
            shortDefinition = "重复随机模拟估算权益的方法。若公共牌尚未确定，则将剩余牌随机发放近似胜率。",
            detail = "本应用胜率模拟标签默认运行500,000次试验减小误差，无原生C++时用JVM回退执行相同计算(桌面QA同样运作)。",
            example = "AsKd对QQ+范围模拟50万次，AK方权益约收敛在35~40%附近。"
        ),
        "pot-odds" to GlossaryText(
            name = "底池赔率",
            shortDefinition = "跟注所需金额对比，跟注可获得底池的比例。我的权益高于该比例时跟注在EV上占优。",
            detail = "公式：所需权益 = 跟注金额 / (底池 + 对手下注 + 我的跟注)。例：底池100、对手下注50 → 需跟注50，所需权益为50/(100+50+50)=25%。我的听牌概率高于25%则跟注。",
            example = "底池90，对手下注30 → 所需权益30/(90+30+30)=20%。9张补牌听牌在转牌约19%，跟注/弃牌处于临界。"
        ),
        "outs" to GlossaryText(
            name = "补牌数(2·4规则)",
            shortDefinition = "完成听牌的牌数(补牌)。翻牌按补牌数×4、转牌按×2近似计算胜率(%)。",
            detail = "同花听牌9张补牌在翻牌约36%、转牌约18%完成。此为剩余两张/一张牌的近似，比较底池赔率快速判断跟注与否时使用。",
            example = "双头顺子听牌(8张补牌)翻牌胜率约32%，在所需权益25%的底池中跟注占优。"
        ),
        "expected-value" to GlossaryText(
            name = "EV",
            shortDefinition = "各选择长期平均赚或亏多少的数值。重复选择EV为正(+)的选择终将获益。",
            detail = "EV = (获胜概率 × 赢得金额) − (失败概率 × 损失金额)。GTO与求解器的所有行动最终都表现为最大化/平衡EV的选择。",
            example = "以60%概率赢100、40%概率输50的跟注，EV为0.6×100 − 0.4×50 = +40。"
        ),
        "mdf" to GlossaryText(
            name = "MDF",
            shortDefinition = "对对手下注至少维持该比例跟注，才不被诈唬无力化的频率。",
            detail = "公式：MDF = 底池 / (底池 + 对手下注)。例：底池100、对手下注100 → MDF 50%，即须跟注至少范围的一半。防守低于此，对手可用任意手牌自动诈唬获利。",
            example = "底池100、对手下注75 → MDF ≈ 57%。须包含跟注范围下限弱牌在内守住57%。"
        ),
        "spr" to GlossaryText(
            name = "SPR",
            shortDefinition = "有效筹码除以当前底池的数值。表示筹码相对底池有多深。",
            detail = "SPR低(如3以下)时易用强牌承诺，SPR高(如10以上)时以暗三条、两对、顺子等成牌手牌为中心缓慢游玩。翻牌前节点的筹码深度(如25BB)也会影响SPR。",
            example = "有效筹码200、底池40时SPR=5。翻牌后做大底池前须更仔细评估手牌强度。"
        ),
        "effective-stack" to GlossaryText(
            name = "有效筹码",
            shortDefinition = "两位玩家筹码中较小的一方。决定实际可对局的最大金额。",
            detail = "你的筹码200而对手50时，有效筹码为50。权益、全下EV、SPR均应以有效筹码为准计算才准确。",
            example = "100BB对30BB对局中，应以有效筹码30BB解读翻牌前范围。"
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal。无论对手如何应对都不吃亏的均衡策略。通过使诈唬与价值比例平衡，造出不可被对手攻破的状态。",
            detail = "GTO不是'必须遵循的正确答案'，而是对手无论如何应对你的策略都不损失期望值的最低保障策略。本应用的范围与CFR+求解器结果正是近似该均衡解。",
            example = "河牌按一定比例混合价值与诈唬后，对手跟注多或少，我的既定EV都得以保持。"
        ),
        "solver" to GlossaryText(
            name = "求解器(Solver)",
            shortDefinition = "在特定节点计算GTO均衡解的程序。通过重复模拟(CFR+)求各手牌下注/跟注/弃牌频率。",
            detail = "本应用的'河牌求解器'标签输入公共牌5张和双方范围，求CFR+近似解。求解器结果不是'必须这样做'，而是接近均衡的频率与EV的参考值。",
            example = "公共牌Ks Qd 7c 4h 2s，底池18时OOP应下注75%时的求解器解即为本应用河牌标签默认输出。"
        ),
        "river-solver" to GlossaryText(
            name = "河牌求解器",
            shortDefinition = "河牌节点专用求解器。公共牌5张固定状态下计算双方范围下注/跟注/弃牌频率与EV。",
            detail = "河牌不再开牌，因此游戏接近常和(constant-sum)。OOP范围EV + IP范围EV 应等于底池大小，这也用于求解器一致性校验。",
            example = "底池18的河牌节点中双方范围EV之和接近18时计算一致。"
        ),
        "mixed-strategy" to GlossaryText(
            name = "混合策略(混合频率)",
            shortDefinition = "同一手牌有时下注有时过牌等概率分配行动的策略。",
            detail = "本应用矩阵单元格的分色或求解器频率即是混合。例：将AKs按70%加注、30%跟注划分，对手难以锁定你的手牌，EV也达成平衡。",
            example = "在3bet节点将QQ按60% 3bet、40%跟注划分即混合策略。"
        ),
        "blockers" to GlossaryText(
            name = "阻挡牌(Blockers)",
            shortDefinition = "自己的牌减少对手强牌(或弱跟注牌)组合数的效果。成为诈唬与跟注的依据。",
            detail = "例：公共牌有A时你持有A，则对手的A组合减少，诈唬更易成功。反之你阻挡对手可跟注手牌时，抓诈唬概率下降。",
            example = "河牌诈唬时，你持有代表对手跟注范围的A牌，诈唬成功率上升。"
        ),
        "equity-realization" to GlossaryText(
            name = "权益实现率",
            shortDefinition = "我的权益中实际转化为摊牌/赢得底池的比例。随位置与打牌实力而异。",
            detail = "原始权益相同，但在OOP对手会迫使你放弃底池或阻挡你的听牌，实现率下降。漂流与加注是提高实现率的手段。",
            example = "同是55%权益，在IP大多能实现，但OOP仅能实现70%左右。"
        ),
        "showdown-value" to GlossaryText(
            name = "摊牌价值",
            shortDefinition = "不下注一直打到底也能获胜的程度。指像弱对子那样仅到摊牌获胜的手牌。",
            detail = "有摊牌价值的手牌可以过牌-跟注安静获胜，但大额下注只会留下更强手牌导致亏损。反之则与抓诈唬易混淆。",
            example = "公共牌A Q 7 4 2，K对子(中对)有摊牌价值，多以过牌-跟注为正解。"
        ),
        "bluff-catcher" to GlossaryText(
            name = "诈唬捕手",
            shortDefinition = "仅能赢对手诈唬的手牌。指河牌跟注依据的弱摊牌手牌。",
            detail = "诈唬捕手赢对手诈唬区间，却输给全部价值区间。因此只能以底池赔率和MDF考量'应多频繁'跟注判断。不是凭感觉总是跟注。",
            example = "底池100，对手河牌下注50时MDF 67%，则诈唬捕手上位区间跟注、下位区间弃牌。"
        ),
        "tilt" to GlossaryText(
            name = "上头(Tilt)",
            shortDefinition = "连败、坏打击等情绪波动导致比平时更差决策反复出现的状态。",
            detail = "上头不是实力问题而是管理问题。止损规则(如一定亏损时休息)、单次时限、不论结果复盘决策等规则能减少上头。",
            example = "连败后用被压制手牌反复强行跟注即上头典型。"
        ),
        "bad-beat" to GlossaryText(
            name = "坏打击(Bad Beat)",
            shortDefinition = "压倒性优势局面中被逆转输掉。概率上罕见但体感巨大的败局。",
            detail = "坏打击不是正确打法的结果。长期期望值无误，只凭结果评价决策不可取('结果导向'谬误)。手牌复盘应以决策时点EV评判，而非结果。",
            example = "AA对22，公共牌掉落2张2使口袋2获胜，95:5权益被逆转即坏打击。"
        ),
        "cooler" to GlossaryText(
            name = "冷却撞牌(Cooler)",
            shortDefinition = "双方都非常强牌而无法避免输掉大底池的局面。也有以'冷却局(cold deck)'表达。",
            detail = "冷却局与打法失误无关，是结构性局面。AA对KK、三条对更高三条、同花对更高同花等对决为代表。无法防范冷却局，只能长期积累EV。",
            example = "我的KK对对手AA在翻牌前全下相遇，双方都打得再好也有一方要中冷却局。"
        ),
        "call-station" to GlossaryText(
            name = "跟注站(跟注机器)",
            shortDefinition = "过于频繁、过于弱地只跟注的玩家类型的俚称。对价值下注脆弱，但对诈唬不易弃牌。",
            detail = "对付跟注站时应减少诈唬，改下稍厚一点的价值下注(含薄价值下注)，此为正道。VPIP高而PFR低是其典型模式。",
            example = "与其在河牌诈唬，不如在能获胜时大额价值下注诱导跟注，才是攻克跟注站的方法。"
        ),
        "protection" to GlossaryText(
            name = "手牌保护(保护下注)",
            shortDefinition = "自己领先但易被翻转补牌多的手牌，为守护它下注。目的是向对手听牌收费。",
            detail = "保护下注不是'让更好的牌跟注'，而是不让弱听牌免费完成。只是并非总是有利，现代求解器以价值与诈唬比例设计替代说明。",
            example = "顶对在同花听牌牌面用中额下注，让对手听牌底池赔率变差。"
        ),
        "implied-odds" to GlossaryText(
            name = "隐含赔率",
            shortDefinition = "跟注后将下一街道从对手那里赢得更多筹码的可能性也纳入计算的跟注实际回报。",
            detail = "底池赔率只看当前底池，而隐含赔率还加上未来街道获胜时能赢得的金额。若在暗三条挖矿或听牌跟注中，一旦击中暗三条/同花就能赢走对手全部筹码，跟注便可能比当前赔率更有利。",
            example = "底池100中需要跟注25的暗三条听牌情况下，若击中就能赢走对手300筹码，考虑隐含赔率的跟注便是合理的。"
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "反向隐含赔率",
            shortDefinition = "即使完成听牌也会输给对手更强的手牌，反而损失更多的局面。是隐含赔率的反面。",
            detail = "低同花或顺子听牌即便完成，对手也可能持有更高的同花/顺子。当反向隐含赔率较大时，即使当前底池赔率看似合适，跟注也会亏损。",
            example = "公共牌J♥ T♥ 8♠时用低红桃听牌跟注，但河牌落红桃后对手持有更高同花的情况即是反向隐含赔率的例子。"
        ),
        "bet-sizing" to GlossaryText(
            name = "下注尺度",
            shortDefinition = "根据情况决定下注金额的技术。同一手牌，尺度不同，对手的跟注/弃牌分布也会不同。",
            detail = "求解器通常用几个标准尺度(例：底池的33%、75%、125%)来划分对手范围。若对整个范围一致地使用同一尺度，对手便难以缩小你的手牌范围。",
            example = "开池加注若始终统一为2.5BB，即使混入强手牌和诈唬，对手也无法读穿。"
        ),
        "overbet" to GlossaryText(
            name = "超池下注",
            shortDefinition = "以大于底池的金额下注。通常底池的125%以上称为超池下注。",
            detail = "超池下注最大化弃牌权益，迫使对手的中等强度范围面临压力。主要在河牌拥有坚果优势时使用，让对手面对跟注/弃牌的艰难抉择。",
            example = "河牌当我能组成的最高手牌很多、而对手范围较弱时，下注底池的150%是典型打法。"
        ),
        "pot-control" to GlossaryText(
            name = "底池控制",
            shortDefinition = "拥有摊牌价值、但做大底池又不够有把握的手牌，防止底池变大的打法。",
            detail = "通过过牌或小额下注保持底池较小，可避免在强手牌对手面前输掉大底池。常用于中对子这类虽能获胜、但跟注大额下注负担较重的手牌。",
            example = "转牌用中对子过牌，保持底池较小，即是底池控制。"
        ),
        "thin-value" to GlossaryText(
            name = "薄价值",
            shortDefinition = "薄薄榨取的价值下注。胜率虽高，但对手只要跟注多半就是更强手牌时才做的小额价值下注。",
            detail = "薄价值是以对手的弱跟注范围为目标的下注。做得太频繁会反复输给诈唬捕手，太少做则会错失收益。求解器通过把价值范围下限设计得较薄来平衡。",
            example = "河牌用顶对仅下注底池的25%，让对手的诈唬捕手和弱对子跟注，即是薄价值。"
        ),
        "hero-call" to GlossaryText(
            name = "英雄跟注",
            shortDefinition = "以直觉和对对手的分析为依据，在数学上属边缘手牌的情况下以大额跟注抓诈唬。",
            detail = "英雄跟注须有对手经常诈唬的观察依据才合理。按GTO标准它属于跟注频率中的边界手牌，但实战中关键在于读懂对手倾向。",
            example = "面对河牌大额下注，用高牌水平的手牌跟注，抓获对手持续的诈唬，即是英雄跟注。"
        ),
        "range-advantage" to GlossaryText(
            name = "范围优势",
            shortDefinition = "如同翻牌前进攻者，整体范围比对手更强时所带来的优势。",
            detail = "进攻者在翻牌上拥有更多比对手更强的手牌，因此可以更频繁/更大尺度下注。它与另一个概念坚果优势(最高手牌持有比例)一同构成求解器选择尺度的依据。",
            example = "BTN开池后翻牌A K 2，BTN范围中AK很多，比BB拥有范围优势。"
        ),
        "nut-advantage" to GlossaryText(
            name = "坚果优势",
            shortDefinition = "在当前牌面能组成的最高手牌(坚果)比对手持有得更多的程度所带来的优势。",
            detail = "坚果优势大时可用大尺度下注或超池下注施压，优势小时则用小尺度或过牌来平衡。求解器正是看该指标选择尺度。",
            example = "单色牌面上，持有同花的概率若高于对手，坚果优势便在我方。"
        ),
        "range-narrowing" to GlossaryText(
            name = "范围收窄",
            shortDefinition = "每当看到对手的行动(跟注/加注/弃牌)，便逐步缩小对手范围的过程。",
            detail = "每一个行动都提供信息。对手跟注则剩下弱手牌和强听牌，加注则剩下强区间部分。范围越窄，后续决策的准确度越高。",
            example = "对手进行3bet后，其范围便收窄为强牌和部分诈唬。"
        ),
        "polarized-range" to GlossaryText(
            name = "极化范围",
            shortDefinition = "仅由强价值手牌和诈唬组成的范围。中间手牌几乎没有。",
            detail = "极化范围与大额下注很契合。对手必须用强手牌跟注、用弱手牌弃牌，而没有中间手牌会把决策推向一边。4bet范围是其代表。",
            example = "4bet范围仅有AA/KK/AKs和部分诈唬，是典型的极化范围。"
        ),
        "merged-range" to GlossaryText(
            name = "合并范围",
            shortDefinition = "从强手牌到中等手牌连续不断的范围。",
            detail = "合并范围与小额下注或以跟注为主的打法很契合。中间手牌也能获胜，使对手难以只靠诈唬得手，自己也能用多种手牌持续游玩。",
            example = "BB防守范围常从弱对子到大牌连续地合并成一个范围。"
        ),
        "equity-denial" to GlossaryText(
            name = "权益剥夺",
            shortDefinition = "下注使对手的听牌无法免费完成，从而阻止对手实现权益。",
            detail = "给持有听牌的对手免费牌，对手的权益便会原样实现。下注迫使对手跟注或弃牌，可削减对手权益。它与保护下注概念相近，只是从权益角度说明。",
            example = "在同花听牌牌面上用顶对下注，恶化对手听牌的底池赔率，即是权益剥夺。"
        ),
        "multiway" to GlossaryText(
            name = "多人池",
            shortDefinition = "一个底池中有3人以上参与的状态。与单挑不同，对手范围重叠，打法随之不同。",
            detail = "多人池中对手众多，强手牌价值上升，但诈唬难以成功。像暗三条挖矿那样一旦命中便瞄准大底池的打法，以及位置好时的漂流打法会显得重要。",
            example = "UTG开池、HJ跟注、BTN跟注的多人池中，用一对很难做大底池。"
        ),
        "heads-up" to GlossaryText(
            name = "单挑",
            shortDefinition = "仅由2名玩家对决。或仅剩2人的底池局面。",
            detail = "单挑时盲注结构和位置概念改变，几乎所有手牌都是可打对象。按钮与盲注轮流由两人担任，翻牌后BTN为有位(IP)，BB为无位(OOP)。",
            example = "锦标赛只剩2人时，便进入所有手牌都宽范围游玩的单挑阶段。"
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "对锦标赛中筹码价值随派彩结构而变化进行建模的计算。区分筹码EV与真实金钱EV。",
            detail = "锦标赛后期，1枚筹码换算为实际奖金的比例不断变化。因此在决赛桌，即便略占优的全下也可能因泡沫压力(ICM pressure)而使EV为负。",
            example = "在泡沫阶段，大筹码跟注轻松，但若淘汰便无奖金结束的中等筹码，相同的跟注在ICM上可能是亏损的。"
        ),
        "bubble" to GlossaryText(
            name = "泡沫阶段",
            shortDefinition = "锦标赛中紧临获得奖金人数之前的阶段。泡沫破裂后，剩余所有人都能获得奖金保障。",
            detail = "泡沫阶段淘汰的代价很大，玩家会打得更紧，大筹码则利用这一点施压。这是ICM最重要的区间。",
            example = "奖金名额100人、还剩101人时，筹码领先者即使拿弱手牌也能在翻牌前施压。"
        ),
        "variance" to GlossaryText(
            name = "方差",
            shortDefinition = "与实力无关，结果会波动多大的波动性指标。",
            detail = "即使期望值为正，短期结果也会因方差大幅上下波动。方差越大的游戏越要靠长样本收敛于平均值，不能只凭短期结果判断实力。",
            example = "经常全下的锦标赛方差比现金桌大，连败可能持续很久。"
        ),
        "bankroll" to GlossaryText(
            name = "资金管理",
            shortDefinition = "将游玩资金按级别合理划分并守护的资金管理技术。",
            detail = "若资金相对于级别太少，即使实力再强也可能破产。通常建议至少持有20~30个买入以上，方差较大的锦标赛则需要更多。",
            example = "资金200万韩元却只打10万韩元买入的游戏，很难扛住方差。"
        ),
        "downswing" to GlossaryText(
            name = "低迷期",
            shortDefinition = "与预期相反，结果持续走坏的下行区间。",
            detail = "低迷期多半不是实力下降，而是方差的结果。此阶段的正道是降低级别并提高复盘频率，若情绪化地追赶损失则会演变为上头(tilt)。",
            example = "全下EV持续不如意、输掉10个买入的区间即是低迷期。"
        ),
        "regular" to GlossaryText(
            name = "常客玩家",
            shortDefinition = "对在同一游戏中频繁出现、有实力的熟客玩家的称呼。",
            detail = "常客之间的对决，平衡与读牌很重要。双方会互相收窄范围游玩，因此比起对付鱼时更难赚取期望值。",
            example = "高级别牌桌上的常客玩家们都熟悉彼此的3bet频率和诈唬频率。"
        ),
        "fish" to GlossaryText(
            name = "鱼",
            shortDefinition = "实力不足、容易向对手送出期望值的玩家俚称。",
            detail = "鱼会以宽范围游玩、频繁跟注，重复犯大错误。对付鱼时减少诈唬、反复做厚价值下注(针对弱对手的打法)，是盈利核心。",
            example = "什么手牌都跟注的跟注站，是鱼的典型类型。"
        ),
        "nit" to GlossaryText(
            name = "超紧玩家",
            shortDefinition = "玩得过于紧、几乎不诈唬的玩家类型。",
            detail = "超紧玩家只打强手牌，因此其范围狭窄且可预测。反之对他诈唬虽大多能让他弃牌而当下获利，但超紧玩家之间对决时底池会变小。",
            example = "对VPIP 8%的超紧玩家大额下注，他大多会弃牌。"
        ),
        "punt" to GlossaryText(
            name = "送钱",
            shortDefinition = "犯下明显亏损的大失误打法，称之为送钱(Punt)。",
            detail = "送钱指大幅损失EV的跟注或鲁莽的诈唬。它常在上头(tilt)状态下出现，也是复盘时最先要修正的模式。",
            example = "河牌用完全不占优的空气手牌进行大额超池诈唬，即是送钱。"
        )
    )
}
