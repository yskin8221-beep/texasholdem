package com.holdemgto.app.data

object GlossaryTranslationsPt {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "Texas Hold'em",
            shortDefinition = "Jogo em que cada jogador recebe 2 hole cards e 5 cartas comunitárias (board) são reveladas. Você disputa com a melhor combinação de 5 cartas entre suas 2 cartas e as 5 do board, total 7 cartas.",
            detail = "As streets seguem a ordem pre-flop → flop (board com 3 cartas) → turn (board com 4 cartas) → river (board com 5 cartas). No final, os jogadores restantes revelam o melhor dos cinco (showdown) ou, se todos os oponentes desistirem, você leva o pot.",
            example = "Se minhas hole cards são As Kd e o board é Ac 9s 4h 2c 7d, o best five é o par de ases (A·A·K·9·7)."
        ),
        "blind" to GlossaryText(
            name = "Blind",
            shortDefinition = "Aposta forçada colocada antes de as cartas serem distribuídas. Há o small blind (SB) e o big blind (BB).",
            detail = "Os blinds são a base da primeira rodada de apostas. Por exemplo, num jogo de blinds 1/2, o SB coloca 1 forçado e o BB coloca 2, e depois disso o raise mínimo é de 4 ou mais, o dobro do BB.",
            example = "Num jogo 1/2, se o BTN abre para 6, o SB já colocou 1, então para dar call só precisa adicionar 5."
        ),
        "ante" to GlossaryText(
            name = "Ante",
            shortDefinition = "Fichas que todos os jogadores colocam de forma forçada antes do pre-flop, separadamente dos blinds. É um mecanismo para aumentar o pot e forçar a ação.",
            detail = "Num jogo com ante, todos já colocaram dinheiro no pot, então as pot odds para dar call ficam melhores e você joga com ranges mais amplos. Também há o caso do BB ante, em que um jogador paga por todos.",
            example = "Jogo 1/2 com BB ante de 2: o BB paga 2, e o pot já começa em 1+2+2=5."
        ),
        "pot" to GlossaryText(
            name = "Pot",
            shortDefinition = "A soma total das fichas reunidas no centro da mesa. Quem leva esse pot é o objetivo do jogo.",
            detail = "O tamanho do pot é a referência de todas as decisões. Bet sizing, pot odds, SPR, MDF e a maioria dos termos matemáticos deste app são calculados com base no pot atual.",
            example = "Com pot de 100, se o oponente aposta 50, o pot total fica 150 e, para dar call, é preciso colocar 50, então as pot odds são calculadas como 50/(100+50+50)."
        ),
        "bet" to GlossaryText(
            name = "Bet (Aposta)",
            shortDefinition = "A ação de colocar dinheiro pela primeira vez num turno em que ninguém apostou ainda.",
            detail = "Só é possível apostar quando chega a sua vez de apostar. Depois que o oponente já apostou, você se iguala a esse valor e escolhe entre call, raise e fold.",
            example = "No flop, se sou o primeiro a agir, posso apostar 40 (vs check), e o oponente responde com call, raise ou fold."
        ),
        "call" to GlossaryText(
            name = "Call (Igualar)",
            shortDefinition = "A ação de igualar o valor da aposta ou do raise do oponente para participar do pot.",
            detail = "Ao dar call, você avança para a próxima street. Porém, o call apenas aumenta o pot e não toma a iniciativa, então, ao dar call, avalie junto as pot odds e as possibilidades de jogar a mão no pós-flop.",
            example = "Se o oponente apostou 30 e o pot é 90, para dar call basta colocar 30."
        ),
        "raise" to GlossaryText(
            name = "Raise (Aumento)",
            shortDefinition = "A ação de apostar um valor maior que a aposta ou raise do oponente. Toma a iniciativa e pressiona o oponente.",
            detail = "No Texas Hold'em No Limit, é preciso dar raise com pelo menos o dobro do valor total apostado até o momento (há exceções conforme a regra). Quando o turno de raise volta, a ação é reaberta.",
            example = "Se o oponente abre para 10, é possível dar um 3-bet (re-raise) de 20 ou mais."
        ),
        "fold" to GlossaryText(
            name = "Fold (Desistir)",
            shortDefinition = "A ação de abandonar o pot e descartar as cartas. As fichas já colocadas não são devolvidas.",
            detail = "O fold não é uma derrota, é a técnica de limitar perdas. No GTO, o range inteiro é dividido entre raise, call e fold, de modo que a parte inferior fraca desiste naturalmente.",
            example = "No river, se o oponente fez uma aposta grande e minha mão é apenas um bluff catcher, quando as pot odds não compensam, o fold pode ser a resposta correta."
        ),
        "check" to GlossaryText(
            name = "Check (Passar)",
            shortDefinition = "A ação de passar o turno sem colocar fichas, quando não há valor a igualar numa aposta.",
            detail = "Check não significa 'declarar pass'. Se o oponente apostar, você precisa escolher de novo entre call, raise e fold. Armadilhas como o check-raise também partem daqui.",
            example = "No flop, faço check primeiro e, se o oponente apostar 30, escolho entre call, raise e fold."
        ),
        "all-in" to GlossaryText(
            name = "All-in",
            shortDefinition = "Colocar todas as fichas que você tem no pot. O oponente também precisa ir all-in para a disputa ser totalmente decidida.",
            detail = "O all-in pode ser menor que o stack do oponente e, nesse caso, o pot é dividido em main pot e side pot. O side pot só é disputado entre os jogadores que contribuíram para aquela parcela.",
            example = "Se meu stack é 50 e o oponente vai all-in com 100, participo do main pot apenas até 50, e o restante vira um pot separado disputado só entre os oponentes (sem mim)."
        ),
        "showdown" to GlossaryText(
            name = "Showdown",
            shortDefinition = "A etapa final em que, depois do fim das apostas no river, os jogadores restantes revelam as cartas para decidir o vencedor.",
            detail = "Se chegar ao showdown, a disputa é decidida pelo best five. O showdown value é o valor probabilístico de vencer indo até o fim sem apostas adicionais, e também é usado para mãos que vencem fracamente, como um bluff catcher.",
            example = "Se no river os dois fazem check, vai para o showdown, e quem tem o par mais alto leva o pot."
        ),
        "muck" to GlossaryText(
            name = "Muck (Descartar)",
            shortDefinition = "Desistir da disputa e descartar as cartas. Refere-se à ação de descartar sem revelar as cartas no showdown quando é certo que você vai perder.",
            detail = "Conforme as regras, mesmo uma mão vencedora pode ser tratada como perdedora se não for declarada. É preciso o oponente mostrar as cartas primeiro para nascer a obrigação de mostrar as suas.",
            example = "Se o oponente revela as cartas e confirmo que minha mão perde, posso descartar (muck) sem revelar minhas cartas."
        ),
        "limp" to GlossaryText(
            name = "Limp",
            shortDefinition = "Entrar no pot apenas dando call no valor básico dos blinds, sem um open raise.",
            detail = "Um check grátis no BB não é limp. O limp tende a entrar no pot sem iniciativa, por isso é majoritariamente evitado no GTO moderno, mas há situações especiais, como dar call de SB ou buscar um pot multiway com um par fraco.",
            example = "Depois de todos desistirem, o SB colocar só mais 1 e ir para heads-up contra o BB é o típico SB limp."
        ),
        "position" to GlossaryText(
            name = "Posição",
            shortDefinition = "A vantagem de informação de quem age por último na rodada de apostas. Divide-se em IP (in position) e OOP (out of position).",
            detail = "Quanto mais tardia a ação, mais fácil decidir após ver a ação do oponente, o que é vantajoso. Nas streets depois do pre-flop, o BTN age por último. A vantagem posicional aumenta muito o valor da mesma mão.",
            example = "Num heads-up BTN vs BB, depois do flop o BB age primeiro, então o BTN está IP e o BB está OOP."
        ),
        "button" to GlossaryText(
            name = "Button (Botão)",
            shortDefinition = "A posição do botão do dealer. No pre-flop age depois de SB e BB e, no pós-flop, age por último: é a posição mais vantajosa.",
            detail = "O BTN pode abrir com o range mais amplo e, no pós-flop, sempre decide por último, então o valor do range inteiro é o maior. O SB, à direita, fica OOP no pós-flop.",
            example = "Se todos desistem e chega a vez do BTN, é possível abrir com mãos fracas em open raise para roubar os blinds."
        ),
        "small-blind" to GlossaryText(
            name = "Small Blind (SB)",
            shortDefinition = "A posição imediatamente à esquerda do botão. No pre-flop coloca forçado metade do BB e, no pós-flop, fica OOP.",
            detail = "O SB já colocou dinheiro, mas a posição em si é desfavorável. Por isso, contra um open do BTN, geralmente mistura-se mais 3-bet do que call, e mesmo dando call é preciso considerar a dificuldade OOP pós-flop.",
            example = "Num jogo 1/2, o SB coloca 1 forçado. Se o BTN abre para 6, o SB só precisa colocar mais 5 para dar call."
        ),
        "big-blind" to GlossaryText(
            name = "Big Blind (BB)",
            shortDefinition = "A posição à esquerda do SB. Determina a unidade de aposta do pre-flop (1BB) e coloca forçado. Já está no pot, então o valor adicional de call ao defender é pequeno.",
            detail = "O BB pode fazer um 'check grátis' no pre-flop e, ao enfrentar um open, já pagou 1BB, então as pot odds de call são boas. Por isso, o range de defesa do BB é mais amplo que o das posições.",
            example = "Se o BTN abre para 2.5BB, o BB só precisa adicionar 1.5BB para dar call."
        ),
        "utg" to GlossaryText(
            name = "Under the Gun (UTG)",
            shortDefinition = "A posição imediatamente à esquerda do BB, a primeira a agir no pre-flop. Numa mesa de 6 jogadores, corresponde à early position (EP).",
            detail = "O UTG tem cinco jogadores atrás e precisa abrir o mais tight possível. Na aba de busca GTO deste app, o RFI de UTG aparece com um range muito mais estreito que o do BTN.",
            example = "Numa mesa de 6 jogadores, o RFI de UTG costuma começar com um range de aproximadamente os 10 a 13% melhores."
        ),
        "hijack" to GlossaryText(
            name = "Hijack (HJ)",
            shortDefinition = "A posição duas casas à esquerda do botão, pertencente à middle position (MP). Como CO e BTN ainda restam, exige-se um open tight.",
            detail = "Numa mesa de 6 jogadores, o HJ é a segunda posição a jogar com mais força depois do UTG. É tratado de forma similar a MP1/MP2 numa mesa de 9 jogadores.",
            example = "Depois de um open do HJ, se o CO dá 3-bet, o HJ tende a escolher fold ou 4-bet com mais frequência que call."
        ),
        "cutoff" to GlossaryText(
            name = "Cutoff (CO)",
            shortDefinition = "A posição imediatamente à direita do botão. É a late position (LP) mais vantajosa depois do BTN, permitindo opens amplos.",
            detail = "O CO precisa ter mais cautela que UTG/HJ porque o BTN ainda resta, mas, enfrentando apenas SB/BB, pode jogar de forma ampla como o BTN. O steal (roubo de blinds) também começa principalmente daqui.",
            example = "Se todos desistem e chega a vez do CO, abre-se um pouco mais tight que o BTN, mas muito mais amplo que a EP."
        ),
        "early-middle-late" to GlossaryText(
            name = "Early / Middle / Late Position",
            shortDefinition = "Nomes dos grupos de posições na mesa. Numa mesa de 6 jogadores, UTG=EP, HJ=MP, CO/BTN=LP, e SB/BB costumam ser agrupados como blinds.",
            detail = "Numa mesa de 9 jogadores, subdivide-se em EP (UTG, UTG+1, MP1), MP (MP2 etc.), MP/HJ e LP (CO, BTN). Lembrar o princípio de que, conforme esse grupo muda, o open range se amplia torna mais fácil memorizar os ranges por posição.",
            example = "O mesmo AKo, na EP, é basicamente um open, mas na LP a proporção de 3-bet aumenta muito, e a resposta muda dessa forma."
        ),
        "blind-defense" to GlossaryText(
            name = "Defesa de Blind",
            shortDefinition = "Toda a jogada de defender os blinds nas posições SB/BB respondendo a um open raise do oponente com call ou 3-bet.",
            detail = "Como você já pagou os blinds, o custo adicional do call é pequeno e o BB também tem a oportunidade de check grátis, então defende de forma ampla. Porém, o SB tem a desvantagem de estar OOP no pós-flop, então projeta-se uma proporção maior de 3-bet que de call.",
            example = "Contra um open de 2.5BB do BTN, o BB defende dando call ou 3-bet com um range de aproximadamente 30 a 40%."
        ),
        "vs-rfi" to GlossaryText(
            name = "vs RFI",
            shortDefinition = "O cenário de resposta quando o oponente faz Raise First In (primeiro open raise). Decide-se dividindo entre call, 3-bet e fold.",
            detail = "A aba 'vs RFI (defesa)' deste app é exatamente essa situação. Quanto mais vantajosa for a sua posição em relação à do oponente, maior a proporção de call; se for desfavorável, aumentam-se 3-bet ou fold.",
            example = "Contra um open do BTN, o BB responde com muitos calls; contra um open do UTG, o SB responde com uma queda brusca de calls."
        ),
        "hole-cards" to GlossaryText(
            name = "Hole Cards (Cartas na Mão)",
            shortDefinition = "As 2 cartas pessoais distribuídas viradas para baixo, sem mostrar a face, para cada jogador.",
            detail = "As hole cards não são vistas pelo oponente e, combinadas ao board, formam as 7 cartas finais. Os ranges de pre-flop são classificados pela relação de rank e naipe dessas 2 hole cards.",
            example = "As Kd é uma hole cards de ás-rei offsuit (AKo)."
        ),
        "hand-rankings" to GlossaryText(
            name = "Ranking de Mãos",
            shortDefinition = "A ordem de força das mãos de poker. De cima para baixo: royal flush > straight flush > four of a kind > full house > flush > straight > trips > two pair > one pair > high card.",
            detail = "No Hold'em, comparam-se as melhores 5 cartas escolhidas entre minhas 2 hole cards e as 5 do board, total 7 cartas. O tie (empate) só ocorre quando o best five é completamente igual e divide o pot.",
            example = "Se o board é Ks Qd 7c 4h 2s e minhas cartas são Kh 3d, a mão é um par de reis (K)."
        ),
        "suited" to GlossaryText(
            name = "Suited (Mesmo Naipe)",
            shortDefinition = "Combinação em que as 2 hole cards têm o mesmo naipe. Na notação, acrescenta-se 's'. Ex.: AKs, 76s.",
            detail = "Mãos suited têm 4 combinações de naipes, ocupando 4 combos no total. Como há possibilidade de flush draw e straight flush, são avaliadas com valor relativamente maior que as offsuit.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc — total de 4 combos formam o AKs."
        ),
        "offsuit" to GlossaryText(
            name = "Offsuit (Naipes Diferentes)",
            shortDefinition = "Combinação em que as 2 hole cards têm naipes diferentes. Na notação, acrescenta-se 'o'. Ex.: AKo, QJo.",
            detail = "As offsuit têm 4×3=12 opções de naipes, ocupando 12 combos no total. Como não têm possibilidade de flush, costumam ser avaliadas mais fracas que as suited, mas offsuits fortes (como AKo) são tratadas excepcionalmente como fortes.",
            example = "Se os naipes são diferentes, como As Kd, é AKo, com 12 combos."
        ),
        "pocket-pair" to GlossaryText(
            name = "Pocket Pair (Par na Mão)",
            shortDefinition = "Mão em que os ranks das 2 hole cards são iguais. Ex.: 77, QQ, AA.",
            detail = "Um pocket pair tem 6 combinações de naipes, ocupando 6 combos. Tem possibilidade de evoluir para um set no flop, e pares altos são jogados com força como overpair.",
            example = "77 tem 6 combos no total, como 7♠7♥, 7♦7♣ etc., e se um 7 aparece no flop, vira um set."
        ),
        "set" to GlossaryText(
            name = "Set (Trinca)",
            shortDefinition = "Quando meu pocket pair encontra uma carta do board e forma 3 cartas do mesmo rank (trips a partir de um pocket pair).",
            detail = "Distingue-se de trips completado com um par no board e 1 carta minha. O set é difícil de o oponente perceber e costuma ser tratado como uma mão forte mais escondida que trips que usam o par do board.",
            example = "Minhas hole cards 99, board 9♥ 4♣ 2♠ → set de 9."
        ),
        "combo" to GlossaryText(
            name = "Combo",
            shortDefinition = "Unidade de contagem do número de combinações reais de cartas na notação de range. O deck inteiro tem 52 cartas, e escolher 2 resulta em 1.326 combos no total.",
            detail = "Os 169 tipos de mão (13 pares + 78 suited + 78 offsuit) têm contagens diferentes de combos: par 6 combos, suited 4 combos, offsuit 12 combos. 13×6 + 78×4 + 78×12 = 1.326.",
            example = "AA tem 6 combos, AKs tem 4 combos, AKo tem 12 combos, e o AK inteiro tem 16 combos."
        ),
        "range" to GlossaryText(
            name = "Range",
            shortDefinition = "Não apenas uma mão, mas o conjunto de todas as mãos possíveis de jogar naquele momento. Estima-se o conjunto inteiro de mãos possíveis do oponente como um 'range'.",
            detail = "A habilidade no poker não vem de memorizar uma mão minha, mas de enxergar a relação entre o range do oponente e o meu range. A matriz 13×13 deste app é uma ferramenta de visualização de range, e a distribuição de cores representa as proporções de raise, call e fold.",
            example = "'Range de open do BTN' refere-se a aproximadamente os 30 a 45% melhores do deck inteiro de mãos que podem ser abertas na posição do botão."
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Sigla de Voluntarily Put money In Pot. A proporção em que você coloca dinheiro voluntariamente no pre-flop e participa do pot.",
            detail = "Casos como um check grátis no BB ou blinds forçados não contam no VPIP. Como é a proporção de entrada com call ou raise, jogadores tight têm VPIP baixo e jogadores loose têm VPIP alto. O VPIP % no topo da aba de busca GTO deste app é a taxa de participação do range daquele spot.",
            example = "Se o VPIP do range de RFI do BTN é 42%, significa que, na posição do botão, você entra no pot com combos correspondentes a 42% do deck."
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Sigla de Pre-Flop Raise. A proporção de raises no pre-flop. Se subtrair a proporção de calls do VPIP, obtém-se o PFR.",
            detail = "A diferença entre VPIP e PFR (o gap) mostra a tendência a dar call. O calling station tem VPIP alto, mas PFR baixo, enquanto jogadores agressivos têm uma distância estreita entre os dois.",
            example = "Um jogador com VPIP 25% e PFR 20% significa que a maioria dos pots em que entrou foi aberta com raise."
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In. Dar o primeiro raise abrindo num pot em que ninguém entrou, ou esse range.",
            detail = "Os ranges de RFI mudam completamente por posição. O UTG abre tight e o BTN abre amplo. O cenário 'RFI' da aba de busca GTO deste app é o range de abertura prévia por posição e stack.",
            example = "O RFI do BTN costuma ser amplo, em torno dos melhores 40%, enquanto o RFI do UTG geralmente começa no nível dos melhores 12%."
        ),
        "open-raise" to GlossaryText(
            name = "Open Raise (Abertura)",
            shortDefinition = "A ação de abrir a primeira ação dando raise maior que a aposta base (blinds) num pot em que ninguém deu call.",
            detail = "Geralmente abre-se com cerca de 2 a 2.5BB. O tamanho do open deve ser aplicado de forma consistente ao range inteiro, para dificultar que o oponente estreite sua mão.",
            example = "Com stack de 100BB, se você uniformiza o open do BTN em 2.5BB, pode jogar com mãos fortes e fracas misturadas ao dar call."
        ),
        "three-bet" to GlossaryText(
            name = "3-Bet",
            shortDefinition = "Re-raise depois de um open raise. Na forma de contar as apostas, é a terceira aposta depois de 1-bet (BB) e 2-bet (open), por isso se chama 3-bet.",
            detail = "O range de 3-bet é composto misturando mãos de valor e mãos de bluff. Se o oponente dá call amplo, como na defesa do BB, quem deu 3-bet assume a iniciativa em IP e, se não estiver em IP, aumenta os folds em vez de calls.",
            example = "Se o BTN abre para 2.5BB, o 3-bet do BB costuma ser um raise de aproximadamente 9 a 10BB."
        ),
        "four-bet" to GlossaryText(
            name = "4-Bet",
            shortDefinition = "Re-raise depois do 3-bet. Normalmente segue como open → 3-bet → 4-bet e é uma das maiores etapas de aposta do pre-flop.",
            detail = "O range de 4-bet é muito tight (AA, KK, AKs etc.). Se sair um 5-bet, é praticamente uma disputa de all-in. Com stacks curtos, o 4-bet se torna, na prática, um commit igual a all-in.",
            example = "Contra um open do UTG, o BTN dá 3-bet e o UTG dá 4-bet; a maioria se estreita para uma disputa de AA/KK/AKs."
        ),
        "squeeze" to GlossaryText(
            name = "Squeeze",
            shortDefinition = "Jogada em que um jogador abre, outro dá call e, por trás, entra-se com um 3-bet. Significa pressionar juntos os valores de call dos dois jogadores.",
            detail = "O squeeze pressiona tanto quem abriu quanto quem deu call. Num pot multiway, há muitos casos em que reduzir com 3-bet é mais vantajoso que dar call, e é uma técnica representativa de jogo posicional avançado.",
            example = "UTG abre, HJ dá call e, depois, o BTN entra com um squeeze 3-bet até com mãos de força média."
        ),
        "suited-connectors" to GlossaryText(
            name = "Suited Connectors",
            shortDefinition = "Mão com mesmo naipe e ranks consecutivos. Ex.: 76s, T9s, JTs.",
            detail = "Comparados a pares baixos, a probabilidade de acertar no flop e vencer é menor, mas podem evoluir para straight, flush e two pair, então a realization de equity é boa. Especialmente em IP, o valor de call é relativamente alto.",
            example = "Se T9s acerta um flop 8♥ 7♥ J♥, pode evoluir até um nuts straight flush."
        ),
        "broadway" to GlossaryText(
            name = "Broadway",
            shortDefinition = "Termo geral para as mãos que incluem os ranks altos T, J, Q, K, A. Formam o segmento mais alto de uma straight.",
            detail = "Mãos broadway formam high cards e one pairs relativamente fortes e, se incluem um A, também garantem vantagem de kicker. Na comunidade, usa-se como 'broadway range' para se referir ao segmento forte.",
            example = "KQo, JTo, ATs etc. pertencem todos à broadway."
        ),
        "kicker" to GlossaryText(
            name = "Kicker",
            shortDefinition = "A carta alta restante que decide a disputa em segmentos empatados, como pares. Ex.: num par de ases, se minha segunda carta é forte, há vantagem de kicker.",
            detail = "Mesmo com o mesmo one pair, quem tem kicker mais alto vence. Como AK vs AQ, quando sai um par de ases, o kicker K vence o kicker Q. Uma mão dominated costuma perder pelo kicker ou por ter a carta alta mais baixa que a do oponente.",
            example = "Board A♠ 9♦ 4♣ 2♠ 7♥, minhas cartas A♥ K♦ vs oponente A♥ Q♦ → vitória pelo kicker K."
        ),
        "domination" to GlossaryText(
            name = "Domination (Dominado)",
            shortDefinition = "A relação em que minha carta alta se sobrepõe à carta alta do oponente e o kicker dele é mais forte, então perco sempre que ele aparece.",
            detail = "Ex.: meu AQ vs AK do oponente. Quanto mais ases aparecem, os dois fazem par de ases, mas perco no kicker; e se sai um Q, o lado com AK fica à frente com two pair. Mãos dominated têm a equity bastante reduzida, então é preciso cautela ao dar call.",
            example = "K9s vs AKo (oponente): se um K sai no board, o oponente vence com par de reis + kicker A."
        ),
        "streets" to GlossaryText(
            name = "Streets (Rodadas)",
            shortDefinition = "As etapas do andamento do jogo. Na ordem pre-flop → flop → turn → river, os cinco segmentos ao todo são chamados de streets.",
            detail = "Ao fim de cada street, a rodada de apostas se fecha e uma nova carta do board é revelada. Turn e river também são chamados de Fourth Street e Fifth Street, respectivamente.",
            example = "'Apostar no turn' significa ter apostado com o board com 4 cartas reveladas."
        ),
        "preflop" to GlossaryText(
            name = "Pre-flop",
            shortDefinition = "O primeiro segmento, em que se aposta apenas com as hole cards, antes de o board ser revelado.",
            detail = "A matriz 13×13 inteira da aba GTO deste app é de decisões de pre-flop. Se no pre-flop você já dividir corretamente entre fold, call e raise, as streets seguintes ficam muito mais fáceis.",
            example = "Desistir de 72o no UTG é a primeira decisão básica do pre-flop."
        ),
        "flop" to GlossaryText(
            name = "Flop",
            shortDefinition = "A segunda street, em que 3 cartas do board são reveladas de uma vez.",
            detail = "No flop, leia a texture (textura): quão wet (molhado) é o board, se é two-tone (duas cores) e se há par. Num board dry (seco) apostam-se valores fortes com bets menores; num board wet misturam-se valor e draws.",
            example = "Num flop seco como 7♦ 2♣ 4♠, uma aposta pequena de overpair funciona; num flop molhado como J♥ T♥ 8♠, é preciso uma abordagem mais cautelosa."
        ),
        "board-texture" to GlossaryText(
            name = "Board Texture (Textura do Board)",
            shortDefinition = "A personalidade do board. É o ponto de vista para ler o board quanto a dry (seco) ou wet (molhado), naipes sobrepostos e presença de par.",
            detail = "A textura determina quem pode apostar com mais força. Ex.: num raised pot, um board seco favorece o agressor do pre-flop, e um board molhado tende a fortalecer o range de quem deu call.",
            example = "Em A♠ 7♦ 2♣ (seco), o range de ases é forte; em 9♥ 8♥ 7♣ (molhado), aumentam os straight/flush draws."
        ),
        "turn" to GlossaryText(
            name = "Turn",
            shortDefinition = "O segmento em que a quarta carta do board é revelada depois do flop. Também chamado de Fourth Street.",
            detail = "O turn é o ponto em que os outs restantes caem pela metade. Um draw que no flop era outs ×4 pela regra do 2 e 4 precisa ser calculado como ×2 a partir do turn. Overcards ficam mais fortes e o significado do showdown value aumenta.",
            example = "Um flush draw de 9 outs no flop continua com 9 outs no turn, mas a probabilidade até o river deve ser vista como ×2, não ×4."
        ),
        "river" to GlossaryText(
            name = "River",
            shortDefinition = "O segmento em que a quinta e última carta do board é revelada. Ao terminar as apostas dessa street, vai-se ao showdown.",
            detail = "No river o board não é mais completado, então é o segmento em que se conta precisamente a proporção de bluff/call contra o range inteiro do oponente. A aba 'river solver' deste app calcula exatamente esse segmento com CFR+.",
            example = "Se no river você aposta 75% do pot, o oponente precisa defender pelo menos cerca de 57% do range pelo critério do MDF para não ter prejuízo."
        ),
        "c-bet" to GlossaryText(
            name = "Continuation Bet (C-Bet)",
            shortDefinition = "Quando o último agressor (quem deu raise) do pre-flop continua apostando no flop.",
            detail = "O C-bet é a técnica de levar a iniciativa do pre-flop para o pós-flop. Misturando bluffs além do range de valor, a cada call do oponente é possível continuar pressionando e criar pots maiores depois.",
            example = "Se o BTN faz open raise e sai um flop A♦ 7♣ 2♠, o BTN continuar apostando é um C-bet."
        ),
        "barrel" to GlossaryText(
            name = "Barrel",
            shortDefinition = "Apostar também no turn depois do C-bet é o 'double barrel'; se apostar até o river, é o 'triple barrel'.",
            detail = "O barrel é a pressão que estreita continuamente o range de call do oponente. Projeta-se aumentando a proporção de valor conforme o board fortalece e misturando bluffs apenas quando assusta. Apostar três vezes sem pensar é um erro comum.",
            example = "Uma aposta contínua de flop C-bet → turn barrel → bluff no river é um triple barrel."
        ),
        "semi-bluff" to GlossaryText(
            name = "Semi-bluff",
            shortDefinition = "Apostar ou dar raise com uma mão de draw que agora está atrás, mas tem chance de melhorar.",
            detail = "O semi-bluff vence de duas formas: se o oponente desistir, ou se a mão se completar na próxima street. Flush e straight draws são representativos.",
            example = "Com um flush draw no turn, ao dar raise, o oponente pode desistir ou a mão pode se completar no river e vencer."
        ),
        "bluff" to GlossaryText(
            name = "Bluff",
            shortDefinition = "Jogada de apostar ou dar raise como se a mão fosse forte, mesmo com a mão atual incapaz de vencer, para fazer o oponente desistir.",
            detail = "O bluff se baseia na capacidade de fold do oponente (quando ele não tem mãos para dar call) e na história da sua aposta. Não se aposta sem pensar: projeta-se ajustando a proporção com o range de valor.",
            example = "No river, minha mão é apenas high card, mas só coloco o bluff num segmento em que, pela textura do board, pareço forte."
        ),
        "value-bet" to GlossaryText(
            name = "Value Bet (Aposta de Valor)",
            shortDefinition = "Apostar com uma mão julgada vencedora agora, para induzir o call do oponente.",
            detail = "O objetivo do value bet é aumentar o pot. Apostar grande demais faz mãos fracas desistirem e perde valor; apostar pequeno demais não extrai o valor máximo. Define-se o tamanho prevendo o range de call do oponente.",
            example = "Quando uma straight se completa, olha-se o range de two pair/set que o oponente pode dar call e aposta-se 75% do pot."
        ),
        "float" to GlossaryText(
            name = "Float",
            shortDefinition = "Em IP, dar call num C-bet sem dar raise imediatamente, com o plano de tomar a iniciativa na próxima street.",
            detail = "Floatar significa 'dar call com o plano de continuar o bluff na próxima street'. Usa-se principalmente para floatar com middle pairs com showdown value ou backdoor draws. Raramente se usa em OOP.",
            example = "Num flop em que o BTN deu C-bet, o HJ dá call com um middle pair e, se o oponente der check no turn, mira o bluff então."
        ),
        "donk-bet" to GlossaryText(
            name = "Donk Bet",
            shortDefinition = "No pós-flop, quando um jogador OOP aposta primeiro, antes de chegar a vez do agressor do pre-flop (IP).",
            detail = "Apesar do nome, o donk bet não é um erro. Há jogadas de solver em que, numa textura específica de board, o range OOP é mais forte (ex.: raised pot do oponente, board molhado) e aposta-se proativamente.",
            example = "Numa mesa em que o BB deu call num flop J♥ T♥ 8♠, o BB apostar primeiro é um donk bet."
        ),
        "probe-bet" to GlossaryText(
            name = "Probe Bet",
            shortDefinition = "Depois de o IP dar check no flop ou o oponente passar, apostar primeiro no turn para testar o range do oponente.",
            detail = "O probe bet mistura mãos fracas com showdown value ou bluffs para atacar o segmento em que o oponente deu check no turn. Usa-se junto com o float ao projetar a iniciativa no turn.",
            example = "Depois de um check-check no flop, se o IP dá probe bet no turn, mãos fracas do range de call do oponente desistem."
        ),
        "check-raise" to GlossaryText(
            name = "Check-raise",
            shortDefinition = "A ação de, depois de dar check, dar raise sobre a aposta do oponente. Pode ser usada tanto como armadilha de valor quanto como bluff.",
            detail = "O check-raise impressiona fortemente o oponente, mas perde-se facilmente a iniciativa nas streets seguintes, então o desenho do range é importante. O check-3bet do BB no pre-flop também é uma forma de check-raise.",
            example = "Se no flop dei check e dou raise sobre o C-bet do oponente, posso misturar mãos fortes e draws de semi-bluff."
        ),
        "draw" to GlossaryText(
            name = "Draw (Projeto)",
            shortDefinition = "Uma mão incompleta que agora não está completa, mas pode ficar forte com a próxima carta.",
            detail = "Draws representativos: flush draw (4 cartas do mesmo naipe, 9 outs), open-ended straight draw (OESD, 8 outs dos dois lados) e gutshot (4 outs internos). O draw é a base para call, semi-bluff e float.",
            example = "Com board J♥ 9♥ 4♣ e minhas cartas A♥ K♥, é um flush draw que se completa com uma carta de copas no turn ou river."
        ),
        "backdoor" to GlossaryText(
            name = "Backdoor",
            shortDefinition = "Draw que só se completa se as duas cartas, turn e river, acertarem. Se só uma carta acertar no turn, a probabilidade de 'backdoor' não se realiza.",
            detail = "Flush/straight backdoor tem base fraca para call no flop, mas, virando backdoor no turn, vira a base para um bluff de barrel no river. É um dos motivos do float.",
            example = "Com 2 cartas de copas no flop, se cai uma carta de copas no turn, quando o oponente der check é possível planejar um bluff no river."
        ),
        "overpair" to GlossaryText(
            name = "Overpair",
            shortDefinition = "Um pocket pair maior que o rank mais alto do board. Ex.: AA no board K♦ 9♣ 4♠.",
            detail = "Um overpair é muito forte no flop, mas, conforme overcards se acumulam no turn/river, seu valor cai. Já um 'underpair' é um pocket pair menor que a carta alta do board.",
            example = "Com pocket 99 num flop K♦ 9♣ 4♠, tenho um set; pocket KK é um overpair."
        ),
        "nut" to GlossaryText(
            name = "The Nuts (Nuts)",
            shortDefinition = "A mão mais forte que pode ser formada no board atual. Refere-se à maior mão possível de vencer.",
            detail = "O nuts muda conforme a composição do board. Se o board completou um flush, um pocket pair não é nuts, e a mão com o flush mais alto vira o nuts. Também chamado de 'nuts'.",
            example = "Num board A♠ K♠ Q♠ J♠, um jogador com T♠ tem um royal flush e é o nuts."
        ),
        "made-hand" to GlossaryText(
            name = "Made Hand (Mão Feita)",
            shortDefinition = "Uma mão já completa (par ou melhor) que venceria se fosse ao showdown agora mesmo. É o conceito oposto ao draw.",
            detail = "Uma made hand disputa pelo valor atual, enquanto um draw disputa pelo valor futuro. Nas decisões de pós-flop, essa distinção é o ponto de partida para escolher call ou aposta.",
            example = "Num board Ks Qd 7c, uma mão com K é uma made hand de par de reis, e J♠ T♠ é um straight draw."
        ),
        "equity" to GlossaryText(
            name = "Equity",
            shortDefinition = "Sua participação no pot ao ir até o showdown. Costuma ser expressa como win rate (%).",
            detail = "A equity é um valor que divide a participação até mesmo nos empates. Ex.: AA vs KK de all-in no pre-flop é aproximadamente AA 82% : KK 18% de equity. A aba 'sim de win rate' deste app calcula essa participação por Monte Carlo.",
            example = "Se o pot é 100 e minha equity é 60%, minha parte nesse pot, em termos de valor esperado, é 60."
        ),
        "simulator" to GlossaryText(
            name = "Monte Carlo",
            shortDefinition = "Método de estimar a equity repetindo simulações aleatórias. Se as cartas do board ainda não foram definidas, gira-se o resto aleatoriamente para aproximar o win rate.",
            detail = "A aba de sim de win rate deste app roda 500.000 trials por padrão para reduzir o erro e, quando não há C++ nativo, executa o mesmo cálculo com fallback JVM (funciona igual também no QA desktop).",
            example = "Ao simular AsKd vs range de QQ+ 500 mil vezes, a equity do lado com AK converge para cerca de 35 a 40%."
        ),
        "pot-odds" to GlossaryText(
            name = "Pot Odds",
            shortDefinition = "A proporção do pot que você pode ganhar em relação ao valor necessário para dar call. Se sua equity for maior que essa proporção, o call é favorável em EV.",
            detail = "Fórmula: equity necessária = valor do call / (pot + aposta do oponente + meu call). Ex.: pot 100, aposta do oponente 50 → precisa de call de 50, então a equity necessária é 50/(100+50+50)=25%. Se a probabilidade do meu draw for maior que 25%, dou call.",
            example = "Pot 90, oponente aposta 30 → equity necessária 30/(90+30+30)=20%. Um draw de 9 outs é cerca de 19% no turn, então call/fold fica no limite."
        ),
        "outs" to GlossaryText(
            name = "Outs (Regra do 2 e 4)",
            shortDefinition = "O número de cartas (outs) que completa o draw. No flop calcula-se aproximadamente o win rate (%) como outs×4 e, no turn, outs×2.",
            detail = "Um flush draw de 9 outs se completa em cerca de 36% no flop e cerca de 18% no turn. É uma aproximação para as duas/uma cartas restantes, usada para julgar rapidamente se dá call comparando com as pot odds.",
            example = "Um open-ended straight draw (8 outs) tem win rate de cerca de 32% no flop, então num pot com equity necessária de 25% dar call é favorável."
        ),
        "expected-value" to GlossaryText(
            name = "EV (Expected Value)",
            shortDefinition = "Um valor que mostra quanto cada escolha ganha ou perde em média no longo prazo. Repetir escolhas com EV positivo (+) acaba gerando lucro.",
            detail = "EV = (probabilidade de vencer × valor ganho) − (probabilidade de perder × valor perdido). Todas as ações do GTO e do solver são, no fim, escolhas para maximizar/equilibrar o EV.",
            example = "Um call com 60% de probabilidade de ganhar 100 e 40% de probabilidade de perder 50 tem EV de 0,6×100 − 0,4×50 = +40."
        ),
        "mdf" to GlossaryText(
            name = "MDF",
            shortDefinition = "A frequência mínima com que você precisa manter calls contra a aposta do oponente para não ser neutralizado pelos bluffs.",
            detail = "Fórmula: MDF = pot / (pot + aposta do oponente). Ex.: pot 100, oponente aposta 100 → MDF 50%, ou seja, é preciso dar call com mais da metade do range. Defender menos que isso permite ao oponente lucrar com auto-bluffs com qualquer mão.",
            example = "Pot 100, aposta do oponente 75 → MDF ≈ 57%. É preciso manter 57%, incluindo até mãos fracas na parte inferior do range de call."
        ),
        "spr" to GlossaryText(
            name = "SPR",
            shortDefinition = "O valor do stack efetivo dividido pelo pot atual. Representa o quão deep (profundo) o stack é em relação ao pot.",
            detail = "Com SPR baixo (ex.: 3 ou menos) é fácil dar commit com mãos fortes; com SPR alto (10 ou mais) joga-se devagar centrado em mãos implícitas (set, two pair, straight). A profundidade do stack no spot de pre-flop (25BB etc.) também influencia o SPR.",
            example = "Stack efetivo 200, pot 40 → SPR=5. Antes de montar um pot grande depois do flop, é preciso olhar a força da mão com mais cuidado."
        ),
        "effective-stack" to GlossaryText(
            name = "Stack Efetivo",
            shortDefinition = "O menor stack entre dois jogadores. Determina o valor máximo realmente disputável.",
            detail = "Se meu stack é 200 e o do oponente é 50, o stack efetivo é 50. Equity, EV de all-in e SPR devem ser calculados com base no stack efetivo para serem precisos.",
            example = "Numa disputa de 100BB contra 30BB, leia os ranges de pre-flop com um stack efetivo de 30BB."
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal. Uma estratégia de equilíbrio que não perde independentemente de como o oponente responda. Ajusta a proporção de bluff e valor para criar um estado impossível de neutralizar.",
            detail = "O GTO não é uma 'resposta que você deve sempre seguir', mas a estratégia de garantia mínima que não perde valor esperado independentemente de como o oponente responda à sua estratégia. Os ranges e os resultados do solver CFR+ deste app aproximam essa solução de equilíbrio.",
            example = "No river, ao misturar valor e bluff numa proporção fixa, independentemente de o oponente dar muito ou pouco call, você mantém o EV projetado."
        ),
        "solver" to GlossaryText(
            name = "Solver",
            shortDefinition = "Programa que calcula a solução de equilíbrio GTO num spot específico. Por simulações repetidas (CFR+), obtém as frequências de aposta/call/fold de cada mão.",
            detail = "A aba 'river solver' deste app recebe o board com 5 cartas e os ranges dos dois lados para obter a solução aproximada por CFR+. O resultado do solver não deve ser usado como 'faça sempre assim', mas como referência que mostra frequências e EV próximos do equilíbrio.",
            example = "Board Ks Qd 7c 4h 2s, pot 18, quando o OOP aposta 75%: a solução do solver é a saída padrão da aba de river deste app."
        ),
        "river-solver" to GlossaryText(
            name = "River Solver",
            shortDefinition = "Solver dedicado a spots de river. Com o board de 5 cartas fixo, calcula as frequências de aposta/call/fold e o EV dos dois ranges.",
            detail = "No river as cartas não abrem mais, então o jogo fica próximo de soma constante (constant-sum). EV do range OOP + EV do range IP = tamanho do pot deve valer, e isso também é usado na verificação de consistência do solver.",
            example = "Num spot de river com pot 18, se a soma dos EVs dos ranges dos dois lados ficar perto de 18, o cálculo é consistente."
        ),
        "mixed-strategy" to GlossaryText(
            name = "Mixed Strategy (Estratégia Mista)",
            shortDefinition = "Estratégia que distribui as ações probabilisticamente, como apostar às vezes e dar check outras vezes com a mesma mão.",
            detail = "As cores divididas nas células da matriz deste app ou as frequências do solver são exatamente o mix. Por exemplo, ao dividir AKs entre 70% raise e 30% call, o oponente tem dificuldade de especificar sua mão e o EV também se equilibra.",
            example = "Dividir QQ num spot de 3-bet entre 60% 3-bet e 40% call é uma mixed strategy."
        ),
        "blockers" to GlossaryText(
            name = "Blockers",
            shortDefinition = "O efeito pelo qual minhas cartas reduzem o número de combos das mãos fortes (ou das mãos fracas de call) do oponente. É a base para bluffs e calls.",
            detail = "Ex.: com um A no board, se eu tenho um A, os combos de A do oponente diminuem e o bluff tende a ter sucesso. Inversamente, se bloqueio mãos com que o oponente daria call, a probabilidade de pegar o bluff cai.",
            example = "Num bluff de river, se tenho as cartas A que representam o range de call do oponente, a taxa de sucesso do bluff aumenta."
        ),
        "equity-realization" to GlossaryText(
            name = "Equity Realization (Realização de Equity)",
            shortDefinition = "A proporção da minha equity que realmente se converte em showdown/pot ganho. A taxa de realização varia com a posição e a habilidade de jogo.",
            detail = "Mesmo com a mesma raw equity, em OOP o oponente pode fazer você desistir do pot ou bloquear seu draw, derrubando a realização. Float e raise são meios de aumentar a realização.",
            example = "Mesmo com 55% de equity, em IP você realiza a maior parte, mas em OOP realiza apenas 70%, por exemplo."
        ),
        "showdown-value" to GlossaryText(
            name = "Showdown Value (Valor de Showdown)",
            shortDefinition = "O grau em que você pode vencer indo até o fim sem apostar. Refere-se a mãos que vencem apenas até o showdown, como um par fraco.",
            detail = "Mãos com showdown value podem vencer silenciosamente com check-call, mas, se apostar grande, sobram apenas mãos mais fortes e você perde. É um conceito que se confunde facilmente com bluff catcher, o contrário disso.",
            example = "Num board A Q 7 4 2, um par de reis (middle pair) tem showdown value, e check-call costuma ser principalmente a resposta certa."
        ),
        "bluff-catcher" to GlossaryText(
            name = "Bluff Catcher",
            shortDefinition = "Uma mão que só vence os bluffs do oponente. Refere-se a uma mão fraca de showdown que serve de base para call no river.",
            detail = "Um bluff catcher vence o segmento de bluff do oponente, mas perde para todo o segmento de valor. Por isso, deve-se julgar apenas por 'com que frequência' dar call, avaliando pot odds e MDF. Não é dar call sempre no feeling.",
            example = "Com pot 100 e aposta de 50 do oponente no river, se o MDF é 67%, dá-se call com o segmento superior de bluff catchers e desiste com o inferior."
        ),
        "tilt" to GlossaryText(
            name = "Tilt",
            shortDefinition = "Um estado de repetir decisões piores que o normal por abalo emocional, como sequência de derrotas ou bad beat.",
            detail = "Tilt não é um problema de habilidade, é um problema de gestão. Regras como stop loss (ex.: pausa após certa perda), limite de tempo de sessão e revisão de decisões independentemente do resultado reduzem o tilt.",
            example = "Repetir calls forçados com mãos dominadas depois de perder várias seguidas é o tilt típico."
        ),
        "bad-beat" to GlossaryText(
            name = "Bad Beat",
            shortDefinition = "Perder sendo revertido numa situação extremamente favorável. É uma derrota incomum em probabilidade, mas sentida como grande.",
            detail = "Uma bad beat não é resultado de um jogo correto. O valor esperado de longo prazo está certo, então não se deve avaliar a decisão só pelo resultado (erro de 'resulting'). A revisão da mão deve ser julgada pelo EV no momento da decisão, não pelo resultado.",
            example = "AA vs 22, em que duas cartas 2 caem no board e o pocket pair vence, como perder com 95:5 de equity revertendo, é uma bad beat."
        ),
        "cooler" to GlossaryText(
            name = "Cooler",
            shortDefinition = "Uma situação em que os dois têm mãos muito fortes e você perde um pot grande inevitavelmente. Também se expressa como 'usar um cooler (cold deck)'.",
            detail = "Um cooler é uma situação estrutural, sem relação com erros de jogo. Disputas como AA vs KK, set vs set superior e flush vs flush mais alto são representativas. Cooler não tem como evitar: só acumular EV com olhar de longo prazo.",
            example = "Se meu KK encontra o AA do oponente num all-in de pre-flop, mesmo os dois jogando bem, um dos lados recebe um cooler."
        ),
        "call-station" to GlossaryText(
            name = "Calling Station",
            shortDefinition = "Gíria para um tipo de jogador que dá call demais e fraco demais. É vulnerável a value bets, mas não desiste bem dos bluffs.",
            detail = "Contra um calling station, o caminho correto é reduzir bluffs e apostar valores um pouco mais grossos (incluindo thin values). O padrão típico é VPIP alto e PFR baixo.",
            example = "Em vez de insistir em bluffs no river, apostar grande quando você vence para induzir o call é a exploração do calling station."
        ),
        "protection" to GlossaryText(
            name = "Protection (Proteção)",
            shortDefinition = "Apostar para proteger uma mão que está vencendo, mas tem muitos outs capazes de revertê-la. O objetivo é cobrar do draw do oponente.",
            detail = "Protection não é 'fazer uma mão melhor dar call', é uma aposta defensiva para impedir que um draw fraco se complete de graça. Porém nem sempre é vantajosa, e solvers modernos a explicam substituindo pelo desenho da proporção de valor e bluff.",
            example = "Com top pair num board com flush draw, uma aposta média de proteção piora as pot odds do draw do oponente."
        ),
        "implied-odds" to GlossaryText(
            name = "Implied Odds",
            shortDefinition = "A recompensa real de um call calculada incluindo a possibilidade de extrair mais fichas do oponente na próxima street depois de dar call.",
            detail = "As pot odds olham só o pot atual, mas as implied odds somam o valor a ganhar quando você vence nas streets futuras. Em set mining ou em calls de draw, se você pode levar o stack inteiro do oponente ao acertar um set/flush, o call pode ficar favorável mesmo com odds atuais piores.",
            example = "Numa situação de draw para set em que é preciso dar call de 25 num pot de 100, se ao acertar você pode levar 300 do stack do oponente, o call se justifica considerando as implied odds."
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "Reverse Implied Odds",
            shortDefinition = "Situação em que, mesmo completando o draw, você perde para uma mão mais forte do oponente e acaba perdendo ainda mais. É o oposto das implied odds.",
            detail = "Um flush ou straight draw baixo, mesmo completado, pode encontrar um flush/straight mais alto do oponente. Se as reverse implied odds são grandes, o call vira prejuízo mesmo parecendo casar com as pot odds atuais.",
            example = "Num board J♥ T♥ 8♠, dar call com um draw baixo de copas e no river cair copas com o oponente tendo um flush mais alto é um exemplo de reverse implied odds."
        ),
        "bet-sizing" to GlossaryText(
            name = "Bet Sizing (Tamanho da Aposta)",
            shortDefinition = "A técnica de definir o valor da aposta conforme a situação. Mesmo com a mesma mão, a distribuição de calls/folds do oponente muda com o tamanho.",
            detail = "Solvers costumam dividir o range pensando em alguns tamanhos padrão (ex.: 33%, 75% e 125% do pot). Usar o tamanho de forma consistente no range inteiro dificulta que o oponente estreite sua mão.",
            example = "Uniformizar o open raise sempre em 2.5BB permite misturar mãos fortes e bluffs sem o oponente conseguir ler."
        ),
        "overbet" to GlossaryText(
            name = "Overbet",
            shortDefinition = "Apostar um valor maior que o pot. Normalmente, acima de 125% do pot se chama overbet.",
            detail = "O overbet maximiza a fold equity para pressionar o range de força média do oponente. Usa-se principalmente no river quando há vantagem de nuts, deixando ao oponente a difícil decisão entre call e fold.",
            example = "No river, quando tenho muitas das melhores mãos possíveis e o range do oponente é fraco, apostar 150% do pot é o caso representativo."
        ),
        "pot-control" to GlossaryText(
            name = "Pot Control (Controle do Pot)",
            shortDefinition = "Jogada para impedir que o pot cresça com uma mão que tem showdown value, mas é ambígua para montar um pot grande.",
            detail = "Manter o pot pequeno com check back ou aposta pequena evita perder um pot grande para um oponente com mão forte. Usa-se para mãos como middle pair, que podem vencer, mas dão peso para dar call numa aposta grande.",
            example = "Manter o pot pequeno dando check no turn com um middle pair é pot control."
        ),
        "thin-value" to GlossaryText(
            name = "Thin Value",
            shortDefinition = "Um value bet fino, de extrair pouco. Uma aposta pequena de valor feita quando a probabilidade de vencer é alta, mas, se o oponente der call, na maioria das vezes será com uma mão mais forte.",
            detail = "Thin value é uma aposta que mira até o range fraco de call do oponente. Fazer demais faz perder repetidamente para bluff catchers; fazer de menos faz você perder lucro. Solvers desenham a parte inferior do range de valor de forma fina para equilibrar.",
            example = "No river, apostar apenas 25% do pot com top pair para fazer o oponente dar call com bluff catcher e pares fracos é thin value."
        ),
        "hero-call" to GlossaryText(
            name = "Hero Call",
            shortDefinition = "Um call de uma aposta grande com uma mão matematicamente ambígua, pegando um bluff, com base em intuição e leitura do oponente.",
            detail = "O hero call só se justifica com a observação de que o oponente aposta bluffs com frequência. Pelos critérios do GTO é uma mão de fronteira incluída na frequência de call, mas, na prática, a leitura da tendência do oponente é o núcleo.",
            example = "Dar um hero call no river contra uma aposta grande com uma mão de nível de high card, pegando os bluffs contínuos do oponente, é o hero call."
        ),
        "range-advantage" to GlossaryText(
            name = "Range Advantage (Vantagem de Range)",
            shortDefinition = "A vantagem decorrente de ter, em geral, um range mais forte que o oponente, como o agressor do pre-flop.",
            detail = "O agressor tem mais mãos fortes no flop que o oponente, então pode apostar com mais frequência e mais grande. Junto com o conceito oposto de nut advantage (proporção de posse das melhores mãos), é a base do sizing do solver.",
            example = "Depois de um open do BTN, se sai um flop A K 2, o range do BTN tem muitos AK, então há vantagem de range sobre o BB."
        ),
        "nut-advantage" to GlossaryText(
            name = "Nut Advantage (Vantagem de Nuts)",
            shortDefinition = "O grau de vantagem de ter mais mãos nuts (as melhores possíveis no board) que o oponente.",
            detail = "Com nut advantage grande, é possível pressionar o oponente com apostas de tamanho grande ou overbet; com nut advantage pequena, equilibra-se com tamanhos pequenos ou check. O solver observa esse indicador para escolher o tamanho.",
            example = "Num board monocromático (monotone), se a probabilidade de ter um flush é maior que a do oponente, a nut advantage está do seu lado."
        ),
        "range-narrowing" to GlossaryText(
            name = "Range Narrowing (Estreitamento de Range)",
            shortDefinition = "O processo de estreitar o range do oponente a cada ação (call/raise/fold) que você vê.",
            detail = "Toda ação fornece informação. Se o oponente dá call, restam mãos fracas e draws fortes; se dá raise, resta o segmento forte, por exemplo. Quanto mais você estreita o range, maior a precisão das decisões seguintes.",
            example = "Se o oponente dá 3-bet, esse range se estreita para premiums e parte dos bluffs."
        ),
        "polarized-range" to GlossaryText(
            name = "Polarized Range (Range Polarizado)",
            shortDefinition = "Um range composto apenas por mãos fortes de valor e bluffs. Quase não há mãos médias.",
            detail = "Ranges polarizados combinam bem com apostas grandes. O oponente precisa dar call com mãos fortes e desistir com fracas, mas, como não há mãos médias, é possível empurrar a decisão para um dos lados. O range de 4-bet é representativo.",
            example = "Um range de 4-bet só com AA/KK/AKs e parte dos bluffs é um range polarizado típico."
        ),
        "merged-range" to GlossaryText(
            name = "Merged Range (Range Mesclado)",
            shortDefinition = "Um range contínuo, sem interrupção, de mãos fortes até médias.",
            detail = "Ranges mesclados combinam bem com apostas pequenas ou um jogo centrado em call. Como mãos médias também podem vencer, dificultam que o oponente aposte apenas bluffs, e você mesmo pode continuar jogando com mãos variadas.",
            example = "Ranges de defesa do BB costumam seguir mesclados de pares fracos até broadways."
        ),
        "equity-denial" to GlossaryText(
            name = "Equity Denial (Negação de Equity)",
            shortDefinition = "Apostar para impedir que o draw do oponente se complete de graça, bloqueando a realização da equity dele.",
            detail = "Dar uma carta grátis a um oponente com draw faz a equity dele se realizar como está. Apostar para fazê-lo dar call ou desistir reduz a equity do oponente. É um conceito parecido com protection, mas explicado do ponto de vista da equity.",
            example = "Num board com flush draw, apostar com top pair para piorar as pot odds do draw do oponente é equity denial."
        ),
        "multiway" to GlossaryText(
            name = "Multiway Pot (Pot Multiway)",
            shortDefinition = "Estado em que 3 ou mais jogadores participam de um mesmo pot. Diferente do heads-up, os ranges dos oponentes se sobrepõem e o jogo muda.",
            detail = "Num pot multiway, com vários oponentes, o valor das mãos fortes sobe, mas bluffs têm dificuldade de sucesso. Set mining, mirando um pot grande ao acertar, e float quando a posição é boa, se destacam.",
            example = "Num pot multiway com open do UTG, call do HJ e call do BTN, é difícil montar um pot grande com um one pair."
        ),
        "heads-up" to GlossaryText(
            name = "Heads-Up",
            shortDefinition = "Uma disputa entre apenas 2 jogadores. Ou a situação de pot com apenas 2 jogadores restantes.",
            detail = "No heads-up, a estrutura de blinds e o conceito de posição mudam, e quase todas as mãos viram alvo de jogo. O botão paga os blinds alternadamente e, no pós-flop, o BTN fica IP e o BB fica OOP.",
            example = "Quando um torneio resta com apenas 2 jogadores, entra a etapa heads-up, em que todas as mãos são jogadas de forma ampla."
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "Um cálculo que modela como o valor das fichas num torneio muda conforme a estrutura de premiação. Distingue EV em fichas de EV em dinheiro real.",
            detail = "Na reta final do torneio, a proporção em que 1 ficha se converte em prêmio real muda continuamente. Por isso, numa mesa final, até um all-in levemente favorável pode ter EV negativo por causa da pressão do bubble (ICM pressure).",
            example = "No bubble, um call pode ser fácil para um stack grande, mas para um stack médio, que termina sem prêmio se eliminado, o mesmo call pode ser prejuízo no ICM."
        ),
        "bubble" to GlossaryText(
            name = "Bubble (Bolha)",
            shortDefinition = "A etapa imediatamente antes do número de jogadores premiados num torneio. Quando a bolha estoura, todos os restantes têm prêmio garantido.",
            detail = "No bubble, o custo da eliminação cresce e joga-se tight, e stacks grandes usam isso para pressionar. É o segmento em que o ICM é mais importante.",
            example = "Mesmo com 101 jogadores restantes para 100 prêmios, o chip leader pode aplicar pressão de pre-flop até com mãos fracas."
        ),
        "variance" to GlossaryText(
            name = "Variance (Variância)",
            shortDefinition = "A volatilidade de quanto o resultado oscila intensamente, independentemente da habilidade.",
            detail = "Mesmo com EV positivo, o resultado de curto prazo sobe e desce muito por causa da variância. Quanto maior a variância do jogo, mais o resultado converge à média numa amostra longa, então não se deve julgar a habilidade apenas pelo resultado curto.",
            example = "Torneios em que all-ins são frequentes têm variância maior que cash games, então sequências de derrotas podem durar mais."
        ),
        "bankroll" to GlossaryText(
            name = "Bankroll Management (Gestão de Bankroll)",
            shortDefinition = "A técnica de gestão de capital de dividir e preservar o dinheiro de jogo (bankroll) conforme o stake.",
            detail = "Se o bankroll for pequeno em relação ao stake, é possível falir independentemente da habilidade. Normalmente recomenda-se pelo menos 20 a 30 buy-ins, e para torneios de grande variância reserva-se ainda mais.",
            example = "Com bankroll de 2.000.000, jogar apenas partidas de buy-in de 100.000 dificulta suportar a variância."
        ),
        "downswing" to GlossaryText(
            name = "Downswing",
            shortDefinition = "Um segmento de queda em que, ao contrário do esperado, os resultados continuam ruins.",
            detail = "Um downswing muitas vezes não é queda de habilidade, é resultado da variância. Nesse período, o padrão é baixar o stake e aumentar a frequência de revisões; reagir emocionalmente leva ao tilt.",
            example = "Um segmento em que o EV de all-in sai continuamente azarado e você perde 10 buy-ins é um downswing."
        ),
        "regular" to GlossaryText(
            name = "Regular (Reg)",
            shortDefinition = "Um apelido para jogadores habilidosos e habituais que aparecem com frequência no mesmo jogo.",
            detail = "Disputas entre regulares exigem equilíbrio e leitura do oponente. Como cada um estreita o range do outro jogando, é mais difícil extrair EV em comparação a um fish.",
            example = "Regulares de mesas de stakes altos conhecem as frequências de 3-bet e de bluff uns dos outros."
        ),
        "fish" to GlossaryText(
            name = "Fish",
            shortDefinition = "Uma gíria para um jogador de habilidade insuficiente que entrega EV facilmente ao oponente.",
            detail = "Um fish joga com ranges amplos, dá muito call e repete grandes erros. Contra um fish, reduzir bluffs e repetir value bets grossos (exploração de oponente fraco) é o núcleo do lucro.",
            example = "Um calling station que dá call com qualquer mão é um tipo representativo de fish."
        ),
        "nit" to GlossaryText(
            name = "Nit",
            shortDefinition = "Um tipo de jogador que joga tight demais, quase sem bluffs.",
            detail = "Um nit joga apenas mãos fortes, então o range do oponente é estreito e previsível. Em vez disso, se você apostar bluff, na maioria das vezes ele desiste e você lucra no curto prazo, mas, quando nits se enfrentam, o pot fica pequeno.",
            example = "Se você apostar grande contra um nit de VPIP 8%, na maioria das vezes ele desiste."
        ),
        "punt" to GlossaryText(
            name = "Punt",
            shortDefinition = "Cometer uma jogada de erro grande e obviamente prejudicial. Expressa-se como 'puntar'.",
            detail = "Um punt refere-se a um call que perde muito EV ou a um bluff imprudente. Aparece com frequência em estado de tilt e é o padrão que você mais deve corrigir ao revisar.",
            example = "Apostar um grande overbet de bluff no river com uma mão de ar (air) que nem é lida é um punt."
        )
    )
}
