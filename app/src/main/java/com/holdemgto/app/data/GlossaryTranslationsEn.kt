package com.holdemgto.app.data

object GlossaryTranslationsEn {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "Texas Hold'em",
            shortDefinition = "Each player receives 2 hole cards, and a shared board of 5 community cards is revealed. Hands are decided by the best 5-card combination from your 2 cards plus the 5 board cards, for 7 cards total.",
            detail = "The streets proceed in order: pre-flop, then flop (3 board cards), turn (4 board cards), and river (5 board cards). At the end, remaining players reveal their best five from their 7 cards at showdown, or win the pot when everyone else folds.",
            example = "If your hole cards are As Kd and the board is Ac 9s 4h 2c 7d, your best five is a pair of Aces (A-A-K-9-7)."
        ),
        "blind" to GlossaryText(
            name = "Blind",
            shortDefinition = "A forced bet placed before cards are dealt. There is a small blind (SB) and a big blind (BB).",
            detail = "Blinds set the baseline for the first betting round. For example, in a 1/2 blind game the SB must post 1 and the BB 2, and the minimum raise afterward is at least 4, twice the BB.",
            example = "In a 1/2 game, if the BTN opens to 6, the SB only needs to add 5 more to call because 1 is already posted."
        ),
        "ante" to GlossaryText(
            name = "Ante",
            shortDefinition = "Chips every player must post before the flop, separate from the blinds. It grows the pot and forces action.",
            detail = "In ante games everyone already has money in the pot, so pot odds for calling improve and play widens. Sometimes one player posts the ante for everyone, as in a BB ante.",
            example = "In a 1/2 game with a BB ante of 2: the BB posts 2, and the pot starts at 1+2+2=5."
        ),
        "pot" to GlossaryText(
            name = "Pot",
            shortDefinition = "The total chips gathered in the middle of the table. Winning this pot is the goal of the game.",
            detail = "Pot size is the reference for every decision. Bet sizing, pot odds, SPR, MDF, and most math terms in this app are calculated based on the current pot.",
            example = "If the pot is 100 and your opponent bets 50, the total pot becomes 150, and calling costs 50, so pot odds are calculated as 50/(100+50+50)."
        ),
        "bet" to GlossaryText(
            name = "Bet",
            shortDefinition = "Putting money in for the first time on a turn when no one has bet yet.",
            detail = "You can only bet when it is your turn to act first. After an opponent has already bet, you must match it and choose call, raise, or fold.",
            example = "On the flop, if you act first you can bet 40 (versus check), and your opponent responds with call, raise, or fold."
        ),
        "call" to GlossaryText(
            name = "Call",
            shortDefinition = "Matching your opponent's bet or raise amount to stay in the pot.",
            detail = "Calling moves the action to the next street. However, a call only grows the pot and does not take control, so consider both pot odds and how your hand can play post-flop.",
            example = "If your opponent bets 30 and the pot is 90, you put in 30 to call."
        ),
        "raise" to GlossaryText(
            name = "Raise",
            shortDefinition = "Betting more than your opponent's bet or raise. It takes control and puts pressure on your opponent.",
            detail = "In No Limit Hold'em you must raise to at least twice the total amount bet so far (with exceptions depending on the rules). When action comes back around to you, betting reopens.",
            example = "If your opponent opens to 10, you can 3-bet (re-raise) to at least 20."
        ),
        "fold" to GlossaryText(
            name = "Fold",
            shortDefinition = "Giving up the pot and discarding your cards. Chips already put in are not returned.",
            detail = "Folding is not losing; it is a technique to limit losses. In GTO, the whole range is designed to fold the weak bottom portion naturally, split into raise, call, and fold ratios.",
            example = "On the river, if your opponent makes a large bet and your hand is only a bluff catcher, folding can be correct when the pot odds do not justify a call."
        ),
        "check" to GlossaryText(
            name = "Check",
            shortDefinition = "Passing your turn without putting in chips when there is no bet to call.",
            detail = "Checking does not mean passing for good. If your opponent bets, you must choose again between call, raise, or fold. Traps like the check-raise start here.",
            example = "On the flop you check first, and if your opponent bets 30, you choose between call, raise, or fold."
        ),
        "all-in" to GlossaryText(
            name = "All-in",
            shortDefinition = "Putting all of your chips into the pot. The hand is fully decided only if your opponent also goes all-in.",
            detail = "An all-in can be for less than your opponent's stack, in which case it splits into a main pot and side pots. Only players who contributed to that portion compete for a side pot.",
            example = "If your stack is 50 and your opponent goes all-in for 100, you only play for the main pot up to 50, and the rest forms a separate pot contested only among the other players."
        ),
        "showdown" to GlossaryText(
            name = "Showdown",
            shortDefinition = "The final stage after river betting ends, where remaining players reveal their cards to determine the winner.",
            detail = "At showdown the best five decides the winner. Showdown value is the probabilistic value of winning by simply reaching showdown without more betting, and it also describes hands that weakly win, like a bluff catcher.",
            example = "If both players check on the river, it goes to showdown and the player with the higher pair wins the pot."
        ),
        "muck" to GlossaryText(
            name = "Muck",
            shortDefinition = "Giving up and discarding your cards. At showdown, when you are sure you have lost, you discard without revealing.",
            detail = "Under the rules, even a winning hand can be declared a loser if you do not declare it. For example, you may only be obligated to show your cards after your opponent shows theirs first.",
            example = "If your opponent reveals their cards and you can see that your hand loses, you may muck without showing."
        ),
        "limp" to GlossaryText(
            name = "Limp",
            shortDefinition = "Entering the pot by merely calling the blind amount, without an open raise.",
            detail = "A free check from the BB is not a limp. Limping enters the pot without initiative, so modern GTO usually avoids it, though special cases exist, such as calling from the SB or using weak pairs to target multi-way pots.",
            example = "After everyone folds, the SB adds just 1 more to go heads-up against the BB; that is a typical SB limp."
        ),
        "position" to GlossaryText(
            name = "Position",
            shortDefinition = "The information advantage of acting last in a betting round. It is divided into IP (in position) and OOP (out of position).",
            detail = "Acting later is advantageous because you can decide after seeing your opponent's action. After the flop, the BTN acts last. Positional advantage greatly increases the value of the same hand.",
            example = "In BTN vs BB heads-up, the BB acts first after the flop, so the BTN is IP and the BB is OOP."
        ),
        "button" to GlossaryText(
            name = "Button",
            shortDefinition = "The dealer button seat. Pre-flop you act after the SB and BB, and post-flop you act last, making it the most favorable seat.",
            detail = "The BTN can open the widest and always decides last post-flop, so the whole range has the highest value. The SB to the right becomes OOP post-flop.",
            example = "If everyone folds to the BTN, you can open-raise even weak hands to steal the blinds."
        ),
        "small-blind" to GlossaryText(
            name = "Small Blind",
            shortDefinition = "The seat immediately left of the button. You must post half the BB pre-flop, and you are OOP post-flop.",
            detail = "The SB has already posted money, but the seat itself is disadvantageous. So versus a BTN open it is common to mix in more 3-bets than calls, and even when calling you must account for OOP difficulty after the flop.",
            example = "In a 1/2 game the SB posts 1. If the BTN opens to 6, the SB only needs to add 5 to call."
        ),
        "big-blind" to GlossaryText(
            name = "Big Blind",
            shortDefinition = "The seat left of the SB. It sets the pre-flop betting unit (1 BB) and must post it. Since you already have money in the pot, defending costs less to call.",
            detail = "The BB can 'check for free' pre-flop, and because 1 BB is already posted when facing an open, the pot odds for calling are good. So the BB defense range is wider than the positions.",
            example = "If the BTN opens to 2.5 BB, the BB only needs to add 1.5 BB to call."
        ),
        "utg" to GlossaryText(
            name = "Under the Gun",
            shortDefinition = "The seat immediately left of the BB, acting first pre-flop. At a 6-handed table it is early position (EP).",
            detail = "UTG must open very tightly because five players remain behind. In this app's GTO search tab, UTG RFI appears as a much narrower range than BTN.",
            example = "At a 6-handed table, UTG RFI often starts around the top 10~13% range."
        ),
        "hijack" to GlossaryText(
            name = "Hijack",
            shortDefinition = "The seat two to the left of the button, belonging to middle position (MP). Because the CO and BTN are still behind, a tight open is required.",
            detail = "At a 6-handed table HJ must play almost as strongly as UTG. It is treated similarly to MP1 and MP2 at a 9-handed table.",
            example = "After a HJ open, if the CO 3-bets, HJ will choose fold or 4-bet more often than call."
        ),
        "cutoff" to GlossaryText(
            name = "Cutoff",
            shortDefinition = "The seat immediately right of the button. It is the second most favorable late position (LP) after the BTN, allowing a wide open.",
            detail = "The CO must be more cautious than the BTN because the BTN remains behind, but against only SB and BB it can play as wide as the BTN. Steals (blind steals) also mostly start here.",
            example = "If everyone folds to the CO, open slightly tighter than the BTN, but much wider than EP."
        ),
        "early-middle-late" to GlossaryText(
            name = "Early / Middle / Late Position",
            shortDefinition = "Group names for table seats. At a 6-handed table, UTG is EP, HJ is MP, CO and BTN are LP, and SB and BB are often grouped as blinds.",
            detail = "At a 9-handed table they are subdivided into EP (UTG, UTG+1, MP1), MP (MP2, etc.), MP/HJ, and LP (CO, BTN). Remembering that the open range widens as the group moves later makes position ranges easier to memorize.",
            example = "Even with the same AKo, opening is standard in EP, while in LP the 3-bet frequency rises sharply; the response changes accordingly."
        ),
        "blind-defense" to GlossaryText(
            name = "Blind Defense",
            shortDefinition = "All play by which the SB and BB respond to an opponent's open raise with a call or 3-bet to defend the blinds.",
            detail = "Because the blind is already posted, the extra call cost is small, and the BB also gets a free check, so defense is wide. However, the SB designs a higher 3-bet share than calls because of the post-flop OOP handicap.",
            example = "Against a BTN open to 2.5 BB, the BB defends by calling or 3-betting roughly a 30~40% range."
        ),
        "vs-rfi" to GlossaryText(
            name = "vs RFI",
            shortDefinition = "The response scenario when your opponent Raise First In (open-raises first). You decide by splitting into call, 3-bet, and fold.",
            detail = "This app's 'vs RFI (defense)' tab is exactly this situation. The more favorable your position is relative to your opponent's, the higher your call share; if unfavorable, you increase 3-bets or folds.",
            example = "Against a BTN open, the BB calls a lot, while against a UTG open, the SB's calls drop sharply."
        ),
        "hole-cards" to GlossaryText(
            name = "Hole Cards",
            shortDefinition = "The 2 personal cards dealt face-down (unseen) to each player.",
            detail = "Hole cards are hidden from opponents and combine with the board to make the final 7 cards. Pre-flop ranges are classified by the ranks and suit relationship of the 2 hole cards.",
            example = "As Kd is an Ace-King offsuit (AKo) holding."
        ),
        "hand-rankings" to GlossaryText(
            name = "Hand Rankings",
            shortDefinition = "The strength order of poker hands. From top to bottom: royal flush > straight flush > four of a kind > full house > flush > straight > three of a kind > two pair > one pair > high card.",
            detail = "In Hold'em you pick the best 5 cards from your 2 hole cards plus the 5 board cards, 7 total, and compare them. A tie occurs only when the best five are exactly equal, and the pot is split.",
            example = "If the board is Ks Qd 7c 4h 2s and your cards are Kh 3d, your hand is a pair of Kings."
        ),
        "suited" to GlossaryText(
            name = "Suited",
            shortDefinition = "A combination where your 2 hole cards share the same suit, marked with 's'. Example: AKs, 76s.",
            detail = "A suited hand has 4 suit combinations, so it occupies 4 combos. Because flush draws and straight flushes are possible, it is valued relatively higher than offsuit.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc - 4 combos in total make up AKs."
        ),
        "offsuit" to GlossaryText(
            name = "Offsuit",
            shortDefinition = "A combination where your 2 hole cards are different suits, marked with 'o'. Example: AKo, QJo.",
            detail = "Offsuit has 4x3=12 suit choices, so it occupies 12 combos. With no flush possibility it is usually valued weaker than suited, except strong offsuit hands like AKo which are treated exceptionally strongly.",
            example = "With different suits, like As Kd, it is AKo with 12 combos."
        ),
        "pocket-pair" to GlossaryText(
            name = "Pocket Pair",
            shortDefinition = "A hand where your 2 hole cards have the same rank. Example: 77, QQ, AA.",
            detail = "A pocket pair has 6 suit combinations (choose 4 suits), so it occupies 6 combos. It can develop into a set on the flop, and a high pair is played strongly as an overpair.",
            example = "77 has 6 combos such as 7♠7♥ and 7♦7♣, and if a 7 appears on the flop it becomes a set."
        ),
        "set" to GlossaryText(
            name = "Set",
            shortDefinition = "Your pocket pair meets a board card to make three of a rank (three of a kind from a pocket pair).",
            detail = "Distinguish this from trips made with one of your cards plus a paired board. A set is hard for your opponent to notice and is usually treated as a more hidden, stronger hand than trips using the board pair.",
            example = "Your hole cards 99, board 9♥ 4♣ 2♠ → a set of 9s."
        ),
        "combo" to GlossaryText(
            name = "Combo",
            shortDefinition = "The unit counting actual card combinations in range notation. Choosing 2 cards from a 52-card deck gives 1,326 combos in total.",
            detail = "The 169 hand types (13 pairs + 78 suited + 78 offsuit) have different combo counts: pairs 6 combos, suited 4 combos, offsuit 12 combos. 13x6 + 78x4 + 78x12 = 1,326.",
            example = "AA is 6 combos, AKs is 4 combos, and AKo is 12 combos, so AK in total is 16 combos."
        ),
        "range" to GlossaryText(
            name = "Range",
            shortDefinition = "Not a single hand, but the set of all hands playable at that point. You estimate your opponent's entire possible hands as a 'range'.",
            detail = "Poker skill comes from viewing the relationship between your opponent's range and your range, not memorizing your one hand. This app's 13x13 matrix is a range visualization tool, and its color distribution shows raise, call, and fold ratios.",
            example = "'BTN open range' refers to roughly the top 30~45% of hands that can be opened from the button."
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Abbreviation for Voluntarily Put money In Pot. The percentage of hands where you voluntarily put money in pre-flop to enter the pot.",
            detail = "A free check from the BB or a forced blind does not count toward VPIP. It is the rate of entering by call or raise, so tight players have low VPIP and loose players have high VPIP. The VPIP % at the top of this app's GTO search tab is the participation rate of that spot's range.",
            example = "If the BTN RFI range has a VPIP of 42%, it means that from the button you enter the pot with 42% of the deck's combos."
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Abbreviation for Pre-Flop Raise. The rate of raising pre-flop. Subtracting the call portion from VPIP gives PFR.",
            detail = "The gap between VPIP and PFR shows calling tendency. A calling station has high VPIP but low PFR, while an aggressive player has a narrow gap between the two.",
            example = "A player with VPIP 25%, PFR 20% opened most of the pots they entered with a raise."
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In. Opening with the first raise in a pot no one has entered, or that range itself.",
            detail = "The RFI range differs completely by position. UTG opens tightly and the BTN opens widely. This app's GTO search tab 'RFI' scenario is the first-in open range by position and stack depth.",
            example = "BTN RFI plays roughly up to the top 40%, while UTG RFI starts around the top 12%."
        ),
        "open-raise" to GlossaryText(
            name = "Open Raise",
            shortDefinition = "Raising larger than the baseline bet (the blinds) to open the first action when no one has called the pot yet.",
            detail = "Open to about 2 to 2.5 BB in general. Apply the open size consistently across your whole range so your opponent cannot narrow your hand easily.",
            example = "With a 100 BB stack, if you standardize the BTN open to 2.5 BB, you can mix strong and weak hands when calling."
        ),
        "three-bet" to GlossaryText(
            name = "3-Bet",
            shortDefinition = "A re-raise after an open raise. Counting bets, it is the third bet after 1-bet (BB) and 2-bet (open), so it is called a 3-bet.",
            detail = "The 3-bet range mixes value hands and bluff hands. If your opponent calls widely like a BB defense, the 3-better holds initiative in position, and out of position folds more than calls.",
            example = "If the BTN opens to 2.5 BB, the BB's 3-bet often raises to roughly 9 to 10 BB."
        ),
        "four-bet" to GlossaryText(
            name = "4-Bet",
            shortDefinition = "A re-raise after a 3-bet. It usually goes open, then 3-bet, then 4-bet, and is one of the largest pre-flop betting stages.",
            detail = "The 4-bet range is very tight (AA, KK, AKs, etc.). If a 5-bet comes, it is practically an all-in confrontation. With shallow stacks, a 4-bet effectively commits you like an all-in.",
            example = "If the BTN 3-bets a UTG open and UTG 4-bets, it mostly narrows to an AA, KK, or AKs confrontation."
        ),
        "squeeze" to GlossaryText(
            name = "Squeeze",
            shortDefinition = "A play where one player opens, another calls, and a player behind 3-bets to squeeze in. It pressures both players' call amounts together.",
            detail = "Squeezing puts pressure on both the opener and the caller. In multi-way pots, reducing the field with a 3-bet rather than a call is often advantageous, making it a signature advanced positional technique.",
            example = "After a UTG open and an HJ call, the BTN squeeze 3-bets with even medium-strength hands."
        ),
        "suited-connectors" to GlossaryText(
            name = "Suited Connectors",
            shortDefinition = "Hands with the same suit and consecutive ranks. Example: 76s, T9s, JTs.",
            detail = "Your chance of winning on the flop is lower than with a low pair, but you can develop into a straight, flush, or two pair, so equity realization is good. Especially in position, calling value is relatively high.",
            example = "If T9s hits an 8♥ 7♥ J♥ flop, it can develop all the way to a straight flush."
        ),
        "broadway" to GlossaryText(
            name = "Broadway",
            shortDefinition = "A general term for hands containing high ranks T, J, Q, K, A. They form the top segment of straights.",
            detail = "Broadway hands make relatively strong high-card or one-pair hands, and including an Ace also gives you kicker advantage. In the community it is used for a strong segment, as in 'broadway range'.",
            example = "KQo, JTo, ATs, etc., all belong to broadway."
        ),
        "kicker" to GlossaryText(
            name = "Kicker",
            shortDefinition = "The remaining high card that decides the winner within a tied hand segment such as a pair. Example: on a pair of Aces, if your second card is strong you have kicker advantage.",
            detail = "Even with the same one pair, the higher kicker wins. For example, when both have a pair of Aces like AK vs AQ, the King kicker beats the Queen kicker. A dominated hand usually loses because of a weaker kicker or high card than your opponent's.",
            example = "Board A♠ 9♦ 4♣ 2♠ 7♥, your cards A♥ K♦ vs opponent A♥ Q♦ → K kicker wins."
        ),
        "domination" to GlossaryText(
            name = "Domination",
            shortDefinition = "A relationship where your high card overlaps your opponent's high card and their kicker is stronger, so you lose whenever they hit.",
            detail = "Example: your AQ vs opponent AK. The more Aces come, the more both have a pair of Aces but you lose on the kicker, and even if a Queen comes the AK side leads with two pair. Dominated hands lose a lot of equity, so be careful when calling.",
            example = "K9s vs AKo (opponent): if a King comes on the board, your opponent wins with a pair of Kings and an Ace kicker."
        ),
        "streets" to GlossaryText(
            name = "Streets",
            shortDefinition = "The stages the game progresses through. Pre-flop, flop, turn, river - in total these sections are called streets.",
            detail = "At the end of each street the betting round closes and a new board card is revealed. The turn and river are also called Fourth Street and Fifth Street.",
            example = "'Bet on the turn' means betting when 4 board cards have been revealed."
        ),
        "preflop" to GlossaryText(
            name = "Pre-flop",
            shortDefinition = "The first section where you bet with only hole cards before the board is revealed.",
            detail = "This app's GTO tab 13x13 matrix is entirely pre-flop decisions. If you divide raise, call, and fold accurately pre-flop, later streets become much easier.",
            example = "Folding 72o from UTG is a basic first pre-flop decision."
        ),
        "flop" to GlossaryText(
            name = "Flop",
            shortDefinition = "The second street, where 3 board cards are revealed at once.",
            detail = "At the flop you must read the texture: how wet the board is, whether it is two-tone, and whether there is a pair. On a dry board bet small mainly with strong hands; on a wet board mix value hands and draws together.",
            example = "On a dry flop like 7♦ 2♣ 4♠ you can small-bet with overpairs, while on a wet flop like J♥ T♥ 8♠ a more cautious approach is needed."
        ),
        "board-texture" to GlossaryText(
            name = "Board Texture",
            shortDefinition = "The character of the board. A perspective for reading the board by whether it is dry or wet, whether suits connect, and whether there is a pair.",
            detail = "Texture determines who can bet more strongly. For example, in a raised pot a dry board favors the pre-flop aggressor, while on a wet board the caller's range tends to be stronger.",
            example = "On A♠ 7♦ 2♣ (dry) the Ace range is strong, while on 9♥ 8♥ 7♣ (wet) straight and flush draws multiply."
        ),
        "turn" to GlossaryText(
            name = "Turn",
            shortDefinition = "The section after the flop where the 4th board card is revealed. Also called Fourth Street.",
            detail = "The turn is the point where remaining outs are roughly halved. A draw that was outs times 4 on the flop under the 2 and 4 rule must be calculated as times 2 from the turn. Overcards gain strength and showdown value matters more.",
            example = "A 9-out flush draw on the flop still has 9 outs on the turn, but its probability to the river is viewed as times 2, not times 4."
        ),
        "river" to GlossaryText(
            name = "River",
            shortDefinition = "The section where the 5th and final board card is revealed. When betting on this street ends, it goes to showdown.",
            detail = "On the river the board no longer improves, so this is the street where you count bluff and call ratios precisely against your opponent's whole range. This app's 'river solver' tab calculates exactly this street with CFR+.",
            example = "If you bet 75% of the pot on the river, your opponent must defend at least about 57% of their range by MDF to avoid losing."
        ),
        "c-bet" to GlossaryText(
            name = "Continuation Bet",
            shortDefinition = "The last pre-flop aggressor (raiser) continuing to bet on the flop.",
            detail = "A c-bet carries pre-flop initiative into post-flop. By mixing bluffs with your value range, you can keep pressuring your opponent every time they call and build larger pots later.",
            example = "If the BTN open-raises and the flop is A♦ 7♣ 2♠, the BTN betting again is a c-bet."
        ),
        "barrel" to GlossaryText(
            name = "Barrel",
            shortDefinition = "Betting again on the turn after a c-bet is a 'double barrel', and betting through the river is a 'triple barrel'.",
            detail = "Barreling keeps narrowing your opponent's calling range with pressure. As the board strengthens, increase the value share, and mix bluffs only when it looks scary. Blindly betting three times is a common mistake.",
            example = "A flop c-bet, then a turn barrel, then a river bluff in sequence is a triple barrel."
        ),
        "semi-bluff" to GlossaryText(
            name = "Semi-bluff",
            shortDefinition = "Betting or raising with a draw hand that is currently behind but has good chances to improve.",
            detail = "A semi-bluff wins in two ways: your opponent folds, or your hand completes on the next street. Flush draws and straight draws are typical examples.",
            example = "If you raise with a flush draw on the turn, your opponent may fold, or you may complete on the river and win."
        ),
        "bluff" to GlossaryText(
            name = "Bluff",
            shortDefinition = "A play where your current hand cannot win, but you bet or raise as if it were strong to make your opponent fold.",
            detail = "A bluff is based on your opponent's folding equity (having no calling hands) and the story of your bet. Do not bet blindly; design it by matching ratios with your value range.",
            example = "Even if your river hand is only high card, you only bluff in spots where the board texture makes you look strong."
        ),
        "value-bet" to GlossaryText(
            name = "Value Bet",
            shortDefinition = "Betting with a hand you judge to be currently winning, to induce a call from your opponent.",
            detail = "The purpose of a value bet is to grow the pot. Betting too large folds out weaker hands and loses value, and betting too small fails to extract maximum value. Set the size by anticipating your opponent's calling range.",
            example = "When a straight completes, look at the two pair and set range your opponent can call with and bet 75% of the pot."
        ),
        "float" to GlossaryText(
            name = "Float",
            shortDefinition = "Calling a c-bet in position without raising immediately, planning to take initiative on the next street.",
            detail = "Floating means 'calling with a plan to continue bluffing on the next street.' It is mainly done with middle pairs that have showdown value or backdoor draws. It is rarely used out of position.",
            example = "On a flop where the BTN c-bets, HJ calls with a middle pair, and if your opponent checks on the turn you then target a bluff."
        ),
        "donk-bet" to GlossaryText(
            name = "Donk Bet",
            shortDefinition = "A play where the out-of-position player bets first post-flop, before the pre-flop aggressor (in position) acts.",
            detail = "Despite the name, a donk bet is not a mistake. On certain board textures where the OOP range is stronger (for example, a raised pot on a wet board), solvers proactively bet.",
            example = "On a J♥ T♥ 8♠ flop that the BB called, the BB donk-bets first, for example."
        ),
        "probe-bet" to GlossaryText(
            name = "Probe Bet",
            shortDefinition = "After the in-position player checks or passes on the flop, betting first on the turn to test your opponent's range.",
            detail = "A probe bet attacks the range your opponent checked on the turn with, mixing weak showdown-value hands and bluffs. It pairs with floating when designing turn initiative.",
            example = "After a flop check-check, if IP probe-bets on the turn, weak hands in your opponent's calling range fold."
        ),
        "check-raise" to GlossaryText(
            name = "Check-raise",
            shortDefinition = "An action where you check and then raise your opponent's bet. It can be used for both value traps and bluffs.",
            detail = "A check-raise looks strong to your opponent, but you can easily lose initiative on later streets, so range design matters. The BB's pre-flop check-3-bet is also a form of check-raise.",
            example = "If you check on the flop and then raise your opponent's c-bet, you can mix strong hands and semi-bluff draws together."
        ),
        "draw" to GlossaryText(
            name = "Draw",
            shortDefinition = "An unfinished hand that is not yet complete but can become strong with the next card.",
            detail = "Typical draws: flush draw (4 of a suit, 9 outs), open-ended straight draw (OESD, 8 outs on both ends), and gutshot (4 inside outs). Draws justify calling, semi-bluffing, and floating.",
            example = "On board J♥ 9♥ 4♣ with your cards A♥ K♥, one heart on the turn or river completes a flush draw."
        ),
        "backdoor" to GlossaryText(
            name = "Backdoor",
            shortDefinition = "A draw that requires both the turn and river cards to hit to complete. If only one card hits on the turn, the backdoor probability is not realized.",
            detail = "A backdoor flush or straight gives weak grounds to call on the flop, but if it comes on the turn it becomes grounds for a river barrel bluff. It is one reason to float.",
            example = "When there are 2 hearts on the flop and a heart turn falls, you can plan a river bluff when your opponent checks."
        ),
        "overpair" to GlossaryText(
            name = "Overpair",
            shortDefinition = "A pocket pair higher than the highest rank on the board. Example: AA on a K♦ 9♣ 4♠ board.",
            detail = "An overpair is very strong on the flop, but its value falls as overcards pile up on the turn and river. An 'underpair' means a pocket pair lower than the board's high cards.",
            example = "With pocket 99 on a K♦ 9♣ 4♠ flop you have a set, and pocket KK becomes an overpair."
        ),
        "nut" to GlossaryText(
            name = "The Nuts",
            shortDefinition = "The strongest hand possible on the current board. It refers to the maximum hand that can win.",
            detail = "The nuts change with the board composition. If a flush is completed on the board, a pocket pair is not the nuts, and the hand holding the highest flush is the nuts. Also called 'nuts'.",
            example = "A player holding T♠ on an A♠ K♠ Q♠ J♠ board has the nuts with a royal flush."
        ),
        "made-hand" to GlossaryText(
            name = "Made Hand",
            shortDefinition = "A completed hand (a pair or better) that could go to showdown right now. The opposite concept of a draw.",
            detail = "A made hand competes with its current value, while a draw competes with its future value. This distinction is the starting point for call and bet choices in post-flop decisions.",
            example = "On a Ks Qd 7c board, a hand holding a King is a made hand with a pair of Kings, and J♠ T♠ is a straight draw."
        ),
        "equity" to GlossaryText(
            name = "Equity",
            shortDefinition = "Your share of the pot if you reach showdown. Usually expressed as a win rate in percent.",
            detail = "Equity is value that also splits ties. For example, AA vs KK pre-flop all-in is roughly AA 82% : KK 18% equity. This app's 'equity simulator' tab calculates this share with Monte Carlo.",
            example = "If the pot is 100 and your equity is 60%, your share of this pot is 60 in expected-value terms."
        ),
        "simulator" to GlossaryText(
            name = "Monte Carlo",
            shortDefinition = "A method of estimating equity by repeating random simulations. If board cards are not yet decided, run the rest randomly to approximate the win rate.",
            detail = "This app's equity simulator tab runs 500,000 trials by default to reduce error, and without native C++ it performs the same calculation with a JVM fallback (working identically in desktop QA).",
            example = "Simulating AsKd vs QQ+ range 500,000 times converges the AK side's equity to roughly 35~40%."
        ),
        "pot-odds" to GlossaryText(
            name = "Pot Odds",
            shortDefinition = "The ratio of the pot you can win to the amount needed to call. If your equity is higher than this ratio, calling is favorable in EV terms.",
            detail = "Formula: required equity = call amount / (pot + opponent bet + your call). Example: pot 100, opponent bets 50, so calling 50 requires equity of 50/(100+50+50)=25%. If your draw probability is above 25%, call.",
            example = "Pot 90, opponent bets 30 → required equity 30/(90+30+30)=20%. A 9-out draw is about 19% on the turn, so call or fold is on the borderline."
        ),
        "outs" to GlossaryText(
            name = "Outs (Rule of 2 and 4)",
            shortDefinition = "The number of cards (outs) that complete a draw. Approximate the win rate in percent as outs times 4 on the flop and outs times 2 on the turn.",
            detail = "A 9-out flush draw completes about 36% on the flop and about 18% on the turn. This approximates the remaining two cards or one card, and is used to judge calls quickly against pot odds.",
            example = "An open-ended straight draw (8 outs) has about a 32% flop win rate, so calling is favorable in a pot requiring 25% equity."
        ),
        "expected-value" to GlossaryText(
            name = "Expected Value",
            shortDefinition = "A value showing how much each choice earns or loses on average over the long run. Repeatedly choosing positive (+) EV eventually profits.",
            detail = "EV = (win probability x amount won) - (lose probability x amount lost). Every solver action is ultimately expressed as choices that maximize or balance EV.",
            example = "A call that wins 100 with 60% probability and loses 50 with 40% probability has EV 0.6x100 - 0.4x50 = +40."
        ),
        "mdf" to GlossaryText(
            name = "Minimum Defense Frequency",
            shortDefinition = "The minimum frequency with which you must continue calling against your opponent's bet to avoid being neutralized by bluffs.",
            detail = "Formula: MDF = pot / (pot + opponent bet). Example: pot 100, opponent bets 100 → MDF 50%, meaning you must call with more than half your range. Defending less than this lets your opponent profit with an auto-bluff with any hand.",
            example = "Pot 100, opponent bets 75 → MDF ≈ 57%. Include even weak hands at the bottom of your calling range to maintain 57%."
        ),
        "spr" to GlossaryText(
            name = "Stack-to-Pot Ratio",
            shortDefinition = "Effective stack divided by the current pot. It shows how deep your stack is relative to the pot.",
            detail = "With low SPR (for example 3 or less) you can commit easily with strong hands, and with high SPR (10 or more) you play slowly centered on implied-odds hands (sets, two pair, straights). Pre-flop stack depth (25 BB, etc.) also affects SPR.",
            example = "Effective stack 200, pot 40 → SPR=5. Before building a large pot after the flop, examine hand strength more carefully."
        ),
        "effective-stack" to GlossaryText(
            name = "Effective Stack",
            shortDefinition = "The smaller of the two players' stacks. It determines the maximum amount actually contestable.",
            detail = "If your stack is 200 and your opponent's is 50, effective stack is 50. Equity, all-in EV, and SPR must all be calculated based on effective stack for accuracy.",
            example = "In a 100 BB vs 30 BB matchup, read pre-flop ranges with an effective stack of 30 BB."
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal. A balanced strategy that does not lose however your opponent responds. It creates an unexploitable state by balancing bluff and value ratios.",
            detail = "GTO is not an 'always follow this answer' rule, but a minimum-guarantee strategy that does not lose EV however your opponent counters your strategy. This app's ranges and CFR+ solver results approximate this equilibrium solution.",
            example = "By mixing value and bluffs in a fixed ratio on the river, you maintain the designed EV whether your opponent calls a lot or little."
        ),
        "solver" to GlossaryText(
            name = "Solver",
            shortDefinition = "A program that computes the GTO equilibrium solution for a specific spot. Through repeated simulation (CFR+), it finds bet, call, and fold frequencies for each hand.",
            detail = "This app's 'river solver' tab takes 5 board cards and both ranges as input to compute an approximate CFR+ solution. Solver output is not 'always do this', but a reference showing frequencies and EV near equilibrium.",
            example = "The default output of this app's river tab is the solver solution for board Ks Qd 7c 4h 2s, pot 18, when OOP bets 75%."
        ),
        "river-solver" to GlossaryText(
            name = "River Solver",
            shortDefinition = "A solver dedicated to river spots. With the 5 board cards fixed, it computes bet, call, and fold frequencies and EV for both ranges.",
            detail = "On the river cards no longer come, so the game is close to constant-sum. OOP range EV + IP range EV must equal pot size, which is also used to verify solver consistency.",
            example = "In a river spot with pot 18, if the sum of both ranges' EV is close to 18, the calculation is consistent."
        ),
        "mixed-strategy" to GlossaryText(
            name = "Mixed Strategy",
            shortDefinition = "A strategy that distributes actions probabilistically, such as sometimes betting and sometimes checking with the same hand.",
            detail = "The split colors in this app's matrix cells and solver frequencies are exactly mixes. For example, splitting AKs into 70% raise and 30% call makes your hand hard to pinpoint and balances EV.",
            example = "Splitting QQ into 60% 3-bet and 40% call in a 3-bet spot is a mixed strategy."
        ),
        "blockers" to GlossaryText(
            name = "Blockers",
            shortDefinition = "The effect by which your cards reduce the combo count of your opponent's strong hands (or weak calling hands). It becomes grounds for bluffing and calling.",
            detail = "Example: when there is an Ace on the board and you hold an Ace, your opponent's Ace combos shrink, making bluffs more likely to succeed. Conversely, if you block hands your opponent would call with, catch probability falls.",
            example = "For a river bluff, holding the Ace cards that represent your opponent's calling range increases bluff success."
        ),
        "equity-realization" to GlossaryText(
            name = "Equity Realization",
            shortDefinition = "The proportion of your equity that actually converts into winning the showdown or pot. Realization varies with position and playing skill.",
            detail = "Even with equal raw equity, OOP realization falls because your opponent can force you to give up the pot or block your draws. Floating and raising are means to increase realization.",
            example = "With the same 55% equity, you realize most of it in position but only about 70% out of position."
        ),
        "showdown-value" to GlossaryText(
            name = "Showdown Value",
            shortDefinition = "How much you can win by reaching the end without betting. It refers to hands that only win at showdown, like a weak pair.",
            detail = "Hands with showdown value can quietly win by check-calling, but betting large leaves only stronger hands and loses money. This concept is conversely easy to confuse with a bluff catcher.",
            example = "On a A Q 7 4 2 board, a pair of Kings (middle pair) has showdown value, so check-calling is usually the answer."
        ),
        "bluff-catcher" to GlossaryText(
            name = "Bluff Catcher",
            shortDefinition = "A hand that can only beat your opponent's bluffs. It refers to a weak showdown hand that gives grounds to call on the river.",
            detail = "A bluff catcher beats your opponent's bluff range but loses to all value range. So judge it only by how often you must call using pot odds and MDF. It is not about always calling on a feeling.",
            example = "With pot 100 and your opponent betting 50 on the river, if MDF is 67%, call with the top portion of bluff catchers and fold the bottom."
        ),
        "tilt" to GlossaryText(
            name = "Tilt",
            shortDefinition = "A state where emotional disruption from losing streaks, bad beats, and similar causes repeated worse decisions than usual.",
            detail = "Tilt is a management problem, not a skill problem. Rules such as stop-loss (for example rest after a certain loss), session time limits, and reviewing decisions independent of results reduce tilt.",
            example = "Repeatedly calling recklessly with dominated hands after losing consecutively is typical of tilt."
        ),
        "bad-beat" to GlossaryText(
            name = "Bad Beat",
            shortDefinition = "Losing after being overwhelmingly ahead. A loss that is rare probabilistically but feels large.",
            detail = "A bad beat is not the result of correct play. Long-term EV is correct, so do not evaluate decisions by results alone ('resulting' error). Review hands by EV at decision time, not by outcome.",
            example = "Losing a 95:5 equity spot, like AA vs 22 where two 2s fall on the board and pocket twos win, is a bad beat."
        ),
        "cooler" to GlossaryText(
            name = "Cooler",
            shortDefinition = "A situation where both hands are very strong and you unavoidably lose a large pot. Also expressed as 'cold deck'.",
            detail = "A cooler is a structural situation unrelated to play mistakes. Typical matchups are AA vs KK, set vs higher set, and flush vs higher flush. There is no way to avoid a cooler; you can only build EV over the long run.",
            example = "When your KK meets your opponent's AA all-in pre-flop, one side takes a cooler even if both played well."
        ),
        "call-station" to GlossaryText(
            name = "Calling Station",
            shortDefinition = "Slang for a player type who calls too often and too weakly. Vulnerable to value bets but does not fold well to bluffs.",
            detail = "Against a calling station, reduce bluffs and use the straightforward approach of value betting slightly thinner ranges (including thin value). The typical pattern is high VPIP but low PFR.",
            example = "Instead of river bluffing, when you are ahead bet large to induce calls; that exploits a calling station."
        ),
        "protection" to GlossaryText(
            name = "Protection",
            shortDefinition = "Betting to protect a hand that is currently ahead but has many outs to be overtaken. Its purpose is to charge your opponent's draws.",
            detail = "Protection is a defensive bet to prevent weak draws from completing for free, not to make better hands call you. However it is not always profitable, and modern solvers instead explain it through value and bluff ratio design.",
            example = "On a top-pair hand on a flush-draw board, a medium bet worsens your opponent's draw pot odds."
        ),
        "implied-odds" to GlossaryText(
            name = "Implied Odds",
            shortDefinition = "The actual reward of a call, calculated including the chance to win more chips from your opponent on later streets.",
            detail = "Pot odds look only at the current pot, but implied odds add what you can win on future streets. In set mining or draw calls, if hitting a set or flush can win your opponent's whole stack, a call can be justified beyond the current pot odds.",
            example = "In a set draw spot where the pot is 100 and you must call 25, if hitting lets you win your opponent's 300 stack, the call is justified when implied odds are considered."
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "Reverse Implied Odds",
            shortDefinition = "A spot where even completing your draw loses to a stronger hand and costs you more. The opposite of implied odds.",
            detail = "A low flush or straight draw can still complete into a hand that loses to your opponent's higher flush or straight. When reverse implied odds are large, a call can lose money even if the current pot odds look correct.",
            example = "On a J♥ T♥ 8♠ board, calling with a low heart draw but then losing to a higher flush when a heart falls on the river is an example of reverse implied odds."
        ),
        "bet-sizing" to GlossaryText(
            name = "Bet Sizing",
            shortDefinition = "The skill of choosing a bet amount suited to the spot. Even with the same hand, sizing changes your opponent's call and fold distribution.",
            detail = "Solvers usually split your opponent's range using a few standard sizes (for example 33%, 75%, and 125% of the pot). Using a size consistently across your whole range makes your hand hard to narrow.",
            example = "If you standardize every open raise to 2.5 BB, your opponent cannot read you even when you mix strong hands and bluffs."
        ),
        "overbet" to GlossaryText(
            name = "Overbet",
            shortDefinition = "Betting more than the pot. A bet of 125% of the pot or more is usually called an overbet.",
            detail = "An overbet maximizes fold equity and pressures your opponent's medium-strength range. It is mainly used on the river when you have the nut advantage, leaving your opponent with a difficult call-or-fold decision.",
            example = "Betting 150% of the pot on the river when you hold many of the best possible hands and your opponent's range is weak is a typical example."
        ),
        "pot-control" to GlossaryText(
            name = "Pot Control",
            shortDefinition = "A play that keeps the pot from growing with a hand that has showdown value but is too marginal to build a big pot.",
            detail = "By keeping the pot small with a check-back or small bet, you avoid losing a big pot to stronger hands. It is used with hands like a middle pair that can win but are uncomfortable calling a large bet.",
            example = "Checking the turn with a middle pair to keep the pot small is pot control."
        ),
        "thin-value" to GlossaryText(
            name = "Thin Value",
            shortDefinition = "A small value bet for thin profit. You are likely ahead, but if your opponent calls you most often face a stronger hand.",
            detail = "Thin value targets even your opponent's weak calling range with a bet. Doing it too often repeatedly loses to bluff catchers, and doing it too rarely misses profit. Solvers balance this by designing the bottom of the value range thinly.",
            example = "Betting only 25% of the pot on the river with top pair to get calls from bluff catchers and weak pairs is thin value."
        ),
        "hero-call" to GlossaryText(
            name = "Hero Call",
            shortDefinition = "A call of a large bet with a marginal hand, based on reads and opponent analysis rather than pure math, to catch a bluff.",
            detail = "A hero call is justified only when you have observed that your opponent bluffs often. By GTO standards it is a borderline hand included in the calling frequency, but in practice reading your opponent is key.",
            example = "Calling a large river bet with a high-card-level hand to catch your opponent's repeated bluffs is a hero call."
        ),
        "range-advantage" to GlossaryText(
            name = "Range Advantage",
            shortDefinition = "An advantage from holding an overall stronger range than your opponent, such as when you are the pre-flop aggressor.",
            detail = "The aggressor holds more strong hands than the opponent on the flop, so they can bet more often and larger. Together with nut advantage (the share of the best hands), it underpins solver sizing choices.",
            example = "After a BTN open, if the flop is A K 2, the BTN range contains many AK hands, giving a range advantage over the BB."
        ),
        "nut-advantage" to GlossaryText(
            name = "Nut Advantage",
            shortDefinition = "How much more often you hold the best possible hand (the nuts) on the board than your opponent.",
            detail = "With a large nut advantage you can pressure your opponent with large bets or overbets, and with a small one you balance with small bets or checks. Solvers choose sizing based on this metric.",
            example = "On a monotone board, if you are more likely than your opponent to hold a flush, the nut advantage is on your side."
        ),
        "range-narrowing" to GlossaryText(
            name = "Range Narrowing",
            shortDefinition = "The process of narrowing your opponent's range every time they call, raise, or fold.",
            detail = "Every action gives information. A call leaves weak hands and strong draws, while a raise leaves the strong portion of the range. The more you narrow a range, the more accurate your later decisions become.",
            example = "When your opponent 3-bets, their range narrows to premiums and some bluffs."
        ),
        "polarized-range" to GlossaryText(
            name = "Polarized Range",
            shortDefinition = "A range made only of strong value hands and bluffs. There are almost no medium hands.",
            detail = "A polarized range pairs well with large bets. Your opponent must call with strong hands and fold weak ones, and with no medium hands you can force the decision to one side. The 4-bet range is a classic example.",
            example = "A 4-bet range contains only AA, KK, and AKs plus some bluffs, making it a typical polarized range."
        ),
        "merged-range" to GlossaryText(
            name = "Merged Range",
            shortDefinition = "A range that runs continuously from strong hands down to medium hands, without a gap.",
            detail = "A merged range pairs well with small bets and call-heavy play. Medium hands can still win, making it hard for your opponent to bluff profitably, and you can keep playing many different hands yourself.",
            example = "A BB defense range often runs in a merged way from weak pairs up to broadway hands."
        ),
        "equity-denial" to GlossaryText(
            name = "Equity Denial",
            shortDefinition = "Betting so your opponent's draw cannot complete for free, denying their equity realization.",
            detail = "Giving a free card to a drawing opponent lets their equity realize in full. Betting to make them call or fold cuts their equity. It is similar to protection, explained from an equity perspective.",
            example = "On a flush-draw board, betting with top pair to worsen your opponent's draw pot odds is equity denial."
        ),
        "multiway" to GlossaryText(
            name = "Multiway Pot",
            shortDefinition = "A pot three or more players have entered. Unlike heads-up play, ranges overlap and play changes.",
            detail = "Multiway, with several opponents, strong hands gain value but bluffs rarely succeed. Plays like set mining to target a big pot when you hit, and floating in good position, shine.",
            example = "In a multiway pot with a UTG open, an HJ call, and a BTN call, it is hard to build a big pot with one pair."
        ),
        "heads-up" to GlossaryText(
            name = "Heads-Up",
            shortDefinition = "A contest between only 2 players, or a pot with only 2 players remaining.",
            detail = "In heads-up play the blind structure and position concepts change, so almost every hand becomes playable. The button alternates posting blinds, and post-flop the BTN is IP while the BB is OOP.",
            example = "When a tournament is down to 2 players, it enters the heads-up stage where every hand is played widely."
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "A calculation that models how chip value changes with the payout structure in a tournament. It separates chip EV from real-money EV.",
            detail = "Late in a tournament the rate at which a chip converts to prize money keeps changing. So at a final table even a slightly favorable all-in can have negative EV because of ICM pressure on the bubble.",
            example = "On the bubble a call may be easy for a big stack, but the same call can be an ICM mistake for a medium stack that would finish with no prize if eliminated."
        ),
        "bubble" to GlossaryText(
            name = "Bubble",
            shortDefinition = "The stage just before the money in a tournament. When the bubble bursts, every remaining player is guaranteed a prize.",
            detail = "On the bubble the cost of elimination grows, so play tightens, and big stacks use this to apply pressure. It is the stretch where ICM matters most.",
            example = "Even with 101 players left and 100 paid, the chip leader can apply pre-flop pressure with weak hands."
        ),
        "variance" to GlossaryText(
            name = "Variance",
            shortDefinition = "Volatility showing how widely results swing regardless of skill.",
            detail = "Even with positive expected value, short-term results swing widely because of variance. The higher the variance, the longer the sample needed to converge to the average, so never judge skill by short-term results alone.",
            example = "A tournament with frequent all-ins has higher variance than a cash game, so losing streaks can run long."
        ),
        "bankroll" to GlossaryText(
            name = "Bankroll Management",
            shortDefinition = "Money management that splits and protects your playing bankroll appropriately for the stakes.",
            detail = "With a bankroll too small for the stakes you can go broke regardless of skill. At least 20 to 30 buy-ins are usually recommended, and more for high-variance tournaments.",
            example = "With a 2,000,000 won bankroll, playing only 100,000 won buy-in games makes variance hard to withstand."
        ),
        "downswing" to GlossaryText(
            name = "Downswing",
            shortDefinition = "A stretch where results keep running badly contrary to expectations.",
            detail = "A downswing is often the result of variance rather than declining skill. The standard response is to drop stakes and review hands more often, while chasing losses emotionally leads to tilt.",
            example = "Losing 10 buy-ins while your all-in EV keeps running unluckily is a downswing."
        ),
        "regular" to GlossaryText(
            name = "Regular",
            shortDefinition = "A skilled regular who appears in the same games often.",
            detail = "Matches between regulars hinge on balance and reading your opponent. Both sides narrow each other's ranges, making profit harder than against fish.",
            example = "Regulars at high-stakes tables know each other's 3-bet and bluff frequencies."
        ),
        "fish" to GlossaryText(
            name = "Fish",
            shortDefinition = "Slang for a weak player who easily gives opponents expected value.",
            detail = "A fish plays wide ranges, calls too much, and repeats big mistakes. Against a fish, profit comes from bluffing less and repeatedly value betting thickly (exploiting weak opponents).",
            example = "A calling station who calls with almost any hand is a typical fish type."
        ),
        "nit" to GlossaryText(
            name = "Nit",
            shortDefinition = "A player type who plays only very tightly and almost never bluffs.",
            detail = "A nit plays only strong hands, so their range is narrow and predictable. Bluffing against them usually wins folds immediately, but when nits face each other pots stay small.",
            example = "Betting large against a nit with a VPIP of 8% gets folds most of the time."
        ),
        "punt" to GlossaryText(
            name = "Punt",
            shortDefinition = "Making a clearly losing, big mistake play. Expressed as punting away the pot.",
            detail = "A punt is a call or reckless bluff that loses a lot of EV. It happens often on tilt and is the pattern to fix first when reviewing hands.",
            example = "Making a huge overbet bluff on the river with an air hand that no one could believe is a punt."
        )
    )
}
