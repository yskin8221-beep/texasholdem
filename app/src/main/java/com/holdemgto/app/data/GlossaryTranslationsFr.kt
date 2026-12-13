package com.holdemgto.app.data

object GlossaryTranslationsFr {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "Texas Hold’em",
            shortDefinition = "Jeu où chaque joueur reçoit 2 cartes privées et 5 cartes communes (le board) sont révélées. On joue la meilleure combinaison de 5 cartes parmi les 2 cartes privées et les 5 du board, soit 7 cartes.",
            detail = "Les streets se déroulent préflop → flop (3 cartes du board) → turn (4 cartes du board) → river (5 cartes du board). À la fin, les joueurs restants montrent leur meilleure main de 5 cartes sur 7 (showdown), ou remportent le pot si tous les adversaires se sont couchés.",
            example = "Si mes cartes privées sont As Kd et le board Ac 9s 4h 2c 7d, la meilleure main est la paire d’As (A·A·K·9·7)."
        ),
        "blind" to GlossaryText(
            name = "Blind",
            shortDefinition = "Mise forcée placée avant la distribution des cartes. Il existe la petite blind (SB) et la grosse blind (BB).",
            detail = "Les blinds servent de référence pour le premier tour d’enchères. Par exemple, dans une partie 1/2, la SB met 1 et la BB met 2 de force, puis la relance minimale est de 4, soit le double de la BB.",
            example = "Dans une partie 1/2, si le BTN ouvre à 6, la SB ayant déjà mis 1 n’a plus que 5 à ajouter pour payer."
        ),
        "ante" to GlossaryText(
            name = "Ante",
            shortDefinition = "Jetons que tous les joueurs mettent de force avant le préflop, en plus des blinds. Cela gonfle le pot et force l’action.",
            detail = "Dans une partie avec ante, tout le monde a déjà de l’argent dans le pot, ce qui améliore les pot odds pour payer et incite à jouer des ranges plus larges. Il existe aussi la BB ante, où un seul joueur paie pour tout le monde.",
            example = "Partie 1/2 avec BB ante à 2 : la BB met 2, et le pot commence déjà à 1+2+2=5."
        ),
        "pot" to GlossaryText(
            name = "Pot",
            shortDefinition = "Total des jetons au centre de la table. Déterminer qui remporte ce pot est l’objectif du jeu.",
            detail = "La taille du pot est la référence de toutes les décisions. La mise, les pot odds, le SPR, le MDF et la plupart des termes mathématiques de cette application se calculent par rapport au pot actuel.",
            example = "Pot de 100, l’adversaire mise 50 : le pot total devient 150, il faut payer 50, donc les pot odds se calculent 50/(100+50+50)."
        ),
        "bet" to GlossaryText(
            name = "Mise (bet)",
            shortDefinition = "Action de mettre de l’argent en premier lorsque personne n’a encore misé sur ce tour.",
            detail = "On ne peut miser que lorsque c’est à nous de parler et qu’aucune mise n’a encore été faite. Si l’adversaire a déjà misé, il faut alors choisir entre payer, relancer ou se coucher face à son montant.",
            example = "Au flop, si je parle en premier, je peux miser 40 (au lieu de checker), et l’adversaire répondra par un call, une relance ou un fold."
        ),
        "call" to GlossaryText(
            name = "Call (payer)",
            shortDefinition = "Action d’égaler le montant de la mise ou de la relance adverse pour rester dans le coup.",
            detail = "Le call permet de passer à la street suivante. Mais le call ne fait que grossir le pot sans prendre l’initiative : il faut donc considérer les pot odds et la jouabilité de ma main après le flop.",
            example = "L’adversaire mise 30 et le pot est de 90 : pour payer, je mets 30."
        ),
        "raise" to GlossaryText(
            name = "Relance (raise)",
            shortDefinition = "Miser plus que la mise ou la relance adverse. Cela permet de prendre l’initiative et de mettre la pression.",
            detail = "En No Limit Hold’em, il faut relancer au minimum au double du total misé jusque-là (avec quelques exceptions selon les règles). Quand la parole revient à un joueur qui avait déjà agi, l’action est rouverte.",
            example = "L’adversaire ouvre à 10 : je peux 3-bet (rerelancer) à 20 minimum."
        ),
        "fold" to GlossaryText(
            name = "Fold (se coucher)",
            shortDefinition = "Abandonner le pot et jeter ses cartes. Les jetons déjà mis ne sont pas récupérés.",
            detail = "Se coucher n’est pas perdre, c’est une technique pour limiter les pertes. En GTO, on divise toute la range entre raise, call et fold, de sorte que le bas de range se couche naturellement.",
            example = "À la river, l’adversaire mise gros et ma main n’est qu’un bluff catcher : si les pot odds ne conviennent pas, se coucher peut être la bonne décision."
        ),
        "check" to GlossaryText(
            name = "Check (parole)",
            shortDefinition = "Lorsque personne n’a misé, passer la parole sans mettre de jetons.",
            detail = "Checker ne signifie pas passer définitivement. Si l’adversaire mise, il faudra choisir entre call, raise ou fold. Le check-raise, piège classique, part aussi du check.",
            example = "Au flop, je check en premier, l’adversaire mise 30 : je dois alors choisir entre call, raise ou fold."
        ),
        "all-in" to GlossaryText(
            name = "All-in",
            shortDefinition = "Mettre tous ses jetons dans le pot. Il faut aussi que l’adversaire soit à tapis pour que le coup soit entièrement tranché.",
            detail = "Un all-in peut être inférieur au stack adverse, auquel cas on divise en pot principal et side pots. Les side pots ne sont disputés qu’entre les joueurs ayant contribué à cette tranche.",
            example = "Mon stack est de 50 et l’adversaire fait all-in à 100 : je ne participe qu’au pot principal jusqu’à 50, et le reste forme un pot séparé entre eux, sans moi."
        ),
        "showdown" to GlossaryText(
            name = "Showdown (abattage)",
            shortDefinition = "Étape finale après les mises à la river, où les joueurs restants montrent leurs cartes pour désigner le vainqueur.",
            detail = "À l’abattage, la meilleure main de 5 cartes décide du gagnant. La showdown value est la valeur d’une main qui gagne sans mise supplémentaire jusqu’à la fin, utilisée aussi pour des mains faibles comme les bluff catchers.",
            example = "À la river, si les deux joueurs checkent, on passe à l’abattage et la plus haute paire remporte le pot."
        ),
        "muck" to GlossaryText(
            name = "Muck (jeter ses cartes)",
            shortDefinition = "Abandonner le coup en jetant ses cartes. À l’abattage, on peut jeter sans montrer quand on sait que l’on perd.",
            detail = "Selon les règles, même une main gagnante peut être déclarée perdante si elle n’est pas montrée. En général, l’obligation de montrer ses cartes n’apparaît que lorsque l’adversaire a montré les siennes en premier.",
            example = "L’adversaire montre ses cartes et je constate que ma main perd : je peux jeter sans dévoiler."
        ),
        "limp" to GlossaryText(
            name = "Limp",
            shortDefinition = "Entrer dans le pot en payant simplement le montant de la blind, sans ouvrir par une relance.",
            detail = "Checker gratuitement en BB n’est pas un limp. Le limp fait entrer dans le pot sans initiative, donc le GTO moderne l’évite presque toujours, sauf exceptions comme le call en SB ou viser un pot multiway avec une paire faible.",
            example = "Tout le monde se couche, puis la SB ajoute 1 pour jouer en heads-up contre la BB : c’est le limp SB typique."
        ),
        "position" to GlossaryText(
            name = "Position",
            shortDefinition = "Avantage d’information du joueur qui agit en dernier dans un tour d’enchères. On distingue IP (in position) et OOP (out of position).",
            detail = "Plus on agit tard, plus on peut décider après avoir vu l’action adverse, ce qui est un avantage. Après le préflop, le BTN agit toujours en dernier. L’avantage de position augmente fortement la valeur d’une même main.",
            example = "En heads-up BTN vs BB, après le flop la BB agit en premier : le BTN est donc IP et la BB est OOP."
        ),
        "button" to GlossaryText(
            name = "Bouton (BTN)",
            shortDefinition = "Place du bouton du donneur. Au préflop, il agit après SB et BB, et après le flop il agit en dernier : c’est la place la plus avantageuse.",
            detail = "Le BTN peut ouvrir très large, et après le flop il décide toujours en dernier, donc la valeur de toute sa range est la plus élevée. La SB à sa droite devient OOP après le flop.",
            example = "Tout le monde se couche et c’est au BTN de parler : il peut ouvrir large, même avec une main faible, pour voler les blinds."
        ),
        "small-blind" to GlossaryText(
            name = "Petite blind (SB)",
            shortDefinition = "Place juste à gauche du bouton. Au préflop, elle met de force la moitié de la BB, puis devient OOP après le flop.",
            detail = "La SB a déjà mis de l’argent, mais sa place reste désavantageuse. Face à une ouverture du BTN, on mélange donc généralement plus de 3-bets que de calls, et même en call il faut tenir compte de la difficulté OOP après le flop.",
            example = "Dans une partie 1/2, la SB met 1 de force. Si le BTN ouvre à 6, la SB n’a plus que 5 à ajouter pour payer."
        ),
        "big-blind" to GlossaryText(
            name = "Grosse blind (BB)",
            shortDefinition = "Place à gauche de la SB. Elle détermine l’unité de mise préflop (1BB) et met de force. Déjà dans le pot, elle a peu à ajouter pour défendre.",
            detail = "La BB peut checker gratuitement au préflop, et face à une ouverture elle a déjà mis 1BB, donc ses pot odds pour payer sont bonnes. Sa range de défense est donc plus large que celle des autres positions.",
            example = "Si le BTN ouvre à 2.5BB, la BB n’a plus que 1.5BB à ajouter pour payer."
        ),
        "utg" to GlossaryText(
            name = "Under the Gun (UTG)",
            shortDefinition = "Place juste à gauche de la BB, première à agir au préflop. À 6 joueurs, elle correspond à l’Early Position (EP).",
            detail = "UTG doit ouvrir très tight car cinq joueurs restent derrière. Dans l’onglet de recherche GTO de cette application, la RFI UTG apparaît avec une range bien plus serrée que celle du BTN.",
            example = "À 6 joueurs, la RFI UTG commence souvent vers les 10 à 13 % supérieurs de range."
        ),
        "hijack" to GlossaryText(
            name = "Hijack (HJ)",
            shortDefinition = "Place à deux crans à gauche du bouton, elle appartient à la Middle Position (MP). Le CO et le BTN restent à parler, donc l’ouverture doit rester tight.",
            detail = "À 6 joueurs, HJ doit jouer presque aussi serré que UTG. On la traite de façon similaire aux MP1/MP2 à 9 joueurs.",
            example = "Après une ouverture HJ, si le CO 3-bet, HJ choisit plus souvent le fold ou le 4-bet que le call."
        ),
        "cutoff" to GlossaryText(
            name = "Cutoff (CO)",
            shortDefinition = "Place juste à droite du bouton. C’est la Late Position (LP) juste après le BTN, qui permet une ouverture large.",
            detail = "Le CO doit rester plus prudent que le BTN car le BTN reste à parler, mais face à SB/BB seulement, il peut jouer aussi large que le BTN. Le vol de blinds (steal) commence souvent ici.",
            example = "Tout le monde se couche et c’est au CO de parler : il ouvre un peu plus tight que le BTN, mais bien plus large qu’en EP."
        ),
        "early-middle-late" to GlossaryText(
            name = "Early / Middle / Late Position",
            shortDefinition = "Groupes de places à la table. À 6 joueurs, UTG=EP, HJ=MP, CO/BTN=LP, et SB/BB forment le groupe des blinds.",
            detail = "À 9 joueurs, on subdivise en EP (UTG, UTG+1, MP1), MP (MP2, etc.), MP/HJ, LP (CO, BTN). Si l’on retient que la range d’ouverture s’élargit à mesure que le groupe avance, il est plus facile de mémoriser les ranges par position.",
            example = "Avec le même AKo, en EP l’ouverture est la base, alors qu’en LP la fréquence de 3-bet augmente fortement : la réponse change selon la position."
        ),
        "blind-defense" to GlossaryText(
            name = "Défense des blinds",
            shortDefinition = "Ensemble des réponses par call ou 3-bet depuis SB/BB face à une ouverture adverse, pour défendre les blinds.",
            detail = "Les blinds sont déjà mises, donc le coût supplémentaire du call est faible, et la BB a en plus l’option de checker gratuitement : elle défend donc large. Mais la SB, handicapée OOP après le flop, est conçue pour 3-better plus que payer.",
            example = "Face à une ouverture BTN à 2.5BB, la BB défend avec environ 30 à 40 % de range en call/3-bet."
        ),
        "vs-rfi" to GlossaryText(
            name = "vs RFI",
            shortDefinition = "Scénario de réponse lorsque l’adversaire a fait le premier raise (Raise First In). On décide entre call, 3-bet et fold.",
            detail = "L’onglet vs RFI (défense) de cette application correspond exactement à cette situation. Plus ma position est meilleure que celle de l’adversaire, plus la part de calls augmente ; plus elle est mauvaise, plus on augmente 3-bets et folds.",
            example = "Face à une ouverture du BTN, la BB paie beaucoup ; face à une ouverture UTG, la SB paie beaucoup moins."
        ),
        "hole-cards" to GlossaryText(
            name = "Cartes privées (hole cards)",
            shortDefinition = "Les 2 cartes personnelles distribuées face cachée à chaque joueur.",
            detail = "Les cartes privées sont invisibles pour les adversaires et, combinées au board, forment les 7 cartes finales. Les ranges préflop se classent selon le rang des 2 cartes et leur relation de suit.",
            example = "As Kd est une main privée As-K offsuit (AKo)."
        ),
        "hand-rankings" to GlossaryText(
            name = "Classement des mains",
            shortDefinition = "Ordre de force des mains de poker, de la plus forte à la plus faible : quinte flush royale > quinte flush > carré > full > couleur > quinte > brelan > double paire > paire > carte haute.",
            detail = "Au Hold’em, on compare les meilleures 5 cartes choisies parmi mes 2 cartes privées et les 5 du board, soit 7 cartes. L’égalité (tie) n’arrive que si les meilleures mains sont parfaitement identiques, et le pot est alors partagé.",
            example = "Board Ks Qd 7c 4h 2s, mes cartes Kh 3d : ma main est une paire de K."
        ),
        "suited" to GlossaryText(
            name = "Suited (même suit)",
            shortDefinition = "Combinaison de 2 cartes privées du même suit. On note avec un s, par exemple AKs, 76s.",
            detail = "Une main suited compte 4 combinaisons de suits, soit 4 combos. Elle a des possibilités de tirage couleur et de quinte flush, donc elle est évaluée plus fort qu’une main offsuit.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc — au total 4 combos pour AKs."
        ),
        "offsuit" to GlossaryText(
            name = "Offsuit (suits différents)",
            shortDefinition = "Combinaison de 2 cartes privées de suits différents. On note avec un o, par exemple AKo, QJo.",
            detail = "L’offsuit compte 4×3=12 choix de suits, soit 12 combos. Sans possibilité de couleur, elle est généralement évaluée plus faible que suited, sauf les offsuits forts comme AKo qui sont traités comme exceptionnellement forts.",
            example = "As Kd, avec des suits différents, est AKo et compte 12 combos."
        ),
        "pocket-pair" to GlossaryText(
            name = "Paire en main (pocket pair)",
            shortDefinition = "Main privée dont les 2 cartes ont le même rang. Par exemple 77, QQ, AA.",
            detail = "Une pocket pair compte 6 combinaisons de suits, soit 6 combos. Elle peut évoluer en set au flop, et les paires hautes se jouent fort comme overpairs.",
            example = "77 compte 6 combos comme 7♠7♥, 7♦7♣, etc., et si un 7 tombe au flop, cela devient un set."
        ),
        "set" to GlossaryText(
            name = "Set (brelan floppé)",
            shortDefinition = "Votre pocket pair rencontre une carte du même rang au board, pour former un brelan (trips venant d’une pocket pair).",
            detail = "À distinguer des trips formés avec une carte du board et une de vos cartes. Le set est plus difficile à repérer pour l’adversaire et est généralement considéré comme une main plus cachée et plus forte qu’un trips utilisant une paire du board.",
            example = "Mes cartes 99, board 9♥ 4♣ 2♠ → set de 9."
        ),
        "combo" to GlossaryText(
            name = "Combo",
            shortDefinition = "Unité comptant les vraies combinaisons de cartes dans la notation de range. Le deck complet de 52 cartes donne C(52,2)=1 326 combos.",
            detail = "Les 169 types de mains (13 paires + 78 suited + 78 offsuit) ont des nombres de combos différents : paire 6 combos, suited 4 combos, offsuit 12 combos. 13×6 + 78×4 + 78×12 = 1 326.",
            example = "AA vaut 6 combos, AKs 4 combos, AKo 12 combos, donc AK total vaut 16 combos."
        ),
        "range" to GlossaryText(
            name = "Range",
            shortDefinition = "Non pas une main précise, mais l’ensemble de toutes les mains possibles à ce moment. On estime toutes les mains possibles de l’adversaire comme une range.",
            detail = "La compétence au poker ne consiste pas à mémoriser une main, mais à analyser la relation entre la range adverse et la mienne. La matrice 13×13 de cette application est un outil de visualisation de range, et la répartition des couleurs indique les fréquences de raise, call et fold.",
            example = "La range d’ouverture du BTN désigne l’ensemble des mains ouvrables au bouton, environ les 30 à 45 % supérieurs."
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Sigle de Voluntarily Put money In Pot. Pourcentage de mains où l’on a mis volontairement de l’argent au préflop pour entrer dans le pot.",
            detail = "Checker gratuitement en BB ou payer les blinds forcées ne compte pas dans le VPIP. C’est le taux d’entrée par call ou raise : un joueur tight a un VPIP bas, un joueur loose un VPIP élevé. Le VPIP % en haut de l’onglet GTO de cette application est le taux de participation de la range du spot.",
            example = "Si le VPIP de la range RFI du BTN est de 42 %, cela signifie qu’au bouton on entre dans le pot avec 42 % des combos du deck."
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Sigle de Pre-Flop Raise. Pourcentage de relances au préflop. Si l’on soustrait la part de calls du VPIP, on obtient le PFR.",
            detail = "L’écart (gap) entre VPIP et PFR révèle la tendance au call. Un calling station a un VPIP élevé mais un PFR bas, tandis qu’un joueur agressif a un écart étroit entre les deux.",
            example = "Un joueur VPIP 25 %, PFR 20 % a ouvert la plupart de ses pots par une relance."
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In. Ouvrir en premier par une relance dans un pot où personne n’est encore entré, ou la range correspondante.",
            detail = "La range RFI change complètement selon la position. UTG ouvre tight, le BTN ouvre large. Le scénario RFI de l’onglet GTO de cette application est la range d’ouverture précoce selon position et stack.",
            example = "La RFI du BTN va large, autour de 40 % supérieurs, tandis que la RFI UTG commence vers 12 % supérieurs."
        ),
        "open-raise" to GlossaryText(
            name = "Open raise (ouverture)",
            shortDefinition = "Action d’ouvrir le coup par une relance supérieure aux blinds alors que personne n’a encore payé dans le pot.",
            detail = "On ouvre généralement vers 2 à 2.5BB. Il faut appliquer la même taille d’ouverture à toute la range de façon cohérente pour empêcher l’adversaire de resserrer votre main.",
            example = "Avec un stack de 100BB, si l’ouverture BTN est unifiée à 2.5BB, on peut mélanger mains fortes et faibles dans les calls."
        ),
        "three-bet" to GlossaryText(
            name = "3-Bet",
            shortDefinition = "Rerelance après une open raise. On compte la BB comme 1-bet et l’ouverture comme 2-bet, donc la troisième mise est le 3-bet.",
            detail = "La range de 3-bet mélange mains de valeur et bluffs. Si l’adversaire paie large comme en défense BB, le 3-betteur prend l’initiative en IP ; s’il est OOP, il augmente les folds plutôt que les calls.",
            example = "Si le BTN ouvre à 2.5BB, le 3-bet de la BB relance souvent vers 9 à 10BB."
        ),
        "four-bet" to GlossaryText(
            name = "4-Bet",
            shortDefinition = "Rerelance après un 3-bet. La séquence est généralement open → 3-bet → 4-bet, l’une des plus grosses mises préflop.",
            detail = "La range de 4-bet est très tight (AA, KK, AKs, etc.). Si un 5-bet suit, on est presque en duel à tapis. Avec un stack court, le 4-bet devient de fait un tapis engagé.",
            example = "Ouverture UTG, 3-bet du BTN, puis 4-bet UTG : on se resserre le plus souvent sur un duel AA/KK/AKs."
        ),
        "squeeze" to GlossaryText(
            name = "Squeeze",
            shortDefinition = "Jouer un 3-bet depuis derrière après qu’un joueur a ouvert et un autre a payé. Cela met la pression sur les deux mises adverses.",
            detail = "Le squeeze met la pression à la fois sur l’ouvreur et sur le caller. Dans un pot multiway, réduire le field par un 3-bet plutôt que par un call est souvent avantageux : c’est une technique représentative du jeu de position avancé.",
            example = "Ouverture UTG, call HJ, puis le BTN squeeze en 3-bet jusqu’à des mains de force moyenne."
        ),
        "suited-connectors" to GlossaryText(
            name = "Suited connectors",
            shortDefinition = "Main suited dont les rangs sont consécutifs. Par exemple 76s, T9s, JTs.",
            detail = "Face à une petite paire, la probabilité de toucher au flop est plus faible, mais la main peut évoluer en quinte, couleur ou double paire, donc la réalisation de l’équité est bonne. Surtout en IP, la valeur en call est relativement élevée.",
            example = "T9s qui touche un flop 8♥ 7♥ J♥ peut évoluer jusqu’à une quinte flush nuts."
        ),
        "broadway" to GlossaryText(
            name = "Broadway",
            shortDefinition = "Nom collectif des mains incluant les rangs T·J·Q·K·A. Elles forment le segment le plus haut de la quinte.",
            detail = "Les mains broadway forment des cartes hautes ou paires relativement fortes et, avec un A, apportent aussi l’avantage de kicker. Dans la communauté, on parle de broadway range pour désigner le segment fort.",
            example = "KQo, JTo, ATs appartiennent tous à broadway."
        ),
        "kicker" to GlossaryText(
            name = "Kicker",
            shortDefinition = "Carte haute restante qui départage les mains à égalité, comme une paire. Par exemple, avec une paire d’As, si ma deuxième carte est forte, j’ai l’avantage de kicker.",
            detail = "À paire égale, le kicker le plus haut gagne. Pour AK vs AQ, lorsqu’une paire d’As sort, le kicker K bat le kicker Q. Une main dominée (dominated) perd le plus souvent à cause d’un kicker plus faible ou d’une carte haute inférieure à celle de l’adversaire.",
            example = "Board A♠ 9♦ 4♣ 2♠ 7♥, mes cartes A♥ K♦ contre A♥ Q♦ → victoire au kicker K."
        ),
        "domination" to GlossaryText(
            name = "Domination (main dominée)",
            shortDefinition = "Relation où ma carte haute recoupe celle de l’adversaire et où son kicker est plus fort, donc je perds chaque fois que l’adversaire touche.",
            detail = "Par exemple AQ contre AK. Quand un As tombe, les deux ont une paire d’As mais je perds au kicker, et si une Q tombe, AK forme une double paire devant. Une main dominée perd beaucoup d’équité, donc il faut payer prudemment.",
            example = "K9s face à AKo adverse, si un K tombe au board, l’adversaire gagne avec paire de K et kicker A."
        ),
        "streets" to GlossaryText(
            name = "Streets (tours d’enchères)",
            shortDefinition = "Étapes de progression du coup. Préflop → flop → turn → river, au total cinq segments appelés streets.",
            detail = "À chaque fin de street, le tour d’enchères se clôt et une nouvelle carte du board est révélée. Le turn et la river sont aussi appelés Fourth Street et Fifth Street.",
            example = "Dire j’ai misé au turn signifie que j’ai misé alors que le board comptait 4 cartes."
        ),
        "preflop" to GlossaryText(
            name = "Préflop",
            shortDefinition = "Premier segment où l’on mise uniquement avec ses cartes privées, avant la révélation du board.",
            detail = "Toute la matrice 13×13 de l’onglet GTO de cette application concerne les décisions préflop. Si l’on divise correctement range, call et fold dès le préflop, les streets suivantes deviennent bien plus faciles.",
            example = "Coucher 72o en UTG est la première décision de base au préflop."
        ),
        "flop" to GlossaryText(
            name = "Flop",
            shortDefinition = "Deuxième street, où 3 cartes du board sont révélées d’un coup.",
            detail = "Au flop, il faut lire la texture : board wet ou dry, two-tone ou non, présence d’une paire, etc. Sur un board dry, on mise petit avec les mains fortes ; sur un board wet, on mélange valeur et tirages.",
            example = "Sur un flop sec comme 7♦ 2♣ 4♠, une petite mise avec une overpair convient, alors que sur un flop wet comme J♥ T♥ 8♠ il faut une approche plus prudente."
        ),
        "board-texture" to GlossaryText(
            name = "Texture du board",
            shortDefinition = "Caractère du board. Point de vue pour lire le board : dry ou wet, suits qui se recoupent ou non, présence d’une paire, etc.",
            detail = "La texture détermine qui peut miser le plus fort. Par exemple, dans un pot relancé, un board sec avantagent l’agresseur préflop, tandis qu’un board wet renforce la range du caller.",
            example = "A♠ 7♦ 2♣ (sec), la range d’As est forte ; 9♥ 8♥ 7♣ (wet), les tirages quinte et couleur se multiplient."
        ),
        "turn" to GlossaryText(
            name = "Turn",
            shortDefinition = "Segment où la quatrième carte du board est révélée après le flop. On l’appelle aussi Fourth Street.",
            detail = "Au turn, les outs restants sont divisés par deux. Un tirage calculé ×4 au flop avec la règle du 2 et du 4 doit se calculer ×2 à partir du turn. Les overcards se renforcent et le sens de la showdown value grandit.",
            example = "Un tirage couleur à 9 outs au flop compte toujours 9 outs au turn, mais la probabilité jusqu’à la river se voit en ×2 et non en ×4."
        ),
        "river" to GlossaryText(
            name = "River",
            shortDefinition = "Segment où la cinquième et dernière carte du board est révélée. Quand les mises de cette street s’achèvent, on passe à l’abattage.",
            detail = "À la river, le board ne se complète plus : c’est le segment où l’on compte précisément les ratios de bluff et de call face à toute la range adverse. L’onglet river solver de cette application calcule ce segment en CFR+.",
            example = "Si je mise 75 % du pot à la river, l’adversaire doit défendre au minimum environ 57 % de range selon le MDF pour ne pas perdre."
        ),
        "c-bet" to GlossaryText(
            name = "Continuation bet (C-Bet)",
            shortDefinition = "Action du dernier agresseur préflop (le relanceur) qui continue de miser au flop.",
            detail = "Le c-bet prolonge l’initiative prise au préflop jusqu’au postflop. En mélangeant bluffs et mains de valeur, à chaque call adverse on peut continuer à mettre la pression en construisant un gros pot plus tard.",
            example = "Le BTN fait une open raise et le flop A♦ 7♣ 2♠ sort : si le BTN continue de miser, c’est un c-bet."
        ),
        "barrel" to GlossaryText(
            name = "Barrel (double/triple barrel)",
            shortDefinition = "Miser aussi au turn après le c-bet s’appelle double barrel ; miser jusqu’à la river, triple barrel.",
            detail = "Le barrel resserre continuellement la range de call adverse par la pression. Plus le board se renforce, plus on augmente la part de valeur, et l’on ne mélange des bluffs que lorsque le board fait peur. Miser aveuglément trois fois est une erreur fréquente.",
            example = "C-bet au flop → barrel au turn → bluff à la river : cette mise continue est un triple barrel."
        ),
        "semi-bluff" to GlossaryText(
            name = "Semi-bluff",
            shortDefinition = "Miser ou relancer avec un tirage qui perd pour l’instant mais peut s’améliorer.",
            detail = "Le semi-bluff gagne de deux façons : l’adversaire se couche, ou la main se complète à la street suivante. Les tirages couleur et quinte en sont représentatifs.",
            example = "Relancer au turn avec un tirage couleur : l’adversaire peut se coucher, ou la couleur se complète à la river pour gagner."
        ),
        "bluff" to GlossaryText(
            name = "Bluff",
            shortDefinition = "Jouer comme si l’on avait une main forte par une mise ou une relance, alors que la main actuelle ne peut pas gagner, pour faire coucher l’adversaire.",
            detail = "Le bluff s’appuie sur la capacité de fold adverse (absence de mains payantes) et sur l’histoire de ma mise. On ne mise pas au hasard : on construit en équilibrant avec la range de valeur.",
            example = "À la river, ma main n’est qu’une carte haute, mais je ne bluffe que dans les zones où la texture du board me fait paraître fort."
        ),
        "value-bet" to GlossaryText(
            name = "Mise de valeur (value bet)",
            shortDefinition = "Miser avec une main que l’on estime gagnante pour l’instant, afin d’inciter l’adversaire à payer.",
            detail = "Le but de la mise de valeur est de grossir le pot. Miser trop gros fait coucher les mains faibles et perd de la valeur ; miser trop petit n’extrait pas le maximum. On choisit la taille en anticipant la range de call adverse.",
            example = "Quand une quinte se complète, je mise 75 % du pot en visant la range de call des doubles paires et des sets."
        ),
        "float" to GlossaryText(
            name = "Float (floating)",
            shortDefinition = "En IP, payer le c-bet sans relancer immédiatement, pour prendre l’initiative à la street suivante.",
            detail = "Floating signifie payer avec l’intention de continuer le bluff à la street suivante. On flotte souvent avec une middle pair ayant de la showdown value ou un tirage backdoor. On l’utilise rarement en OOP.",
            example = "Le BTN c-bet au flop, HJ paie avec une middle pair, et au turn si l’adversaire checke, on vise alors le bluff."
        ),
        "donk-bet" to GlossaryText(
            name = "Donk bet",
            shortDefinition = "Au postflop, le joueur OOP mise en premier, avant le tour de l’agresseur préflop (IP).",
            detail = "Contrairement à son nom, le donk bet n’est pas une erreur. Sur certaines textures, quand la range OOP est plus forte (par exemple pot relancé adverse, board wet), il existe un jeu de solveur qui mise de façon proactive.",
            example = "Sur un flop payé par la BB J♥ T♥ 8♠, la BB mise en premier en donk bet."
        ),
        "probe-bet" to GlossaryText(
            name = "Probe bet",
            shortDefinition = "Après un check au flop de l’IP ou un passage adverse, miser en premier au turn pour tester la range adverse.",
            detail = "Le probe bet mélange mains à faible showdown value et bluffs pour exploiter les zones où l’adversaire a checké au turn. Il s’associe au float pour construire l’initiative au turn.",
            example = "Après un check-check au flop, si l’IP probe bet au turn, les mains faibles de la range de call adverse se couchent."
        ),
        "check-raise" to GlossaryText(
            name = "Check-raise",
            shortDefinition = "Action consistant à checker puis à relancer la mise adverse. Utilisable en piège de valeur comme en bluff.",
            detail = "Le check-raise donne une impression forte à l’adversaire, mais fait facilement perdre l’initiative aux streets suivantes, donc la construction de la range est importante. Le check-3bet de la BB préflop est aussi une forme de check-raise.",
            example = "Checker au flop puis relancer le c-bet adverse permet de mélanger mains fortes et tirages semi-bluff."
        ),
        "draw" to GlossaryText(
            name = "Tirage (draw)",
            shortDefinition = "Main incomplète pour l’instant, qui peut se renforcer avec la prochaine carte.",
            detail = "Tirages représentatifs : tirage couleur (4 cartes du même suit, 9 outs), tirage quinte ouverte par les deux bouts (OESD, 8 outs des deux côtés), gutshot (4 outs intérieurs). Le tirage justifie les calls, semi-bluffs et floats.",
            example = "Board J♥ 9♥ 4♣, mes cartes A♥ K♥ : c’est un tirage couleur qu’une carte cœur au turn ou à la river complète."
        ),
        "backdoor" to GlossaryText(
            name = "Backdoor",
            shortDefinition = "Tirage qui ne se complète que si le turn ET la river tombent favorablement. Si une seule carte au turn touche, la probabilité backdoor ne se réalise pas.",
            detail = "Un tirage couleur ou quinte backdoor donne peu de raisons de payer au flop, mais s’il devient backdoor au turn, il justifie un barrel bluff à la river. C’est l’une des raisons du float.",
            example = "Avec deux cœurs au flop, si un cœur tombe au turn, on peut planifier un bluff à la river lorsque l’adversaire checke."
        ),
        "overpair" to GlossaryText(
            name = "Overpair",
            shortDefinition = "Pocket pair supérieure au rang le plus haut du board. Par exemple AA sur un board K♦ 9♣ 4♠.",
            detail = "L’overpair est très forte au flop, mais sa valeur chute quand les overcards s’accumulent au turn et à la river. Une underpair désigne une pocket pair inférieure aux cartes hautes du board.",
            example = "Avec 99 en main sur un flop K♦ 9♣ 4♠, j’ai un set, et une pocket KK devient une overpair."
        ),
        "nut" to GlossaryText(
            name = "Les nuts (main maximum)",
            shortDefinition = "Main la plus forte possible sur le board actuel. C’est la meilleure main pouvant gagner.",
            detail = "Les nuts changent selon la composition du board. Si une couleur est complète au board, une pocket pair n’est pas les nuts : la main avec la plus haute couleur le devient. On dit aussi les nuts.",
            example = "Sur un board A♠ K♠ Q♠ J♠, le joueur qui a T♠ détient les nuts avec une quinte flush royale."
        ),
        "made-hand" to GlossaryText(
            name = "Main faite (made hand)",
            shortDefinition = "Main déjà complète (paire ou mieux) si l’on allait à l’abattage immédiatement. Concept opposé au tirage.",
            detail = "La main faite joue sur sa valeur actuelle, le tirage joue sur sa valeur future. Cette distinction est le point de départ du choix call/mise au postflop.",
            example = "Sur un board Ks Qd 7c, une main avec un K est une main faite paire de K, et J♠ T♠ est un tirage quinte."
        ),
        "equity" to GlossaryText(
            name = "Équité (equity)",
            shortDefinition = "Ma part du pot si l’on va à l’abattage. Généralement exprimée en pourcentage de victoire.",
            detail = "L’équité partage aussi les égalités. Par exemple, AA contre KK à tapis préflop vaut environ AA 82 % contre KK 18 % d’équité. L’onglet simulateur de victoire de cette application calcule cette part par Monte Carlo.",
            example = "Pot de 100 et mon équité de 60 % : ma part de ce pot vaut 60 en espérance."
        ),
        "simulator" to GlossaryText(
            name = "Simulation Monte Carlo",
            shortDefinition = "Méthode répétant des simulations aléatoires pour estimer l’équité. Si les cartes du board ne sont pas encore connues, on les tire au hasard pour approximer le taux de victoire.",
            detail = "L’onglet simulateur de victoire de cette application exécute par défaut 500 000 essais pour réduire l’erreur, et sans C++ natif, un fallback JVM effectue le même calcul (fonctionne de même en QA desktop).",
            example = "Simuler AsKd contre une range QQ+ 500 000 fois fait converger l’équité de AK vers environ 35 à 40 %."
        ),
        "pot-odds" to GlossaryText(
            name = "Pot odds",
            shortDefinition = "Ratio entre le pot à gagner et le montant à payer pour call. Si mon équité dépasse ce ratio, le call est favorable en EV.",
            detail = "Formule : équité requise = montant du call / (pot + mise adverse + mon call). Par exemple pot 100, mise adverse 50 → call de 50 requis, donc équité requise 50/(100+50+50)=25 %. Si ma probabilité de tirage dépasse 25 %, je paie.",
            example = "Pot 90, mise adverse 30 → équité requise 30/(90+30+30)=20 %. Un tirage à 9 outs vaut environ 19 % au turn, donc call/fold est limite."
        ),
        "outs" to GlossaryText(
            name = "Outs (règle du 2 et du 4)",
            shortDefinition = "Nombre de cartes complétant le tirage (les outs). Au flop on calcule approximativement le taux de victoire (%) en outs×4, au turn en outs×2.",
            detail = "Un tirage couleur à 9 outs se complète à environ 36 % au flop et 18 % au turn. C’est une approximation pour les cartes restantes, utilisée pour juger vite le call face aux pot odds.",
            example = "Un tirage quinte ouverte (8 outs) a environ 32 % de chances au flop, donc dans un pot requérant 25 % d’équité, le call est favorable."
        ),
        "expected-value" to GlossaryText(
            name = "EV (espérance de gain)",
            shortDefinition = "Valeur indiquant combien chaque choix fait gagner ou perdre en moyenne à long terme. Répéter un choix à EV positive finit par être rentable.",
            detail = "EV = (probabilité de gagner × montant gagné) − (probabilité de perdre × montant perdu). Toutes les actions du GTO et des solveurs s’expriment en maximisant ou en équilibrant l’EV.",
            example = "Un call gagnant 100 avec 60 % de chances et perdant 50 avec 40 % de chances a une EV de 0.6×100 − 0.4×50 = +40."
        ),
        "mdf" to GlossaryText(
            name = "MDF",
            shortDefinition = "Fréquence minimale de défense (Minimum Defense Frequency) : contre une mise adverse, il faut garder au moins ce ratio de calls pour ne pas être annulé par les bluffs.",
            detail = "Formule : MDF = pot / (pot + mise adverse). Par exemple pot 100, mise adverse 100 → MDF de 50 %, donc il faut payer avec plus de la moitié de la range. En défendre moins permet à l’adversaire de profiter en auto-bluffant avec n’importe quelle main.",
            example = "Pot 100, mise adverse 75 → MDF ≈ 57 %. Il faut défendre 57 %, y compris le bas de la range de call avec des mains faibles."
        ),
        "spr" to GlossaryText(
            name = "SPR (Stack-to-Pot Ratio)",
            shortDefinition = "Valeur du stack effectif divisée par le pot actuel. Indique la profondeur du stack par rapport au pot.",
            detail = "Avec un SPR bas (par exemple 3 ou moins), on s’engage facilement avec une main forte ; avec un SPR élevé (10 et plus), on joue lentement en misant sur les mains faites (set, double paire, quinte). La profondeur préflop (25BB, etc.) influence aussi le SPR.",
            example = "Stack effectif 200, pot 40 → SPR=5. Avant de construire un gros pot après le flop, il faut examiner la force de la main avec plus de soin."
        ),
        "effective-stack" to GlossaryText(
            name = "Stack effectif",
            shortDefinition = "Le plus petit des deux stacks des joueurs. Il détermine le montant maximal réellement en jeu.",
            detail = "Si mon stack est de 200 et celui de l’adversaire de 50, le stack effectif est de 50. L’équité, l’EV à tapis et le SPR doivent tous se calculer sur le stack effectif pour être exacts.",
            example = "Dans un duel 100BB contre 30BB, la range préflop se lit avec un stack effectif de 30BB."
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal. Stratégie équilibrée qui ne perd pas, quelle que soit la réponse adverse. On équilibre valeur et bluffs pour créer un état impossible à exploiter.",
            detail = "Le GTO n’est pas une réponse unique à toujours suivre, mais une stratégie de garantie minimale qui ne perd pas d’EV face à n’importe quelle contre-stratégie adverse. Les ranges et les résultats du solveur CFR+ de cette application approximent cette solution équilibrée.",
            example = "À la river, mixer valeur et bluffs dans un ratio fixe fait que, que l’adversaire paie beaucoup ou peu, je conserve l’EV conçue."
        ),
        "solver" to GlossaryText(
            name = "Solveur (calculateur CFR+)",
            shortDefinition = "Programme qui calcule la solution d’équilibre GTO sur un spot donné. Par simulations répétées (CFR+), on obtient les fréquences de mise/call/fold pour chaque main.",
            detail = "L’onglet river solver de cette application reçoit le board à 5 cartes et les deux ranges pour obtenir une solution approchée en CFR+. Le résultat du solveur n’est pas un ordre à toujours faire, mais une référence montrant fréquences et EV proches de l’équilibre.",
            example = "Board Ks Qd 7c 4h 2s, pot 18, quand l’OOP mise à 75 %, la solution du solveur est la sortie par défaut de l’onglet river de cette application."
        ),
        "river-solver" to GlossaryText(
            name = "River solver",
            shortDefinition = "Solveur dédié aux spots à la river. Le board à 5 cartes étant fixe, il calcule les fréquences de mise/call/fold et l’EV des deux ranges.",
            detail = "À la river, aucune carte ne s’ouvre plus, donc le jeu tend vers une somme constante. On doit avoir EV range OOP + EV range IP = taille du pot, ce qui sert aussi à vérifier la cohérence du solveur.",
            example = "Sur un spot river à pot de 18, si la somme des EV des deux ranges tend vers 18, le calcul est cohérent."
        ),
        "mixed-strategy" to GlossaryText(
            name = "Stratégie mixte (mix)",
            shortDefinition = "Stratégie répartissant les actions probabilistiquement, par exemple parfois miser et parfois checker avec la même main.",
            detail = "Les couleurs divisées des cellules de la matrice et les fréquences du solveur de cette application sont des mixes. Par exemple, répartir AKs en 70 % raise et 30 % call rend la main adverse indetectable et équilibre l’EV.",
            example = "Répartir QQ sur un spot de 3-bet en 60 % 3-bet et 40 % call est une stratégie mixte."
        ),
        "blockers" to GlossaryText(
            name = "Blockers",
            shortDefinition = "Effet par lequel mes cartes réduisent le nombre de combos de mains fortes (ou de mains de call faibles) adverses. Base des bluffs et des calls.",
            detail = "Par exemple, s’il y a un A au board et que je tiens un A, les combos d’As adverses diminuent et le bluff réussit plus facilement. À l’inverse, si je bloque les mains que l’adversaire paiera, la probabilité de bluff catch baisse.",
            example = "Dans un bluff à la river, si je tiens les cartes A représentatives de la range de call adverse, le taux de réussite du bluff augmente."
        ),
        "equity-realization" to GlossaryText(
            name = "Réalisation de l’équité",
            shortDefinition = "Part de mon équité qui se concrétise réellement en abattage ou en gain du pot. Le taux de réalisation dépend de la position et de la capacité de jeu.",
            detail = "Même avec la même équité brute, en OOP l’adversaire peut faire abandonner le pot ou bloquer mon tirage, ce qui fait chuter la réalisation. Floating et relancer sont des moyens d’augmenter la réalisation.",
            example = "Avec la même équité de 55 %, en IP on réalise la plupart, alors qu’en OOP on n’en réalise que 70 %."
        ),
        "showdown-value" to GlossaryText(
            name = "Showdown value",
            shortDefinition = "Degré auquel on peut gagner en allant jusqu’au bout sans miser. Désigne des mains qui ne gagnent qu’à l’abattage, comme une paire faible.",
            detail = "Une main avec showdown value peut gagner discrètement en check-call, mais si l’on mise gros, seules les mains plus fortes restent et l’on perd. C’est un concept facile à confondre avec le bluff catching.",
            example = "Sur un board A Q 7 4 2, la paire de K (middle pair) a de la showdown value, donc check-call est souvent la réponse principale."
        ),
        "bluff-catcher" to GlossaryText(
            name = "Bluff catcher",
            shortDefinition = "Main qui ne bat que les bluffs adverses. Désigne les mains faibles à l’abattage qui servent de base au call à la river.",
            detail = "Un bluff catcher bat la zone de bluff adverse mais perd contre toute la zone de valeur. Il faut donc juger uniquement selon les pot odds et le MDF, en se demandant à quelle fréquence payer, et non payer toujours au feeling.",
            example = "Pot 100, mise adverse de 50 à la river, MDF de 67 % : on paie avec le haut des bluff catchers et on se couche avec le bas."
        ),
        "tilt" to GlossaryText(
            name = "Tilt",
            shortDefinition = "État où des perturbations émotionnelles (série perdante, bad beat) poussent à répéter des décisions pires que d’habitude.",
            detail = "Le tilt est un problème de gestion, pas de niveau. Des règles comme le stop-loss (pause après une perte donnée), la limitation de durée de session et la relecture des décisions indépendamment du résultat réduisent le tilt.",
            example = "Après des défaites en série, payer à répétition de façon forcée avec des mains dominées est le tilt typique."
        ),
        "bad-beat" to GlossaryText(
            name = "Bad beat",
            shortDefinition = "Perdre alors que l’on était en situation écrasante. Défaite rare en probabilité mais qui se ressent fort.",
            detail = "Le bad beat n’est pas le résultat d’un bon jeu. L’espérance à long terme reste correcte : il ne faut pas évaluer une décision au seul résultat (erreur de resulting). La relecture de main doit juger à l’EV au moment de la décision, pas au résultat.",
            example = "AA contre 22, deux 2 tombent au board et la pocket pair gagne : se faire retourner avec 95:5 d’équité est un bad beat."
        ),
        "cooler" to GlossaryText(
            name = "Cooler",
            shortDefinition = "Situation où les deux mains sont très fortes et où l’on perd inévitablement un gros pot. On dit aussi cold deck.",
            detail = "Le cooler est une situation structurelle indépendante du jeu. AA contre KK, set contre set supérieur, couleur contre couleur supérieure en sont représentatifs. On ne peut pas l’éviter : il ne reste qu’à accumuler l’EV sur le long terme.",
            example = "Mon KK contre AA adverse à tapis préflop : même en jouant bien des deux côtés, l’un des deux subit un cooler."
        ),
        "call-station" to GlossaryText(
            name = "Calling station",
            shortDefinition = "Argot désignant un type de joueur qui paie trop souvent, trop faible, en ne faisant que payer. Vulnérable aux mises de valeur, il se couche mal face aux bluffs.",
            detail = "Face à un calling station, il faut réduire les bluffs et miser des valeurs un peu plus épaisses (y compris la thin value) : c’est la méthode droite. Un VPIP élevé mais un PFR bas est le schéma typique.",
            example = "Plutôt que de bluffer à la river, miser gros quand je gagne pour susciter le call est l’exploitation du calling station."
        ),
        "protection" to GlossaryText(
            name = "Protection (mise de protection)",
            shortDefinition = "Miser pour protéger une main gagnante pour l’instant mais exposée à beaucoup d’outs de retournement. Le but est de faire payer le tirage adverse.",
            detail = "La protection n’a pas pour but de faire payer une meilleure main : c’est une mise défensive pour empêcher un tirage faible de se compléter gratuitement. Mais ce n’est pas toujours rentable, et les solveurs modernes l’expliquent plutôt par la construction des ratios valeur/bluff.",
            example = "Avec une top pair sur un board à tirage couleur, une mise moyenne dégrade les pot odds du tirage adverse."
        ),
        "implied-odds" to GlossaryText(
            name = "Implied odds",
            shortDefinition = "Récompense réelle d’un call intégrant la possibilité de prendre plus de jetons à l’adversaire aux streets suivantes.",
            detail = "Les pot odds ne regardent que le pot actuel, alors que les implied odds ajoutent le montant gagné plus tard si l’on gagne. Dans la chasse au set ou les calls de tirage, si l’on peut prendre tout le stack adverse en touchant un set ou une couleur, le call peut être favorable malgré des odds actuelles défavorables.",
            example = "Pot 100, call de 25 pour chasser le set : si l’on peut prendre le stack adverse de 300 en touchant, le call est justifié en intégrant les implied odds."
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "Reverse implied odds",
            shortDefinition = "Situation où, même en complétant le tirage, on perd face à une main adverse plus forte et l’on perd encore plus. Inverse des implied odds.",
            detail = "Un tirage couleur ou quinte bas peut se compléter alors que l’adversaire détient déjà une couleur ou une quinte supérieure. Si les reverse implied odds sont grandes, le call semble convenir aux pot odds actuels mais devient perdant.",
            example = "Sur un board J♥ T♥ 8♠, payer avec un tirage cœur bas, puis un cœur tombe à la river et l’adversaire a une couleur supérieure : c’est un exemple de reverse implied odds."
        ),
        "bet-sizing" to GlossaryText(
            name = "Taille de mise (bet sizing)",
            shortDefinition = "Technique pour choisir le montant de mise selon la situation. À main égale, la répartition call/fold adverse change selon la taille.",
            detail = "Les solveurs pensent généralement la range adverse en quelques tailles standard (par exemple 33 %, 75 %, 125 % du pot). Appliquer la taille de façon cohérente à toute la range rend votre main difficile à resserrer pour l’adversaire.",
            example = "Unifier l’open raise à toujours 2.5BB empêche l’adversaire de vous lire même en mélangeant mains fortes et bluffs."
        ),
        "overbet" to GlossaryText(
            name = "Overbet",
            shortDefinition = "Miser plus que le pot. Généralement, miser 125 % du pot ou plus est un overbet.",
            detail = "L’overbet maximise la fold equity et met la pression sur la range de force moyenne adverse. Il s’emploie surtout à la river avec un avantage de nuts, en laissant à l’adversaire une décision difficile call/fold.",
            example = "À la river, quand j’ai beaucoup des meilleures mains possibles et que la range adverse est weak, miser 150 % du pot est représentatif."
        ),
        "pot-control" to GlossaryText(
            name = "Contrôle du pot (pot control)",
            shortDefinition = "Jouer pour empêcher le pot de grossir avec une main ayant de la showdown value mais trop ambiguë pour construire un gros pot.",
            detail = "En checkant back ou en misant petit pour garder le pot petit, on évite de perdre un gros pot face à une main plus forte adverse. Cela sert aux mains comme la middle pair, qui peuvent gagner mais supportent mal un gros call.",
            example = "Au turn, checker avec une middle pair pour garder le pot petit est du pot control."
        ),
        "thin-value" to GlossaryText(
            name = "Thin value",
            shortDefinition = "Mise de valeur fine. Petite mise de valeur dont la probabilité de gain est élevée, mais qui ne fait payer que des mains presque toujours plus fortes en face.",
            detail = "La thin value vise jusqu’à la range de call faible adverse. Trop souvent, elle perd répétitivement face aux bluff catchers ; trop rarement, elle laisse du profit. Le solveur équilibre en concevant finement le bas de la range de valeur.",
            example = "À la river, miser seulement 25 % du pot avec une top pair pour faire payer les bluff catchers et les paires faibles adverses est de la thin value."
        ),
        "hero-call" to GlossaryText(
            name = "Hero call",
            shortDefinition = "Call d’une main ambiguë mathématiquement à un gros montant, fondé sur l’intuition et l’analyse adverse, pour attraper un bluff.",
            detail = "Le hero call ne se justifie que si l’on a observé que l’adversaire bluffe souvent. En critères GTO, ce sont des mains limites incluses dans la fréquence de call, mais en pratique la lecture du profil adverse est l’essentiel.",
            example = "Payer une grosse mise à la river avec une main niveau carte haute pour attraper les bluffs répétés adverses est un hero call."
        ),
        "range-advantage" to GlossaryText(
            name = "Avantage de range",
            shortDefinition = "Avantage venant du fait d’avoir globalement une range plus forte que l’adversaire, comme l’agresseur préflop.",
            detail = "L’agresseur détient plus de mains fortes que l’adversaire au flop, donc il peut miser plus souvent et plus gros. Associé au concept inverse d’avantage de nuts (ratio de meilleures mains), il justifie les tailles du solveur.",
            example = "Après une ouverture BTN, si le flop A K 2 sort, la range du BTN contient beaucoup de AK et lui donne un avantage de range sur la BB."
        ),
        "nut-advantage" to GlossaryText(
            name = "Avantage de nuts",
            shortDefinition = "Degré d’avantage consistant à détenir plus souvent que l’adversaire les meilleures mains possibles (les nuts) sur le board.",
            detail = "Un grand avantage de nuts permet de mettre la pression par de grosses tailles ou overbets ; un petit avantage impose de petites tailles ou des checks pour équilibrer. Le solveur choisit la taille selon cet indicateur.",
            example = "Sur un board monochrome, si la probabilité d’avoir une couleur est plus élevée chez moi que chez l’adversaire, l’avantage de nuts est de mon côté."
        ),
        "range-narrowing" to GlossaryText(
            name = "Resserrement de range",
            shortDefinition = "Processus consistant à resserrer la range adverse à chaque action (call/raise/fold) observée.",
            detail = "Toute action apporte de l’information. Si l’adversaire paie, il reste des mains faibles et des tirages forts ; s’il relance, il reste le segment fort, etc. Plus la range se resserre, plus la précision des décisions suivantes augmente.",
            example = "Si l’adversaire fait un 3-bet, sa range se resserre sur les premiums et une partie de bluffs."
        ),
        "polarized-range" to GlossaryText(
            name = "Range polarisée",
            shortDefinition = "Range composée uniquement de mains de valeur fortes et de bluffs. Les mains intermédiaires sont presque absentes.",
            detail = "Une range polarisée s’accorde bien avec les grosses mises. L’adversaire doit payer avec les mains fortes et se coucher avec les faibles, mais l’absence de mains intermédiaires le force à une décision tranchée. La range de 4-bet en est représentative.",
            example = "La range de 4-bet, composée seulement de AA/KK/AKs et d’une partie de bluffs, est une range polarisée typique."
        ),
        "merged-range" to GlossaryText(
            name = "Range merged",
            shortDefinition = "Range continue sans rupture, des mains fortes aux mains intermédiaires.",
            detail = "Une range merged s’accorde avec les petites mises ou un jeu centré sur les calls. Les mains intermédiaires peuvent aussi gagner, ce qui rend les bluffs adverses difficiles, et l’on peut continuer à jouer avec des mains variées.",
            example = "La range de défense BB enchaîne souvent de façon merged, des paires faibles jusqu’à broadway."
        ),
        "equity-denial" to GlossaryText(
            name = "Equity denial",
            shortDefinition = "Miser pour empêcher un tirage adverse de se compléter gratuitement et bloquer sa réalisation d’équité.",
            detail = "Donner une carte gratuite à un adversaire en tirage fait réaliser son équité telle quelle. Miser pour faire payer ou coucher permet de réduire son équité. Concept proche de la protection, mais expliqué du point de vue de l’équité.",
            example = "Sur un board à tirage couleur, miser avec une top pair pour dégrader les pot odds du tirage adverse est de l’equity denial."
        ),
        "multiway" to GlossaryText(
            name = "Pot multiway",
            shortDefinition = "État où 3 joueurs ou plus participent au pot. Contrairement au heads-up, les ranges adverses se chevauchent et le jeu change.",
            detail = "En multiway, avec plusieurs adversaires, la valeur des mains fortes augmente mais les bluffs réussissent difficilement. Le floating en bonne position et la chasse au set visant un gros pot en cas de touche y brillent.",
            example = "Dans un pot multiway UTG open, HJ call, BTN call, il est difficile de construire un gros pot avec une seule paire."
        ),
        "heads-up" to GlossaryText(
            name = "Heads-up",
            shortDefinition = "Duel opposant seulement 2 joueurs. Ou situation de pot à 2 joueurs restants.",
            detail = "En heads-up, la structure des blinds et le concept de position changent, et presque toutes les mains deviennent des candidates à jouer. Le bouton alterne les blinds, et après le flop le BTN est IP et la BB est OOP.",
            example = "Quand un tournoi se réduit à 2 joueurs, on entre dans la phase heads-up où toutes les mains sont jouées très large."
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "Calcul modélisant la variation de la valeur des jetons en tournoi selon la structure des paiements. Distingue l’EV en jetons de l’EV en argent réel.",
            detail = "En fin de tournoi, le taux de conversion d’un jeton en prix réel change sans cesse. Donc à une table finale, un all-in légèrement favorable peut avoir une EV négative à cause de la pression ICM (bubble pressure).",
            example = "À la bulle, un gros stack paie facilement, mais le même call peut être perdant en ICM pour un stack intermédiaire qui, s’il est éliminé, termine sans prix."
        ),
        "bubble" to GlossaryText(
            name = "Bulle (bubble)",
            shortDefinition = "Phase juste avant le nombre de places payées en tournoi. Quand la bulle éclate, tous les joueurs restants sont payés.",
            detail = "À la bulle, le coût de l’élimination grandit et pousse au jeu tight, et les gros stacks exploitent cela pour mettre la pression. C’est le segment où l’ICM compte le plus.",
            example = "Même avec 101 joueurs restants pour 100 places payées, le chip leader peut mettre la pression préflop même avec des mains faibles."
        ),
        "variance" to GlossaryText(
            name = "Variance",
            shortDefinition = "Volatilité indiquant à quel point les résultats oscillent indépendamment du niveau.",
            detail = "Même avec une espérance positive, les résultats à court terme montent et descendent fortement à cause de la variance. Plus la variance d’un jeu est grande, plus il faut un long échantillon pour converger vers la moyenne : il ne faut pas juger le niveau aux seuls résultats courts.",
            example = "Un tournoi où l’on va souvent à tapis a plus de variance qu’un cash game, donc les séries perdantes peuvent durer longtemps."
        ),
        "bankroll" to GlossaryText(
            name = "Gestion de bankroll",
            shortDefinition = "Technique de gestion des fonds pour répartir et protéger le capital de jeu (bankroll) selon les stakes.",
            detail = "Si la bankroll est trop petite par rapport aux stakes, on peut faire faillite indépendamment du niveau. On recommande généralement au moins 20 à 30 buy-ins, et davantage pour les tournois à forte variance.",
            example = "Avec une bankroll de 200, ne jouer que des parties à buy-in de 10 rend la variance difficile à encaisser."
        ),
        "downswing" to GlossaryText(
            name = "Downswing",
            shortDefinition = "Segment de baisse où les résultats restent mauvais contrairement à l’attente.",
            detail = "Le downswing est souvent le résultat de la variance et non une chute de niveau. Dans cette période, baisser de stake et augmenter la fréquence de relecture est la démarche standard, sinon la poursuite émotionnelle mène au tilt.",
            example = "Perdre 10 buy-ins alors que l’EV à tapis sort de façon malchanceuse est un downswing."
        ),
        "regular" to GlossaryText(
            name = "Regular (reg)",
            shortDefinition = "Appellation pour un joueur habitué et compétent qui apparaît souvent dans la même partie.",
            detail = "Les duels entre regulars exigent équilibre et lecture adverse. Chacun resserre la range de l’autre en jouant, donc il est plus difficile d’y gagner de l’EV que face à un poisson.",
            example = "Les regulars aux tables high stakes connaissent mutuellement leurs fréquences de 3-bet et de bluff."
        ),
        "fish" to GlossaryText(
            name = "Fish",
            shortDefinition = "Argot pour un joueur peu compétent qui offre facilement de l’EV à ses adversaires.",
            detail = "Le fish joue de larges ranges, paie beaucoup et répète de grosses erreurs. Face à lui, réduire les bluffs et répéter des valeurs épaisses (exploiter le joueur faible) est au cœur du profit.",
            example = "Un calling station qui paie avec n’importe quelle main est un type représentatif de fish."
        ),
        "nit" to GlossaryText(
            name = "Nit",
            shortDefinition = "Type de joueur qui ne joue que de façon trop tight, presque sans bluffs.",
            detail = "Le nit ne joue que des mains fortes, donc sa range est étroite et prévisible. En revanche, un bluff contre lui fait le plus souvent coucher pour un gain immédiat, mais entre nits les pots deviennent petits.",
            example = "Face à un nit à 8 % de VPIP, une grosse mise le fait coucher le plus souvent."
        ),
        "punt" to GlossaryText(
            name = "Punt",
            shortDefinition = "Commettre une erreur évidente et coûteuse. On dit punter.",
            detail = "Le punt désigne un call très perdant en EV ou un bluff imprudent. Il survient souvent en état de tilt, et c’est le schéma à corriger en premier lors de la relecture.",
            example = "Bluffer en overbet énorme à la river avec une main air illisible est un punt."
        )
    )
}
