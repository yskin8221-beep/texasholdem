package com.holdemgto.app.data

object GlossaryTranslationsVi {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "Texas Hold'em",
            shortDefinition = "Mỗi người nhận 2 lá bài tẩy, và 5 lá bài chung (board) của mọi người được mở ra. Người chơi dùng 2 lá của mình cộng với 5 lá board, tổng 7 lá chọn ra tổ hợp 5 lá tốt nhất để phân thắng thua.",
            detail = "Các street diễn ra theo thứ tự preflop → flop (board 3 lá) → turn (board 4 lá) → river (board 5 lá). Cuối cùng các người chơi còn lại mở bài (showdown bằng best five trong 7 lá) hoặc đối thủ fold hết thì giành pot.",
            example = "Nếu bài tẩy của tôi là As Kd và board là Ac 9s 4h 2c 7d, thì best five là đôi A (A·A·K·9·7)."
        ),
        "blind" to GlossaryText(
            name = "Blind",
            shortDefinition = "Mức đặt cược bắt buộc trước khi chia bài. Có small blind (SB) và big blind (BB).",
            detail = "Blind là mốc cho vòng bet đầu tiên. Ví dụ game blind 1/2 thì SB bắt buộc bỏ 1, BB bỏ 2, và sau đó mức raise tối thiểu là gấp đôi BB tức 4 trở lên.",
            example = "Trong game 1/2 nếu BTN open 6, thì SB đã bỏ sẵn 1 nên chỉ cần thêm 5 để call."
        ),
        "ante" to GlossaryText(
            name = "Ante",
            shortDefinition = "Chip mà mọi người chơi đều bắt buộc bỏ trước preflop, tách biệt với blind. Là cơ chế làm lớn pot và ép hành động.",
            detail = "Game có ante là mọi người đã bỏ tiền vào pot, nên pot odds cho call tốt hơn và có thể chơi với range rộng. Cũng có kiểu BB ante một người bỏ thay cho tất cả.",
            example = "Game 1/2 với BB ante 2: BB bỏ 2, pot bắt đầu từ 1+2+2=5."
        ),
        "pot" to GlossaryText(
            name = "Pot",
            shortDefinition = "Tổng số chip gom ở giữa bàn. Mục tiêu của game là giành pot này.",
            detail = "Kích thước pot là mốc cho mọi quyết định. Bet sizing, pot odds, SPR, MDF và hầu hết các thuật ngữ toán học trong app này đều tính dựa trên pot hiện tại.",
            example = "Pot 100 mà đối thủ bet 50 thì tổng pot là 150, và cần bỏ 50 để call nên pot odds tính là 50/(100+50+50)."
        ),
        "bet" to GlossaryText(
            name = "Bet",
            shortDefinition = "Hành động lần đầu bỏ tiền khi chưa ai bet trong lượt của mình.",
            detail = "Chỉ bet được khi đến lượt mà chưa có bet. Sau khi đối thủ đã bet rồi thì phải chọn call/raise/fold theo đúng mức đó.",
            example = "Ở flop nếu tôi hành động trước thì có thể bet 40 (thay vì check), đối thủ sẽ đáp trả bằng call, raise hoặc fold."
        ),
        "call" to GlossaryText(
            name = "Call",
            shortDefinition = "Hành động bỏ cùng số tiền với bet/raise của đối thủ để tham gia pot.",
            detail = "Call thì chuyển sang street tiếp theo. Tuy nhiên call chỉ làm lớn pot chứ không giành thế chủ động, nên khi call cần xét cả pot odds lẫn khả năng chơi bài sau flop của mình.",
            example = "Đối thủ bet 30 và pot là 90 thì tôi bỏ 30 để call."
        ),
        "raise" to GlossaryText(
            name = "Raise",
            shortDefinition = "Hành động bet với số tiền lớn hơn bet/raise của đối thủ. Giành thế chủ động và gây áp lực lên đối thủ.",
            detail = "Trong No Limit Hold'em phải raise ít nhất gấp đôi tổng số tiền đã bet tới thời điểm hiện tại (một số trường hợp ngoại lệ theo luật). Khi lượt hành động quay lại thì action được mở lại (reopen).",
            example = "Đối thủ open 10 thì có thể 3-bet (re-raise) với mức ít nhất 20 trở lên."
        ),
        "fold" to GlossaryText(
            name = "Fold",
            shortDefinition = "Hành động bỏ pot và bỏ bài. Số chip đã bỏ không lấy lại được.",
            detail = "Fold không phải là thua mà là kỹ thuật giới hạn tổn thất. Trong GTO, toàn bộ range được chia theo tỷ lệ raise/call/fold, phần đáy yếu sẽ tự nhiên fold.",
            example = "Ở river đối thủ bet lớn mà bài của tôi chỉ ở mức bluff catcher thì khi pot odds không phù hợp, fold có thể là đáp án đúng."
        ),
        "check" to GlossaryText(
            name = "Check",
            shortDefinition = "Khi không cần bỏ tiền bet thì chuyển lượt mà không bỏ chip nào.",
            detail = "Check không có nghĩa là 'tuyên bố pass'. Nếu đối thủ bet thì phải chọn lại call/raise/fold. Check-raise kiểu trap cũng xuất phát từ đây.",
            example = "Ở flop tôi check trước, đối thủ bet 30 thì tôi chọn một trong call, raise, fold."
        ),
        "all-in" to GlossaryText(
            name = "All-in",
            shortDefinition = "Bỏ toàn bộ chip mình có vào pot. Đối thủ cũng phải all-in thì mới phân thắng thua hoàn toàn.",
            detail = "All-in có thể nhỏ hơn stack đối thủ, trường hợp này sẽ chia thành main pot và side pot. Side pot chỉ những người đóng góp vào phần đó mới cạnh tranh.",
            example = "Stack của tôi là 50 mà đối thủ all-in 100 thì tôi chỉ tham gia main pot tới 50, phần còn lại thành pot riêng để đối thủ cạnh tranh không có tôi."
        ),
        "showdown" to GlossaryText(
            name = "Showdown",
            shortDefinition = "Giai đoạn cuối khi sau khi cược ở river kết thúc, các người chơi còn lại mở bài để phân người thắng.",
            detail = "Đến showdown thì phân thắng thua bằng best five. Showdown value là giá trị xác suất thắng khi đi đến cuối mà không cần bet thêm, cũng dùng để chỉ những tay yếu thắng kiểu bluff catcher.",
            example = "Ở river cả hai đều check thì chuyển sang showdown, và phía có đôi cao hơn giành pot."
        ),
        "muck" to GlossaryText(
            name = "Muck",
            shortDefinition = "Bỏ cuộc phân thắng thua và bỏ bài. Chỉ hành động lúc chắc chắn thua ở showdown mà không mở bài ra.",
            detail = "Tùy theo luật, bài thắng cũng có thể bị xử thua nếu không tuyên bố. Kiểu như đối thủ phải cho xem bài trước thì mới phát sinh nghĩa vụ cho xem bài của mình.",
            example = "Đối thủ đã mở bài và tôi xác nhận bài mình thua thì có thể muck mà không cần mở bài."
        ),
        "limp" to GlossaryText(
            name = "Limp",
            shortDefinition = "Vào pot bằng cách chỉ call mức blind cơ bản mà không open raise.",
            detail = "Check miễn phí ở BB không phải limp. Limp dễ vào pot mà không có thế chủ động nên trong GTO hiện đại đa phần tránh, nhưng có trường hợp đặc biệt như call ở SB hoặc dùng đôi yếu nhắm multiway pot.",
            example = "Sau khi mọi người fold, SB thêm 1 nữa để heads-up với BB là SB limp điển hình."
        ),
        "position" to GlossaryText(
            name = "Position",
            shortDefinition = "Lợi thế thông tin của phía hành động cuối trong vòng bet. Chia thành IP (in position) và OOP (out of position).",
            detail = "Hành động càng muộn càng xem được action của đối thủ rồi mới quyết định nên có lợi. Sau preflop thì BTN hành động cuối cùng. Lợi thế position làm tăng đáng kể giá trị của cùng một tay bài.",
            example = "Heads-up BTN vs BB, sau flop BB hành động trước nên BTN là IP, BB là OOP."
        ),
        "button" to GlossaryText(
            name = "Button",
            shortDefinition = "Vị trí nút dealer. Ở preflop hành động sau SB và BB, ở postflop hành động cuối cùng, là vị trí có lợi nhất.",
            detail = "BTN có thể open rộng nhất, và ở postflop luôn quyết định cuối cùng nên giá trị toàn bộ range là cao nhất. SB ở ngay bên phải trở thành OOP ở postflop.",
            example = "Mọi người fold và đến lượt BTN thì có thể open raise cả những tay yếu để ăn trộm blind."
        ),
        "small-blind" to GlossaryText(
            name = "Small Blind",
            shortDefinition = "Vị trí ngay bên trái button. Ở preflop bắt buộc bỏ một nửa BB, ở postflop trở thành OOP.",
            detail = "SB tuy đã bỏ tiền nhưng bản thân vị trí thì bất lợi. Vì vậy khi vs BTN open, trộn 3-bet nhiều hơn call là thông thường, và dù call cũng phải lường độ khó OOP sau flop.",
            example = "Trong game 1/2 SB bắt buộc bỏ 1. BTN open 6 thì SB chỉ cần thêm 5 để call."
        ),
        "big-blind" to GlossaryText(
            name = "Big Blind",
            shortDefinition = "Vị trí bên trái SB. Quyết định đơn vị bet chuẩn preflop (1BB) và bắt buộc bỏ tiền. Vì đã vào pot sẵn nên khi phòng thủ số tiền call thêm ít.",
            detail = "BB ở preflop có thể 'check miễn phí', và khi đấu với open thì đã bỏ 1BB sẵn nên pot odds cho call tốt. Vì vậy range phòng thủ BB rộng hơn các position.",
            example = "BTN open 2.5BB thì BB chỉ cần thêm 1.5BB để trở thành call."
        ),
        "utg" to GlossaryText(
            name = "Under the Gun",
            shortDefinition = "Vị trí ngay bên trái BB, hành động đầu tiên ở preflop. Ở bàn 6 người thuộc early position (EP).",
            detail = "UTG phía sau còn năm người nên phải open chặt nhất. Trong tab tìm kiếm GTO của app này, UTG RFI thể hiện với range hẹp hơn nhiều so với BTN.",
            example = "Ở bàn 6 người, UTG RFI thường bắt đầu với range khoảng top 10~13%."
        ),
        "hijack" to GlossaryText(
            name = "Hijack",
            shortDefinition = "Vị trí cách button hai ô bên trái, thuộc middle position (MP). CO và BTN vẫn còn nên yêu cầu open chặt.",
            detail = "Ở bàn 6 người HJ là vị trí phải chơi mạnh thứ hai sau UTG. Xem như tương tự MP1/MP2 của bàn 9 người.",
            example = "Sau HJ open mà CO 3-bet thì HJ sẽ chọn fold/4-bet thường xuyên hơn call."
        ),
        "cutoff" to GlossaryText(
            name = "Cutoff",
            shortDefinition = "Vị trí ngay bên phải button. Là late position (LP) có lợi thứ hai sau BTN, có thể open rộng.",
            detail = "CO vẫn còn BTN nên phải thận trọng hơn UTG/HJ, nhưng nếu chỉ đấu với SB/BB thì có thể chơi rộng như BTN. Steal (blind steal) cũng chủ yếu bắt đầu từ đây.",
            example = "Mọi người fold và đến lượt CO thì open chặt hơn BTN một chút nhưng rộng hơn EP rất nhiều."
        ),
        "early-middle-late" to GlossaryText(
            name = "Early / Middle / Late Position",
            shortDefinition = "Tên gọi nhóm vị trí trên bàn. Theo bàn 6 người, UTG=EP, HJ=MP, CO/BTN=LP, SB/BB thường gộp thành nhóm blind.",
            detail = "Ở bàn 9 người chia nhỏ thành EP (UTG, UTG+1, MP1), MP (MP2 v.v.), MP/HJ, LP (CO, BTN). Ghi nhớ nguyên lý càng đổi nhóm này thì open range càng rộng sẽ dễ học range theo vị trí.",
            example = "Cùng AKo nhưng ở EP open là cơ bản, còn ở LP thì tỷ lệ 3-bet tăng lên rất nhiều, cách đối phó khác nhau như vậy."
        ),
        "blind-defense" to GlossaryText(
            name = "Blind Defense",
            shortDefinition = "Toàn bộ lối chơi ở vị trí SB/BB đáp trả open raise của đối thủ bằng call hoặc 3-bet để giữ blind.",
            detail = "Vì đã bỏ blind sẵn nên chi phí call thêm ít, và BB còn có cơ hội check miễn phí nên phòng thủ rộng. Tuy nhiên SB có nhược điểm postflop OOP nên thiết kế tỷ trọng 3-bet cao hơn call.",
            example = "Khi BTN open 2.5BB, BB phòng thủ bằng cách call/3-bet với range khoảng 30~40%."
        ),
        "vs-rfi" to GlossaryText(
            name = "vs RFI",
            shortDefinition = "Kịch bản đối phó khi đối thủ Raise First In (open raise đầu tiên). Chia quyết định thành call, 3-bet, fold.",
            detail = "Tab 'vs RFI (phòng thủ)' của app này chính là tình huống này. Position của tôi càng có lợi hơn position đối thủ thì tỷ trọng call càng tăng, bất lợi thì tăng 3-bet hoặc fold.",
            example = "BTN open mà BB đối phó thì call nhiều, còn UTG open mà SB đối phó thì call giảm mạnh."
        ),
        "hole-cards" to GlossaryText(
            name = "Hole Cards",
            shortDefinition = "2 lá bài cá nhân được chia úp mặt xuống cho mỗi người chơi.",
            detail = "Hole cards không cho đối thủ thấy, kết hợp với board tạo thành 7 lá cuối. Range preflop được phân loại theo rank và quan hệ suit của 2 lá hole cards.",
            example = "As Kd là hole cards Ace-King offsuit (AKo)."
        ),
        "hand-rankings" to GlossaryText(
            name = "Hand Rankings",
            shortDefinition = "Thứ tự mạnh yếu của tay bài poker. Từ trên xuống dưới là royal flush > straight flush > four of a kind > full house > flush > straight > trips > two pair > one pair > high card.",
            detail = "Trong Hold'em lấy 2 lá hole cards của mình và board 5 lá, tổng 7 lá chọn ra 5 lá tốt nhất để so sánh. Tie (hòa) chỉ xảy ra khi best five hoàn toàn bằng điểm nhau và chia pot.",
            example = "Board là Ks Qd 7c 4h 2s và bài của tôi là Kh 3d thì tay bài là đôi K."
        ),
        "suited" to GlossaryText(
            name = "Suited",
            shortDefinition = "Tổ hợp mà 2 lá hole cards cùng suit. Trong ký hiệu gắn thêm 's'. Ví dụ: AKs, 76s.",
            detail = "Tay suited có 4 tổ hợp suit nên chiếm tổng 4 combo. Có flush draw và straight flush nên được đánh giá có giá trị tương đối cao hơn offsuit.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc — tổng 4 combo là AKs."
        ),
        "offsuit" to GlossaryText(
            name = "Offsuit",
            shortDefinition = "Tổ hợp mà 2 lá hole cards khác suit. Trong ký hiệu gắn thêm 'o'. Ví dụ: AKo, QJo.",
            detail = "Offsuit có lựa chọn suit 4×3=12 kiểu nên chiếm tổng 12 combo. Không có khả năng flush nên thường đánh giá yếu hơn suited, các offsuit mạnh (như AKo) là ngoại lệ được xem mạnh.",
            example = "Như As Kd khác suit thì là AKo và có 12 combo."
        ),
        "pocket-pair" to GlossaryText(
            name = "Pocket Pair",
            shortDefinition = "Tay bài mà 2 lá hole cards cùng rank. Ví dụ: 77, QQ, AA.",
            detail = "Pocket pair có 6 tổ hợp suit (chọn 4 combo) nên chiếm 6 combo. Ở flop có khả năng phát triển thành set, đôi cao được chơi mạnh như overpair.",
            example = "77 là tổng 6 combo như 7♠7♥, 7♦7♣ v.v., flop xuất hiện 7 thì thành set."
        ),
        "set" to GlossaryText(
            name = "Set",
            shortDefinition = "Pocket pair của mình gặp board card thành 3 lá cùng rank (trips từ pocket pair).",
            detail = "Phân biệt với trips được hoàn thành bằng một lá của mình cùng đôi trên board. Set đối thủ khó nhận ra, và thường được xem là tay mạnh ẩn hơn trips dùng đôi board.",
            example = "Hole cards của tôi 99, board 9♥ 4♣ 2♠ → set 9."
        ),
        "combo" to GlossaryText(
            name = "Combo",
            shortDefinition = "Đơn vị đếm số tổ hợp bài thực tế trong ký hiệu range. Toàn bộ deck chọn 2 lá trong 52 lá nên tổng cộng 1.326 combo.",
            detail = "169 loại tay (13 đôi + 78 suited + 78 offsuit) có số combo khác nhau: đôi 6 combo, suited 4 combo, offsuit 12 combo. 13×6 + 78×4 + 78×12 = 1.326.",
            example = "AA là 6 combo, AKs là 4 combo, AKo là 12 combo, toàn bộ AK là 16 combo."
        ),
        "range" to GlossaryText(
            name = "Range",
            shortDefinition = "Không phải một tay bài, mà là tập hợp mọi tay có thể chơi tại thời điểm đó. Ước lượng toàn bộ tay đối thủ có thể có thành 'range'.",
            detail = "Kỹ năng poker đến từ việc nhìn quan hệ giữa range đối thủ và range của mình chứ không phải thuộc lòng một tay của mình. Ma trận 13×13 của app này chính là công cụ trực quan hóa range, phân bố màu thể hiện tỷ lệ raise/call/fold.",
            example = "'BTN open range' chỉ toàn bộ khoảng top 30~45% tay có thể open từ vị trí button."
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Viết tắt của Voluntarily Put money In Pot. Tỷ lệ tự bỏ tiền vào pot ở preflop để tham gia pot.",
            detail = "Trường hợp check miễn phí ở BB hay blind bắt buộc không tính vào VPIP. Vì là tỷ lệ vào bằng call hoặc raise nên người chơi chặt có VPIP thấp, người loose có VPIP cao. VPIP % ở đầu tab tìm kiếm GTO của app là tỷ lệ tham gia của range spot đó.",
            example = "Nếu VPIP của BTN RFI range là 42% thì ở vị trí button nghĩa là vào pot với combo tương ứng 42% deck."
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Viết tắt của Pre-Flop Raise. Tỷ lệ raise ở preflop. Lấy VPIP trừ tỷ trọng call thì ra PFR.",
            detail = "Khoảng cách (Gap) giữa VPIP và PFR thể hiện khuynh hướng call. Calling station thì VPIP cao nhưng PFR thấp, người chơi aggressive thì khoảng cách hai cái hẹp.",
            example = "Người chơi VPIP 25%, PFR 20% nghĩa là phần lớn pot đã vào đều mở bằng raise."
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In. Hành động open raise đầu tiên trong pot chưa ai vào, hoặc range đó.",
            detail = "RFI range hoàn toàn khác theo từng position. UTG open chặt, BTN open rộng. Kịch bản 'RFI' trong tab tìm kiếm GTO của app là range open chủ động theo position và stack.",
            example = "BTN RFI lấy rộng đến khoảng top 40%, trong khi đó UTG RFI bắt đầu ở mức top 12%."
        ),
        "open-raise" to GlossaryText(
            name = "Open Raise",
            shortDefinition = "Hành động mở action đầu tiên bằng cách raise lớn hơn mức bet chuẩn (blind) khi pot chưa ai call.",
            detail = "Thông thường open khoảng 2~2.5BB. Open size cần áp dụng nhất quán cho toàn bộ range để đối thủ khó thu hẹp bài của mình.",
            example = "Với stack 100BB thống nhất BTN open là 2.5BB thì ở call có thể trộn chơi cả tay mạnh và yếu."
        ),
        "three-bet" to GlossaryText(
            name = "3-Bet",
            shortDefinition = "Re-raise sau open raise. Theo cách đếm bet là bet thứ ba tiếp nối 1-bet (BB) và 2-bet (open) nên gọi là 3-bet.",
            detail = "3-bet range được cấu thành bằng cách trộn tay value và tay bluff. Nếu đối thủ call rộng kiểu phòng thủ BB thì người 3-bet nắm thế chủ động từ IP, không phải IP thì tăng fold hơn call.",
            example = "BTN open 2.5BB thì 3-bet của BB thường raise với size khoảng 9~10BB."
        ),
        "four-bet" to GlossaryText(
            name = "4-Bet",
            shortDefinition = "Re-raise sau 3-bet. Thường từ open → 3-bet → 4-bet, là một trong những giai đoạn bet lớn nhất ở preflop.",
            detail = "4-bet range rất chặt (AA, KK, AKs v.v.). Xuất hiện 5-bet thì gần như là trận all-in. Khi stack nông thì 4-bet trở thành mức cam kết tương đương all-in trên thực tế.",
            example = "UTG open BTN 3-bet rồi UTG 4-bet thì phần lớn thu hẹp thành trận AA/KK/AKs."
        ),
        "squeeze" to GlossaryText(
            name = "Squeeze",
            shortDefinition = "Một người open và người khác call rồi phía sau chen vào 3-bet. Ý nghĩa là cùng lúc gây áp lực lên số tiền call của hai người chơi.",
            detail = "Squeeze gây gánh nặng cho cả phía opener và caller. Trong multiway pot, giảm số người bằng 3-bet thường có lợi hơn call, là kỹ thuật đại diện của lối chơi position cao cấp.",
            example = "UTG open, HJ call rồi BTN squeeze 3-bet cả những tay trung bình trở lên."
        ),
        "suited-connectors" to GlossaryText(
            name = "Suited Connectors",
            shortDefinition = "Tay cùng suit và rank liên tiếp. Ví dụ: 76s, T9s, JTs.",
            detail = "So với đôi thấp khả năng thắng khi flop trúng thấp hơn, nhưng có thể phát triển thành straight, flush, two pair nên equity realization tốt. Đặc biệt ở IP giá trị call tương đối cao.",
            example = "T9s trúng flop 8♥ 7♥ J♥ thì có thể phát triển đến nuts straight flush."
        ),
        "broadway" to GlossaryText(
            name = "Broadway",
            shortDefinition = "Tổng xưng các tay chứa rank cao T·J·Q·K·A. Cấu thành đoạn cao nhất của straight.",
            detail = "Tay Broadway tạo thành high card/one pair tương đối mạnh, chứa A thì còn có lợi thế kicker. Trong cộng đồng dùng để chỉ đoạn mạnh kiểu 'Broadway range'.",
            example = "KQo, JTo, ATs v.v. đều thuộc Broadway."
        ),
        "kicker" to GlossaryText(
            name = "Kicker",
            shortDefinition = "Lá bài cao còn lại quyết định thắng bại ở đoạn tay hòa nhau kiểu một đôi. Ví dụ: Đôi A mà lá thứ hai của tôi mạnh thì có lợi thế kicker.",
            detail = "Cùng một đôi cũng kicker cao hơn thì thắng. Kiểu như AK vs AQ khi ra đôi A, King kicker thắng Queen kicker. Tay dominated thường là trường hợp thua vì kicker hoặc lá cao thấp hơn đối thủ.",
            example = "Board A♠ 9♦ 4♣ 2♠ 7♥, bài của tôi A♥ K♦ vs đối thủ A♥ Q♦ → thắng bằng K kicker."
        ),
        "domination" to GlossaryText(
            name = "Domination",
            shortDefinition = "Quan hệ mà lá cao của tôi trùng với lá cao của đối thủ và kicker đối thủ mạnh hơn, mỗi khi đối thủ ra là mình thua.",
            detail = "Ví dụ: AQ của tôi vs AK của đối thủ. Ace ra càng nhiều thì cả hai đều thành đôi A nhưng thua ở kicker, Q ra thì phía AK dẫn trước thành two pair. Tay dominated bị cắt equity lớn nên khi call phải cẩn thận.",
            example = "K9s vs AKo (đối thủ), board ra K thì đối thủ thắng bằng đôi K + A kicker."
        ),
        "streets" to GlossaryText(
            name = "Streets",
            shortDefinition = "Giai đoạn tiến trình game. Theo thứ tự preflop → flop → turn → river, tổng năm đoạn gọi là street.",
            detail = "Mỗi khi một street kết thúc thì vòng bet đóng lại và mở lá board mới. Turn và river cũng gọi là Fourth Street, Fifth Street.",
            example = "'Bet ở turn' nghĩa là đã bet trong trạng thái board mở 4 lá."
        ),
        "preflop" to GlossaryText(
            name = "Pre-flop",
            shortDefinition = "Đoạn đầu tiên chỉ với hole cards mà bet, trước khi board mở.",
            detail = "Toàn bộ ma trận 13×13 trong tab GTO của app là quyết định preflop. Ở preflop đã chia chính xác range/raise/call/fold sẽ thua thì các street sau nhẹ nhàng hơn nhiều.",
            example = "Ở UTG fold 72o là quyết định đầu cơ bản của preflop."
        ),
        "flop" to GlossaryText(
            name = "Flop",
            shortDefinition = "Street thứ hai khi board 3 lá được mở cùng lúc.",
            detail = "Ở flop cần đọc texture: board wet đến mức nào, hai tông hay không, có đôi hay không. Ở board khô (dry board) bet nhỏ chủ yếu tay mạnh, ở board wet thì trộn cả value và draw.",
            example = "Flop khô như 7♦ 2♣ 4♠ thì bet nhỏ overpair, flop wet như J♥ T♥ 8♠ thì cần tiếp cận thận trọng hơn."
        ),
        "board-texture" to GlossaryText(
            name = "Board Texture",
            shortDefinition = "Tính cách của board. Quan điểm đọc board theo khô (dry) hay wet, suit trùng nhau hay không, có đôi hay không v.v.",
            detail = "Texture quyết định ai có thể bet mạnh hơn. Ví dụ: Trong raised pot board khô có lợi cho preflop aggressor, board wet có xu hướng range của caller mạnh lên.",
            example = "A♠ 7♦ 2♣ (khô) thì Ace range mạnh, 9♥ 8♥ 7♣ (wet) thì straight/flush draw nhiều lên."
        ),
        "turn" to GlossaryText(
            name = "Turn",
            shortDefinition = "Đoạn board lá thứ 4 sau flop được mở. Còn gọi là Fourth Street.",
            detail = "Turn là điểm số out còn lại giảm một nửa. Draw lúc flop dùng quy tắc 2·4 nhân ×4 thì từ turn phải tính ×2. Overcard mạnh lên và ý nghĩa showdown value lớn hơn.",
            example = "Flop flush draw 9 out thì ở turn vẫn 9 out, nhưng xác suất đến river nhìn ×2 chứ không phải ×4."
        ),
        "river" to GlossaryText(
            name = "River",
            shortDefinition = "Đoạn lá board thứ 5 và cuối cùng được mở. Bet street này kết thúc thì đi sang showdown.",
            detail = "River không còn board bổ sung nên là đoạn tính chính xác tỷ lệ bluff/call dựa trên toàn bộ range đối thủ. Tab 'River Solver' của app chính là đoạn này được tính bằng CFR+.",
            example = "Ở river bet 75% pot thì đối thủ theo tiêu chuẩn MDF phải phòng thủ tối thiểu khoảng 57% range mới không lỗ."
        ),
        "c-bet" to GlossaryText(
            name = "Continuation Bet",
            shortDefinition = "Người aggressor cuối cùng ở preflop (raiser) tiếp tục bet ở flop.",
            detail = "C-bet là kỹ thuật nối thế chủ động preflop sang postflop. Trộn cả bluff cùng value range để mỗi lần đối thủ call đều có thể tạo pot lớn về sau và tiếp tục gây áp lực.",
            example = "BTN open raise rồi flop ra A♦ 7♣ 2♠ thì BTN tiếp tục bet là c-bet."
        ),
        "barrel" to GlossaryText(
            name = "Barrel",
            shortDefinition = "Sau c-bet bet tiếp ở turn là 'double barrel', bet đến river là 'triple barrel'.",
            detail = "Barrel là áp lực liên tục thu hẹp calling range của đối thủ. Board càng mạnh càng tăng tỷ lệ value, chỉ khi đáng sợ mới trộn bluff như vậy thiết kế. Bet ba lần mù quáng là lỗi phổ biến.",
            example = "Liên tục bet từ flop c-bet → turn barrel → river bluff là triple barrel."
        ),
        "semi-bluff" to GlossaryText(
            name = "Semi-bluff",
            shortDefinition = "Bet/raise bằng tay draw hiện đang thua nhưng có khả năng tốt lên.",
            detail = "Semi-bluff thắng bằng hai cách: đối thủ fold, hoặc street tiếp theo tay hoàn thành. Flush/straight draw là đại diện.",
            example = "Ở turn raise bằng flush draw thì đối thủ có thể fold, hoặc đến river hoàn thành mà thắng."
        ),
        "bluff" to GlossaryText(
            name = "Bluff",
            shortDefinition = "Lối chơi hiện tay không thắng được nhưng bet/raise như thể tay mạnh để khiến đối thủ fold.",
            detail = "Bluff dựa trên khả năng fold của đối thủ (khi không có tay đáng call) và story của bet của mình làm căn cứ. Không phải bet vô tội vạ mà thiết kế khớp tỷ lệ với value range.",
            example = "Ở river tay của tôi chỉ có high card nhưng chỉ bluff ở đoạn board texture làm tôi trông mạnh."
        ),
        "value-bet" to GlossaryText(
            name = "Value Bet",
            shortDefinition = "Bet bằng tay được cho là đang thắng để dụ đối thủ call.",
            detail = "Mục đích value bet là làm lớn pot. Bet quá lớn tay yếu sẽ fold mất value, quá nhỏ thì không rút được giá trị tối đa. Dự đoán calling range của đối thủ để định size.",
            example = "Khi straight hoàn thành, nhìn phạm vi two pair/set đối thủ có thể call rồi bet 75% pot."
        ),
        "float" to GlossaryText(
            name = "Float",
            shortDefinition = "Ở IP call c-bet rồi không raise ngay mà call với ý định giành thế chủ động ở street tiếp theo.",
            detail = "Floating nghĩa là 'call với kế hoạch tiếp tục bluff ở street tiếp theo'. Chủ yếu float bằng middle pair có showdown value hoặc backdoor draw. Ở OOP ít dùng.",
            example = "Ở flop BTN c-bet HJ call bằng middle pair, turn đối thủ check thì lúc đó nhắm bluff."
        ),
        "donk-bet" to GlossaryText(
            name = "Donk Bet",
            shortDefinition = "Ở postflop người chơi OOP bet trước, trước khi đến lượt aggressor preflop (IP).",
            detail = "Trái với tên gọi donk bet không phải lỗi. Trên một số board texture khi OOP range mạnh hơn (ví dụ raised pot của đối thủ, board wet) tồn tại lối chơi solver chủ động bet trước.",
            example = "Flop J♥ T♥ 8♠ mà BB đã call thì BB donk bet trước như vậy."
        ),
        "probe-bet" to GlossaryText(
            name = "Probe Bet",
            shortDefinition = "Sau khi flop IP check hoặc đối thủ pass, đến turn bet trước để kiểm tra range đối thủ.",
            detail = "Probe bet trộn tay showdown value yếu hoặc bluff để công kích đoạn đối thủ check ở turn. Dùng khi thiết kế thế chủ động turn cùng cặp với floating.",
            example = "Sau flop check-check thì IP probe bet ở turn, các tay yếu trong calling range đối thủ sẽ fold."
        ),
        "check-raise" to GlossaryText(
            name = "Check-raise",
            shortDefinition = "Action check xong raise theo bet của đối thủ. Dùng được cả value trap và bluff.",
            detail = "Check-raise tạo ấn tượng mạnh cho đối thủ nhưng dễ mất thế chủ động các street sau nên thiết kế range quan trọng. Check-3bet của BB preflop cũng là một dạng check-raise.",
            example = "Flop check xong raise theo c-bet đối thủ thì có thể trộn cả tay mạnh và semi-bluff draw."
        ),
        "draw" to GlossaryText(
            name = "Draw",
            shortDefinition = "Tay chưa hoàn thành hiện tại nhưng có thể mạnh lên bằng lá tiếp theo.",
            detail = "Draw đại diện: flush draw (4 lá cùng suit, 9 out), open-ended straight draw (OESD, hai đầu out 8 lá), gutshot (out trong 4 lá). Draw là căn cứ cho call/semi-bluff/float.",
            example = "Board J♥ 9♥ 4♣, bài của tôi A♥ K♥ thì là flush draw hoàn thành flush bằng một lá heart ở turn/river."
        ),
        "backdoor" to GlossaryText(
            name = "Backdoor",
            shortDefinition = "Draw phải trúng cả turn và river hai lá mới hoàn thành. Turn chỉ trúng một lá thì xác suất 'backdoor' không thực hiện.",
            detail = "Backdoor flush/straight căn cứ call ở flop yếu nhưng turn thành backdoor thì thành căn cứ cho river barrel bluff. Là một trong những lý do của floating.",
            example = "Tình huống flop có 2 lá heart mà turn heart rơi thì có thể lên kế hoạch river bluff khi đối thủ check."
        ),
        "overpair" to GlossaryText(
            name = "Overpair",
            shortDefinition = "Pocket pair cao hơn rank cao nhất trên board. Ví dụ: Board K♦ 9♣ 4♠ thì AA.",
            detail = "Overpair ở flop rất mạnh nhưng turn/river overcard chồng chất thì giá trị giảm. 'Underpair' chỉ pocket pair thấp hơn lá cao của board.",
            example = "Pocket 99 với flop K♦ 9♣ 4♠ thì tôi là set, và pocket KK trở thành overpair."
        ),
        "nut" to GlossaryText(
            name = "The Nuts",
            shortDefinition = "Tay mạnh nhất có thể tạo được trên board hiện tại. Chỉ tay tối đa có thể thắng.",
            detail = "Nuts thay đổi theo cấu thành board. Board đã hoàn thành flush thì pocket pair không phải nuts, tay có flush cao nhất trở thành nuts. Cũng gọi là 'nuts'.",
            example = "Board A♠ K♠ Q♠ J♠ người chơi có T♠ là nuts với royal flush."
        ),
        "made-hand" to GlossaryText(
            name = "Made Hand",
            shortDefinition = "Tay đã hoàn thành (đôi trở lên) có thể showdown ngay bây giờ. Khái niệm đối lập với draw.",
            detail = "Made hand là tay đấu bằng giá trị hiện tại, draw là tay đấu bằng giá trị tương lai. Trong quyết định postflop phân biệt này là điểm xuất phát chọn call/bet.",
            example = "Board Ks Qd 7c tay có K là made hand đôi K, J♠ T♠ là straight draw."
        ),
        "equity" to GlossaryText(
            name = "Equity",
            shortDefinition = "Phần của mình trong pot khi đi đến showdown. Thường biểu hiện bằng tỷ lệ thắng (%).",
            detail = "Equity là giá trị chia cả phần hòa. Ví dụ: AA vs KK preflop all-in là equity khoảng AA 82% : KK 18%. Tab mô phỏng tỷ lệ thắng của app tính phần này bằng Monte Carlo.",
            example = "Pot là 100 mà equity của tôi là 60% thì phần của mình trong pot này theo kỳ vọng là 60."
        ),
        "simulator" to GlossaryText(
            name = "Monte Carlo",
            shortDefinition = "Phương pháp lặp mô phỏng ngẫu nhiên để ước lượng equity. Nếu board card chưa định thì quay phần còn lại ngẫu nhiên để xấp xỉ tỷ lệ thắng.",
            detail = "Tab mô phỏng tỷ lệ thắng của app mặc định quay 500.000 trial để giảm sai số, khi không có native C++ thì thực hiện cùng phép tính bằng JVM fallback (hoạt động giống nhau trên desktop QA).",
            example = "Nếu mô phỏng range AsKd vs QQ+ 50 vạn lần thì equity phía AK hội tụ quanh mức khoảng 35~40%."
        ),
        "pot-odds" to GlossaryText(
            name = "Pot odds",
            shortDefinition = "Tỷ lệ pot có thể thu được nhờ call so với số tiền cần call. Equity của mình cao hơn tỷ lệ này thì call có lợi về EV.",
            detail = "Công thức: equity cần thiết = số tiền call / (pot + bet đối thủ + call của mình). Ví dụ: Pot 100, đối thủ bet 50 → cần call 50 nên equity cần thiết là 50/(100+50+50)=25%. Xác suất draw của mình cao hơn 25% thì call.",
            example = "Pot 90 đối thủ bet 30 → equity cần thiết 30/(90+30+30)=20%. Draw 9 out ở turn khoảng 19% nên call/fold ở ranh giới."
        ),
        "outs" to GlossaryText(
            name = "Outs (Rule of 2 and 4)",
            shortDefinition = "Số lá bài hoàn thành draw (out). Ở flop tính xấp xỉ tỷ lệ thắng (%) bằng out×4, ở turn out×2.",
            detail = "Flush draw 9 out ở flop hoàn thành khoảng 36%, ở turn khoảng 18%. Đây là xấp xỉ cho số lá còn lại hai lá/một lá, dùng khi so với pot odds để phán đoán nhanh call hay không.",
            example = "Open-ended straight draw (8 out) tỷ lệ thắng ở flop khoảng 32%, nên trong pot equity cần thiết 25% thì call có lợi."
        ),
        "expected-value" to GlossaryText(
            name = "EV",
            shortDefinition = "Giá trị thể hiện mỗi lựa chọn trung bình dài hạn kiếm được hay mất bao nhiêu. Lặp lại lựa chọn EV dương (+) cuối cùng sẽ có lợi.",
            detail = "EV = (xác suất thắng × số tiền thắng) − (xác suất thua × số tiền mất). Mọi action của GTO và solver cuối cùng đều biểu diễn thành lựa chọn tối đa hóa/cân bằng EV.",
            example = "Call với xác suất 60% thắng 100 và 40% mất 50 thì EV là 0.6×100 − 0.4×50 = +40."
        ),
        "mdf" to GlossaryText(
            name = "MDF",
            shortDefinition = "Tần suất tối thiểu phải duy trì call ở mức tỷ lệ này trở lên đối với bet của đối thủ mới không bị bluff vô hiệu hóa.",
            detail = "Công thức: MDF = pot / (pot + bet đối thủ). Ví dụ: Pot 100 đối thủ bet 100 → MDF 50%, tức phải call hơn một nửa range. Phòng thủ ít hơn thế này thì đối thủ dùng bất kỳ tay nào cũng kiếm lợi bằng auto-bluff.",
            example = "Pot 100, đối thủ bet 75 → MDF ≈ 57%. Phải giữ 57% gồm cả các tay yếu ở đáy calling range."
        ),
        "spr" to GlossaryText(
            name = "SPR",
            shortDefinition = "Giá trị chia effective stack cho pot hiện tại. Thể hiện stack sâu đến mức nào so với pot.",
            detail = "SPR thấp (ví dụ 3 trở xuống) dễ commit bằng tay mạnh, SPR cao (10 trở lên) thì chơi chậm chủ yếu bằng các tay bài lớn (set, two pair, straight). Độ sâu stack spot preflop (như 25BB) cũng ảnh hưởng SPR.",
            example = "Effective stack 200, pot 40 thì SPR=5. Trước khi tạo pot lớn sau flop cần xem kỹ độ mạnh tay hơn."
        ),
        "effective-stack" to GlossaryText(
            name = "Effective Stack",
            shortDefinition = "Phía nhỏ hơn trong hai stack của hai người chơi. Quyết định số tiền tối đa thực tế có thể đấu.",
            detail = "Stack của tôi là 200 mà đối thủ là 50 thì effective stack là 50. Equity, EV all-in, SPR đều phải tính theo tiêu chuẩn effective stack mới chính xác.",
            example = "Trong trận 100BB đấu 30BB phải đọc preflop range với effective stack 30BB."
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal. Chiến lược cân bằng không lỗ dù đối thủ đối phó thế nào. Khớp tỷ lệ bluff và value tạo trạng thái không thể vô hiệu hóa.",
            detail = "GTO không phải 'đáp án luôn phải theo' mà là chiến lược đảm bảo tối thiểu không mất kỳ vọng dù đối thủ dùng cách nào đối chọi chiến lược của mình. Range của app và kết quả solver CFR+ là xấp xỉ của giải pháp cân bằng này.",
            example = "Ở river trộn value và bluff theo tỷ lệ nhất định thì dù đối thủ call nhiều hay ít tôi vẫn duy trì EV đã thiết kế."
        ),
        "solver" to GlossaryText(
            name = "Solver",
            shortDefinition = "Chương trình tính giải cân bằng GTO ở spot cụ thể. Bằng mô phỏng lặp (CFR+) tìm tần suất bet/call/fold của mỗi tay.",
            detail = "Tab 'River Solver' của app nhập board 5 lá và range hai phía để tìm nghiệm xấp xỉ CFR+. Kết quả solver dùng làm giá trị tham khảo cho tần suất và EV gần cân bằng chứ không phải 'luôn làm thế này'.",
            example = "Board Ks Qd 7c 4h 2s, pot 18 khi OOP bet 75% là nghiệm solver, là đầu ra mặc định của tab river app này."
        ),
        "river-solver" to GlossaryText(
            name = "River Solver",
            shortDefinition = "Solver chuyên dùng spot river. Trong trạng thái board 5 lá cố định tính tần suất bet/call/fold và EV của hai range.",
            detail = "River không còn lá nào mở nữa nên game gần constant-sum. EV range OOP + EV range IP = kích thước pot phải đúng, điều này cũng dùng để kiểm chứng tính nhất quán solver.",
            example = "Spot river pot 18 tổng EV hai range gần 18 thì tính toán nhất quán."
        ),
        "mixed-strategy" to GlossaryText(
            name = "Mixed Strategy",
            shortDefinition = "Chiến lược phân bổ action theo xác suất như cùng một tay khi thì bet khi thì check v.v.",
            detail = "Màu chia ô ma trận của app hay tần suất solver chính là mix. Ví dụ chia AKs thành 70% raise·30% call thì đối thủ khó đặc định tay của mình và EV cũng cân bằng.",
            example = "Chia QQ ở spot 3-bet thành 60% 3-bet·40% call là mixed strategy."
        ),
        "blockers" to GlossaryText(
            name = "Blockers",
            shortDefinition = "Hiệu quả lá bài của mình làm giảm số combo tay mạnh (hoặc tay call yếu) của đối thủ. Là căn cứ cho bluff và call.",
            detail = "Ví dụ: Trên board có A mà tôi cầm A thì combo A của đối thủ giảm nên bluff dễ thành công hơn. Ngược lại chặn tay đối thủ sẽ call thì xác suất bluff catch giảm xuống.",
            example = "Trong river bluff nếu tôi cầm các lá A đại diện cho calling range đối thủ thì tỷ lệ thành công bluff tăng lên."
        ),
        "equity-realization" to GlossaryText(
            name = "Equity Realization",
            shortDefinition = "Tỷ lệ equity của mình thực tế dẫn đến showdown/giành pot. Tỷ lệ thực hiện thay đổi theo position và khả năng chơi.",
            detail = "Dù raw equity giống nhau nhưng ở OOP đối thủ khiến mình bỏ pot hoặc chặn draw nên tỷ lệ thực hiện giảm. Float và raise là phương tiện nâng tỷ lệ thực hiện.",
            example = "Cùng equity 55% nhưng ở IP thực hiện được phần lớn, còn ở OOP chỉ thực hiện 70% chẳng hạn."
        ),
        "showdown-value" to GlossaryText(
            name = "Showdown Value",
            shortDefinition = "Mức độ có thể thắng khi đi đến cuối mà không bet. Chỉ các tay như đôi yếu chỉ thắng đến showdown.",
            detail = "Tay có showdown value có thể lặng lẽ thắng bằng check-call nhưng bet lớn sẽ chỉ giữ lại tay mạnh hơn mà lỗ. Ngược lại dễ nhầm với bluff catcher.",
            example = "Board A Q 7 4 2 đôi K (middle pair) có showdown value nên check-call chủ yếu là đáp án đúng."
        ),
        "bluff-catcher" to GlossaryText(
            name = "Bluff Catcher",
            shortDefinition = "Tay chỉ thắng được bluff của đối thủ. Chỉ tay showdown yếu làm căn cứ call ở river.",
            detail = "Bluff catcher thắng đoạn bluff đối thủ nhưng thua hết đoạn value. Vì vậy phải phán đoán chỉ bằng việc 'call bao nhiêu lần' xét pot odds và MDF. Không phải luôn call bằng cảm tính.",
            example = "Pot 100 đối thủ river bet 50 mà MDF là 67% thì đoạn trên của bluff catcher call và đoạn dưới fold."
        ),
        "tilt" to GlossaryText(
            name = "Tilt",
            shortDefinition = "Trạng thái lặp lại quyết định tệ hơn bình thường do dao động cảm xúc như chuỗi thua, bad beat v.v.",
            detail = "Tilt là vấn đề quản lý chứ không phải vấn đề kỹ năng. Các quy tắc như stop-loss (ví dụ nghỉ khi lỗ nhất định), giới hạn thời gian session, ôn lại quyết định không liên quan kết quả làm giảm tilt.",
            example = "Sau khi thua liên tiếp lặp lại call thái quá bằng tay dominated là điển hình của tilt."
        ),
        "bad-beat" to GlossaryText(
            name = "Bad Beat",
            shortDefinition = "Việc bị lật ngược mà thua trong tình huống áp đảo có lợi. Về xác suất hiếm nhưng cảm nhận thua lớn.",
            detail = "Bad beat không phải kết quả của lối chơi đúng. Kỳ vọng dài hạn vẫn đúng nên không được đánh giá quyết định chỉ bằng kết quả (lỗi 'resulting'). Ôn lại tay phải phán đoán bằng EV tại thời điểm quyết định hơn là kết quả.",
            example = "Kiểu như AA vs 22, board rơi hai lá 2 để pocket two thắng, bị lật ngược ở equity 95:5 là bad beat."
        ),
        "cooler" to GlossaryText(
            name = "Cooler",
            shortDefinition = "Tình huống cả hai đều tay rất mạnh nên không thể tránh mà mất pot lớn. Cũng biểu hiện là 'cold deck'.",
            detail = "Cooler là tình huống cấu trúc không liên quan lỗi chơi. Trận AA vs KK, set vs set cao hơn, flush vs flush cao hơn là đại diện. Cooler không có cách ngăn, chỉ có thể tích lũy EV dài hạn.",
            example = "KK của tôi vs AA đối thủ gặp nhau all-in preflop thì dù cả hai đều chơi tốt một phía vẫn dính cooler."
        ),
        "call-station" to GlossaryText(
            name = "Calling Station",
            shortDefinition = "Slang gắn cho kiểu người chơi chỉ call quá thường xuyên, quá yếu. Dễ bị tổn thương bởi value bet nhưng lại không dễ fold trước bluff.",
            detail = "Đối phó calling station thì giảm bluff và bet value dày hơn một chút (gồm cả thin value) là chính thống. Mẫu VPIP cao nhưng PFR thấp là điển hình.",
            example = "Thay vì bỏ river bluff thì khi mình thắng bet lớn để dụ call là công lược calling station."
        ),
        "protection" to GlossaryText(
            name = "Protection",
            shortDefinition = "Bet để bảo vệ tay đang thắng nhưng có nhiều out có thể lật ngược. Mục đích là bắt draw đối thủ trả giá.",
            detail = "Protection không phải là 'tạo điều kiện để tay tốt hơn call' mà là bet phòng thủ không cho draw yếu hoàn thành miễn phí. Tuy nhiên không phải lúc nào cũng có lợi, solver hiện đại thay bằng thiết kế tỷ lệ value và bluff để giải thích.",
            example = "Top pair trên board flush draw dùng bet vừa phải làm pot odds của draw đối thủ tệ đi."
        ),
        "implied-odds" to GlossaryText(
            name = "Implied Odds",
            shortDefinition = "Phần thưởng thực tế của một call khi tính cả khả năng thắng thêm nhiều chip từ đối thủ ở các street tiếp theo sau khi call.",
            detail = "Pot odds chỉ nhìn pot hiện tại, còn implied odds cộng thêm số tiền có thể thu được khi thắng ở các street tương lai. Khi set mining hay call draw, nếu trúng set/flush mà thắng được toàn bộ stack đối thủ thì call có thể có lợi hơn cả pot odds hiện tại.",
            example = "Trong tình huống set draw cần call 25 vào pot 100, nếu trúng thì thắng được stack 300 của đối thủ thì call tính cả implied odds là hợp lý."
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "Reverse Implied Odds",
            shortDefinition = "Tình huống draw hoàn thành vẫn thua tay mạnh hơn của đối thủ và ngược lại mất nhiều hơn. Trái ngược với implied odds.",
            detail = "Flush draw thấp hay straight draw thấp dù hoàn thành vẫn có thể đối thủ có flush/straight cao hơn. Reverse implied odds lớn thì dù pot odds hiện tại trông vừa nhưng call vẫn lỗ.",
            example = "Ví dụ reverse implied odds là trên board J♥ T♥ 8♠ call bằng heart draw thấp nhưng river rơi heart thì đối thủ có flush cao hơn."
        ),
        "bet-sizing" to GlossaryText(
            name = "Bet Sizing",
            shortDefinition = "Kỹ thuật định số tiền bet phù hợp tình huống. Cùng một tay nhưng theo size mà phân bố call/fold của đối thủ khác nhau.",
            detail = "Solver thường nghĩ về range đối thủ theo vài size chuẩn (ví dụ 33%, 75%, 125% pot). Áp dụng size nhất quán cho toàn bộ range thì đối thủ khó thu hẹp tay của mình.",
            example = "Luôn thống nhất open raise là 2.5BB thì dù trộn tay mạnh và bluff, đối thủ cũng không đọc được."
        ),
        "overbet" to GlossaryText(
            name = "Overbet",
            shortDefinition = "Bet với số tiền lớn hơn pot. Thường gọi mức từ 125% pot trở lên là overbet.",
            detail = "Overbet tối đa hóa fold equity để gây áp lực lên range trung bình của đối thủ. Thường dùng ở river khi có nut advantage, và để lại cho đối thủ quyết định khó khăn là call/fold.",
            example = "Điển hình là ở river khi mình có nhiều tay mạnh nhất có thể tạo được mà range đối thủ yếu thì bet 150% pot."
        ),
        "pot-control" to GlossaryText(
            name = "Pot Control",
            shortDefinition = "Lối chơi ngăn pot lớn lên bằng tay có showdown value nhưng còn lửng lơ để tạo pot lớn.",
            detail = "Giữ pot nhỏ bằng check back hay bet nhỏ thì có thể tránh thua pot lớn trước đối thủ có tay mạnh. Dùng cho tay kiểu middle pair có thể thắng nhưng gánh nặng khi call bet lớn.",
            example = "Ở turn dùng tay middle pair của mình để check giữ pot nhỏ là pot control."
        ),
        "thin-value" to GlossaryText(
            name = "Thin Value",
            shortDefinition = "Value bet lấy mỏng. Bet value nhỏ chỉ khi xác suất thắng cao nhưng nếu đối thủ call thì phần lớn là tay mạnh hơn.",
            detail = "Thin value là bet nhắm cả calling range yếu của đối thủ làm đối tượng. Quá thường xuyên sẽ lặp lại thua trước bluff catcher, quá ít lại bỏ lỡ lợi nhuận. Solver thiết kế mỏng phần đáy của value range để cân bằng.",
            example = "Ở river dùng top pair chỉ bet 25% pot để buộc đối thủ bluff catcher và đôi yếu call là thin value."
        ),
        "hero-call" to GlossaryText(
            name = "Hero Call",
            shortDefinition = "Call dựa trên trực giác và phân tích đối thủ, dùng tay còn lửng lơ về toán học để call số tiền lớn bắt bluff.",
            detail = "Hero call chỉ hợp lý khi có quan sát đối thủ thường xuyên bluff. Theo tiêu chuẩn GTO là tay biên nằm trong tần suất call, nhưng thực chiến thì đọc khuynh hướng đối thủ là cốt lõi.",
            example = "Call trước bet lớn ở river bằng tay mức high card để bắt bluff liên tục của đối thủ là hero call."
        ),
        "range-advantage" to GlossaryText(
            name = "Range Advantage",
            shortDefinition = "Lợi thế đến từ trạng thái có range nhìn chung mạnh hơn đối thủ như preflop aggressor.",
            detail = "Aggressor ở flop có nhiều tay mạnh hơn đối thủ nên có thể bet thường xuyên hơn/lớn hơn. Cùng với khái niệm đối ngược là nut advantage (tỷ lệ sở hữu tay mạnh nhất) trở thành căn cứ cho sizing của solver.",
            example = "Sau BTN open mà flop ra A K 2 thì trong BTN range có nhiều AK nên có range advantage hơn BB."
        ),
        "nut-advantage" to GlossaryText(
            name = "Nut Advantage",
            shortDefinition = "Mức lợi thế có nhiều tay mạnh nhất (nuts) có thể tạo được trên board hơn đối thủ.",
            detail = "Nut advantage lớn thì có thể gây áp lực lên đối thủ bằng bet size lớn hay overbet, nhỏ thì cân bằng bằng size nhỏ hay check. Solver nhìn chỉ số này để chọn size.",
            example = "Trên board monotone nếu xác suất có flush cao hơn đối thủ thì nut advantage ở phía mình."
        ),
        "range-narrowing" to GlossaryText(
            name = "Range Narrowing",
            shortDefinition = "Quá trình thu hẹp range đối thủ mỗi khi thấy action (call/raise/fold) của đối thủ.",
            detail = "Mọi action đều cung cấp thông tin. Đối thủ call thì còn lại tay yếu và draw mạnh, raise thì còn lại đoạn mạnh chẳng hạn. Càng thu hẹp range thì độ chính xác quyết định sau đó càng tăng.",
            example = "Đối thủ 3-bet thì range đó thu hẹp thành premium và một phần bluff."
        ),
        "polarized-range" to GlossaryText(
            name = "Polarized Range",
            shortDefinition = "Range chỉ cấu thành bằng tay value mạnh và bluff. Hầu như không có tay trung bình.",
            detail = "Range polarized hợp với bet lớn. Đối thủ phải call tay mạnh và fold tay yếu, nhưng vì không có tay trung bình nên có thể dồn quyết định về một phía. 4-bet range là điển hình.",
            example = "4-bet range chỉ có AA/KK/AKs và một phần bluff nên là range polarized điển hình."
        ),
        "merged-range" to GlossaryText(
            name = "Merged Range",
            shortDefinition = "Range liền mạch không đứt đoạn từ tay mạnh đến tay trung bình.",
            detail = "Range merged hợp với lối chơi bet nhỏ hay call là chủ yếu. Tay trung bình cũng có thể thắng nên khiến đối thủ khó chỉ bluff, và bản thân cũng có thể tiếp tục chơi bằng nhiều loại tay khác nhau.",
            example = "Range phòng thủ BB thường liền mạch kiểu merged từ đôi yếu đến broadway."
        ),
        "equity-denial" to GlossaryText(
            name = "Equity Denial",
            shortDefinition = "Bet để draw của đối thủ không hoàn thành miễn phí, ngăn đối thủ hiện thực hóa equity.",
            detail = "Cho đối thủ có draw lá miễn phí thì equity của đối thủ sẽ được hiện thực nguyên vẹn. Bet để buộc call hoặc fold có thể cắt equity của đối thủ. Khái niệm tương tự protection nhưng được giải thích từ góc nhìn equity.",
            example = "Trên board flush draw dùng top pair bet làm pot odds của draw đối thủ tệ đi là equity denial."
        ),
        "multiway" to GlossaryText(
            name = "Multiway Pot",
            shortDefinition = "Trạng thái từ 3 người trở lên tham gia một pot. Khác với heads-up, range của các đối thủ chồng lên nhau nên lối chơi khác đi.",
            detail = "Ở multiway vì đối thủ nhiều nên giá trị tay mạnh tăng lên nhưng bluff khó thành công. Lối chơi nhắm pot lớn nếu trúng kiểu set mining, và floating khi position tốt mới tỏa sáng.",
            example = "Ở multiway pot kiểu UTG open, HJ call, BTN call thì khó dùng one pair để tạo pot lớn."
        ),
        "heads-up" to GlossaryText(
            name = "Heads-Up",
            shortDefinition = "Cuộc đối đầu chỉ với 2 người chơi. Hoặc tình huống pot còn lại chỉ 2 người.",
            detail = "Ở heads-up cấu trúc blind và khái niệm position thay đổi nên hầu như mọi tay đều là đối tượng để chơi. Button thay phiên nhau đóng blind, và ở postflop BTN là IP, BB là OOP.",
            example = "Tournament còn lại chỉ 2 người thì trở thành giai đoạn heads-up chơi rộng mọi tay."
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "Phép tính mô hình hóa giá trị chip thay đổi theo cấu trúc payout trong tournament. Phân biệt chip EV và EV tiền thật.",
            detail = "Cuối tournament tỷ lệ quy đổi 1 chip thành tiền thưởng thực tế liên tục thay đổi. Vì vậy ở final table cả all-in có lợi chút ít cũng có thể EV âm vì áp lực bubble (ICM pressure).",
            example = "Ở bubble với stack lớn thì call dễ, nhưng với stack trung bình bị loại là mất tiền thưởng thì cùng một call có thể lỗ theo ICM."
        ),
        "bubble" to GlossaryText(
            name = "Bubble",
            shortDefinition = "Giai đoạn ngay trước số người được trả thưởng trong tournament. Bubble vỡ thì mọi người còn lại đều được bảo đảm tiền thưởng.",
            detail = "Ở bubble chi phí bị loại lớn nên chơi chặt hơn, stack lớn lợi dụng điều này để gây áp lực. Là đoạn ICM quan trọng nhất.",
            example = "Ngay cả khi còn 101 người cho 100 suất thưởng, chip leader cũng có thể gây áp lực preflop bằng cả tay yếu."
        ),
        "variance" to GlossaryText(
            name = "Variance",
            shortDefinition = "Tính biến động cho thấy kết quả dao động lớn đến mức nào không liên quan kỹ năng.",
            detail = "Dù EV dương thì kết quả ngắn hạn cũng lên xuống lớn vì variance. Game variance càng lớn càng hội tụ về trung bình ở mẫu dài, nên không được phán đoán kỹ năng chỉ bằng kết quả ngắn.",
            example = "Tournament hay all-in có variance lớn hơn cash game nên chuỗi thua có thể kéo dài."
        ),
        "bankroll" to GlossaryText(
            name = "Bankroll Management",
            shortDefinition = "Kỹ thuật quản lý vốn chơi (bankroll) theo stake và bảo toàn vốn.",
            detail = "Bankroll ít so với stake thì có thể phá sản không liên quan kỹ năng. Thường khuyến nghị tối thiểu 20~30 buy-in trở lên, tournament variance lớn thì cần nhiều hơn.",
            example = "Chỉ với bankroll 2.000.000 won mà chơi game buy-in 100.000 won thì khó chịu được variance."
        ),
        "downswing" to GlossaryText(
            name = "Downswing",
            shortDefinition = "Đoạn đi xuống khi kết quả liên tục xấu trái với kỳ vọng.",
            detail = "Downswing thường là kết quả của variance chứ không phải kỹ năng giảm. Thời kỳ này hạ stake và tăng tần suất ôn lại là chuẩn tắc, đánh theo cảm xúc sẽ dẫn đến tilt.",
            example = "Đoạn mất 10 buy-in khi all-in EV liên tục xui xẻo là downswing."
        ),
        "regular" to GlossaryText(
            name = "Regular (Reg)",
            shortDefinition = "Cách gọi người chơi quen thuộc có kỹ năng thường xuyên xuất hiện ở cùng một game.",
            detail = "Đối đầu giữa các regular thì balance và đọc đối thủ quan trọng. Vì thu hẹp range của nhau mà chơi nên so với fish thì khó kiếm EV hơn.",
            example = "Các regular ở bàn high stake đã thuộc lòng tần suất 3-bet và tần suất bluff của nhau."
        ),
        "fish" to GlossaryText(
            name = "Fish",
            shortDefinition = "Slang chỉ người chơi kỹ năng thiếu nên dễ dàng đưa EV cho đối thủ.",
            detail = "Fish chơi range rộng, call nhiều và lặp lại sai lầm lớn. Đối phó fish thì giảm bluff và lặp lại value dày (công lược đối thủ yếu) là cốt lõi lợi nhuận.",
            example = "Calling station call mọi tay là kiểu fish điển hình."
        ),
        "nit" to GlossaryText(
            name = "Nit",
            shortDefinition = "Kiểu người chơi chỉ chơi quá chặt nên hầu như không bluff.",
            detail = "Nit chỉ chơi tay mạnh nên range đối thủ hẹp và dễ dự đoán. Ngược lại bỏ bluff vào thì phần lớn fold nên trước mắt có lợi, nhưng nit đấu nit thì pot nhỏ lại.",
            example = "Bet lớn vào nit có VPIP 8% thì phần lớn sẽ fold."
        ),
        "punt" to GlossaryText(
            name = "Punt",
            shortDefinition = "Thực hiện lối chơi sai lầm lớn rõ ràng là lỗ. Biểu hiện là 'punt'.",
            detail = "Punt chỉ call mất EV lớn hay bluff liều lĩnh. Thường xuất hiện trong trạng thái tilt, và là pattern cần sửa đầu tiên khi ôn lại.",
            example = "Ở river dùng tay air chẳng đọc được gì để bluff overbet lớn là punt."
        )
    )
}
