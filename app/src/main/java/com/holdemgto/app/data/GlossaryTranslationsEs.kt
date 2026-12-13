package com.holdemgto.app.data

object GlossaryTranslationsEs {
    val texts: Map<String, GlossaryText> = mapOf(
        "texas-holdem" to GlossaryText(
            name = "Texas Hold'em",
            shortDefinition = "Juego en el que cada jugador recibe 2 cartas ocultas y se muestran 5 cartas comunes, el board. Con tus 2 cartas y las 5 del board, 7 en total, gana la mejor combinación de 5.",
            detail = "Las calles avanzan en este orden: preflop, luego flop con 3 cartas del board, turn con 4 y river con 5. Al final, los jugadores que quedan muestran su mejor mano de 5 entre las 7 en el showdown, o se lleva el pozo si todos los rivales se retiran.",
            example = "Si tus cartas ocultas son As Kd y el board es Ac 9s 4h 2c 7d, tus mejores cinco son la pareja de ases (A, A, K, 9, 7)."
        ),
        "blind" to GlossaryText(
            name = "Ciega",
            shortDefinition = "Apuesta forzada antes de repartir las cartas. Hay ciega pequeña (SB) y ciega grande (BB).",
            detail = "Las ciegas sirven de referencia para la primera ronda de apuestas. Por ejemplo, en una partida 1/2, la SB coloca 1 y la BB 2 de forma forzada, y después el raise mínimo es de 4 o más, el doble de la BB.",
            example = "En una partida 1/2, si el BTN abre a 6, la SB ya puso 1, así que para hacer call solo necesita añadir 5."
        ),
        "ante" to GlossaryText(
            name = "Ante",
            shortDefinition = "Fichas que todos los jugadores ponen de forma forzada antes del preflop, además de las ciegas. Sirve para aumentar el pozo y obligar a jugar más manos.",
            detail = "En partidas con ante, como todos ya tienen dinero en el pozo, las pot odds para hacer call son mejores y se juega con rangos más amplios. También existe el formato en que un solo jugador paga el ante por todos, como el BB ante.",
            example = "En una partida 1/2 con BB ante 2: la BB pone 2 y el pozo ya empieza en 1+2+2=5."
        ),
        "pot" to GlossaryText(
            name = "Pozo",
            shortDefinition = "Suma total de fichas reunidas en el centro de la mesa. Llevarse este pozo es el objetivo del juego.",
            detail = "El tamaño del pozo es la referencia de casi todas las decisiones. La mayoría de los conceptos matemáticos de esta app, como el tamaño de apuesta, las pot odds, el SPR y el MDF, se calculan a partir del pozo actual.",
            example = "Si el pozo es 100 y el rival apuesta 50, el pozo total pasa a 150 y para hacer call debes poner 50, así que las pot odds se calculan como 50/(100+50+50)."
        ),
        "bet" to GlossaryText(
            name = "Apuesta",
            shortDefinition = "Acción de poner dinero por primera vez en tu turno, cuando aún nadie ha apostado.",
            detail = "Solo puedes apostar cuando es tu turno de apostar. Si el rival ya apostó, debes igualar ese importe y elegir entre call, raise o fold.",
            example = "En el flop, si actúas primero puedes apostar 40 (en lugar de check), y el rival responde con call, raise o fold."
        ),
        "call" to GlossaryText(
            name = "Call",
            shortDefinition = "Acción de igualar la apuesta o el raise del rival para entrar en el pozo con la misma cantidad.",
            detail = "Al hacer call pasas a la siguiente calle. Pero el call solo hace crecer el pozo y no te da la iniciativa, así que al decidir debes mirar las pot odds y también las posibilidades de jugar tu mano en las calles siguientes.",
            example = "Si el rival apuesta 30 y el pozo es 90, para hacer call debes poner 30."
        ),
        "raise" to GlossaryText(
            name = "Raise",
            shortDefinition = "Acción de apostar más que la apuesta o el raise del rival. Te da la iniciativa y presiona al rival.",
            detail = "En el hold'em sin límite, el raise debe ser al menos el doble de la apuesta total hasta ese momento, con las excepciones según las reglas. Cuando el turno de acción vuelve a ti, la acción se reabre.",
            example = "Si el rival abre a 10, puedes hacer un 3-bet, es decir, un re-raise, de 20 o más como mínimo."
        ),
        "fold" to GlossaryText(
            name = "Fold",
            shortDefinition = "Acción de abandonar el pozo y descartar tus cartas. Las fichas ya puestas no se recuperan.",
            detail = "Hacer fold no es perder, es una técnica para limitar las pérdidas. En GTO, todo el rango se divide en proporciones de raise, call y fold, de modo que la parte baja y débil se retira de forma natural.",
            example = "En el river, si el rival hace una apuesta grande y tu mano solo es un bluff catcher, el fold puede ser la respuesta correcta cuando las pot odds no acompañan."
        ),
        "check" to GlossaryText(
            name = "Check",
            shortDefinition = "Acción de pasar el turno sin poner fichas, cuando no hay ninguna apuesta que igualar.",
            detail = "El check no significa que pases para siempre. Si el rival apuesta, debes elegir de nuevo entre call, raise o fold. El check-raise, una trampa clásica, nace precisamente de aquí.",
            example = "En el flop haces check primero y, si el rival apuesta 30, eliges entre call, raise o fold."
        ),
        "all-in" to GlossaryText(
            name = "All-in",
            shortDefinition = "Acción de poner todas tus fichas en el pozo. La mano solo se decide por completo si el rival también hace all-in.",
            detail = "Puedes hacer all-in por menos que el stack del rival, y en ese caso el pozo se divide en pozo principal y pozos secundarios. En cada pozo secundario solo compiten los jugadores que aportaron a esa parte.",
            example = "Si tu stack es 50 y el rival hace all-in de 100, tú solo participas con 50 en el pozo principal, y el resto forma un pozo aparte en el que compiten ellos sin ti."
        ),
        "showdown" to GlossaryText(
            name = "Showdown",
            shortDefinition = "Etapa final en la que, tras terminar las apuestas del river, los jugadores restantes muestran sus cartas para decidir al ganador.",
            detail = "Si llegas al showdown, gana la mejor mano de cinco. El valor de showdown es el valor probabilístico de ganar llegando hasta el final sin apostar más, y también se usa para manos que ganan por poco, como un bluff catcher.",
            example = "Si en el river ambos hacen check, la mano pasa al showdown y quien tenga la pareja más alta se lleva el pozo."
        ),
        "muck" to GlossaryText(
            name = "Muck",
            shortDefinition = "Acción de descartar tus cartas al abandonar la mano. En el showdown, es descartarlas sin mostrarlas cuando sabes que vas a perder.",
            detail = "Según las reglas, aunque tengas la mano ganadora, si no la declaras puedes ser considerado perdedor. Solo tienes la obligación de mostrar tus cartas después de que el rival muestre las suyas primero.",
            example = "Si el rival muestra sus cartas y confirmas que tu mano pierde, puedes descartarlas sin mostrarlas, es decir, hacer muck."
        ),
        "limp" to GlossaryText(
            name = "Limp",
            shortDefinition = "Acción de entrar en el pozo haciendo solo call por el importe de la ciega, sin hacer un raise de apertura.",
            detail = "Hacer check gratis en la BB no es limp. El limp entra en el pozo sin iniciativa, por eso en el GTO moderno casi siempre se evita, aunque hay situaciones especiales como hacer call desde la SB o buscar un pozo multiway con una pareja débil.",
            example = "Que todos se retiren y la SB añada solo 1 más para ir a un heads-up contra la BB es el típico limp desde la SB."
        ),
        "position" to GlossaryText(
            name = "Posición",
            shortDefinition = "Ventaja de información de quien actúa último en una ronda de apuestas. Se divide en IP (en posición) y OOP (fuera de posición).",
            detail = "Cuanto más tarde actúas, más puedes decidir viendo la acción del rival, y eso es una ventaja. En las calles posteriores al preflop, el BTN siempre actúa último. La ventaja de posición aumenta mucho el valor de la misma mano.",
            example = "En un heads-up BTN contra BB, en las calles posteriores al flop la BB actúa primero, así que el BTN está en posición (IP) y la BB fuera de posición (OOP)."
        ),
        "button" to GlossaryText(
            name = "Botón (button)",
            shortDefinition = "Asiento del botón de dealer. En el preflop actúa después de la SB y la BB, y en el postflop actúa último, así que es el asiento más ventajoso.",
            detail = "El BTN puede abrir con el rango más amplio y en el postflop siempre decide último, por lo que el valor de todo su rango es el más alto. La SB, a su derecha, pasa a estar fuera de posición en el postflop.",
            example = "Si todos se retiran y es el turno del BTN, puede abrir con un raise incluso con manos débiles para robar las ciegas."
        ),
        "small-blind" to GlossaryText(
            name = "Ciega pequeña",
            shortDefinition = "Asiento justo a la izquierda del botón. En el preflop pone forzadamente la mitad de la BB y en el postflop queda fuera de posición.",
            detail = "La SB ya puso dinero, pero el asiento en sí es desventajoso. Por eso, contra una apertura del BTN lo habitual es mezclar más 3-bets que calls, y aunque hagas call debes asumir la dificultad de jugar fuera de posición tras el flop.",
            example = "En una partida 1/2, la SB pone 1 de forma forzada. Si el BTN abre a 6, la SB solo necesita añadir 5 para hacer call."
        ),
        "big-blind" to GlossaryText(
            name = "Ciega grande",
            shortDefinition = "Asiento a la izquierda de la SB. Determina la unidad de apuesta del preflop (1BB) y la pone de forma forzada. Como ya tiene dinero en el pozo, defender le cuesta poco adicional.",
            detail = "La BB puede hacer check gratis en el preflop y, al enfrentar una apertura, ya puso 1BB, así que las pot odds para hacer call son buenas. Por eso el rango de defensa de la BB es más amplio que el de las demás posiciones.",
            example = "Si el BTN abre a 2.5BB, a la BB solo le falta añadir 1.5BB para hacer call."
        ),
        "utg" to GlossaryText(
            name = "Under the Gun (UTG)",
            shortDefinition = "Asiento justo a la izquierda de la BB y primero en actuar en el preflop. En una mesa de 6 jugadores corresponde a la posición temprana (EP).",
            detail = "En UTG aún quedan cinco jugadores por detrás, así que debes abrir de forma muy tight. En la pestaña de búsqueda GTO de esta app, el RFI de UTG aparece con un rango mucho más estrecho que el del BTN.",
            example = "En una mesa de 6 jugadores, el RFI de UTG suele empezar aproximadamente con el rango del 10 al 13 por ciento superior."
        ),
        "hijack" to GlossaryText(
            name = "Hijack",
            shortDefinition = "Asiento dos puestos a la izquierda del botón, dentro de la posición media (MP). Como aún quedan el CO y el BTN, exige una apertura tight.",
            detail = "En una mesa de 6 jugadores, el HJ es el segundo asiento que debe jugar con más fuerza tras UTG. Se trata de forma similar a MP1 y MP2 en una mesa de 9 jugadores.",
            example = "Si tras una apertura del HJ el CO hace un 3-bet, el HJ suele elegir fold o 4-bet con más frecuencia que el call."
        ),
        "cutoff" to GlossaryText(
            name = "Cutoff",
            shortDefinition = "Asiento justo a la derecha del botón. Es la posición tardía (LP) más ventajosa después del BTN y permite aperturas amplias.",
            detail = "En el CO debes tener cuidado porque aún queda el BTN, pero si solo te enfrentas a la SB y la BB puedes jugar tan amplio como el BTN. El robo de ciegas, o steal, también suele empezar aquí.",
            example = "Si todos se retiran y es el turno del CO, abres algo más tight que el BTN, pero mucho más amplio que en EP."
        ),
        "early-middle-late" to GlossaryText(
            name = "Posición temprana / media / tardía",
            shortDefinition = "Nombres de los grupos de asientos en la mesa. En una mesa de 6, UTG es EP, HJ es MP, CO y BTN son LP, y SB y BB suelen agruparse como ciegas.",
            detail = "En una mesa de 9 se subdivide más: EP (UTG, UTG+1, MP1), MP (MP2, etc.), MP y HJ, y LP (CO, BTN). Si recuerdas que el rango de apertura se amplía cuando este grupo avanza, es más fácil memorizar los rangos por posición.",
            example = "Con el mismo AKo, en EP lo básico es abrir, pero en LP la proporción de 3-bet sube mucho, y la respuesta cambia según el grupo."
        ),
        "blind-defense" to GlossaryText(
            name = "Defensa de las ciegas",
            shortDefinition = "Todo el juego de defender las ciegas desde la SB y la BB respondiendo a la apertura del rival con call o 3-bet.",
            detail = "Como ya pusiste las ciegas, el coste adicional del call es bajo, y la BB además tiene oportunidades de check gratis, así que defiende amplio. En cambio, la SB diseña su estrategia con más peso de 3-bet que de call por la desventaja de jugar fuera de posición en el postflop.",
            example = "Cuando el BTN abre a 2.5BB, la BB defiende haciendo call o 3-bet con aproximadamente el 30 al 40 por ciento de su rango."
        ),
        "vs-rfi" to GlossaryText(
            name = "vs RFI",
            shortDefinition = "Escenario de respuesta cuando el rival hace Raise First In, es decir, el primer raise de apertura. Se decide dividiendo entre call, 3-bet y fold.",
            detail = "La pestaña 'vs RFI (defensa)' de esta app corresponde exactamente a esta situación. Cuanto más favorable sea tu posición frente a la del rival, más sube la proporción de call, y si es desfavorable aumentan el 3-bet o el fold.",
            example = "Si la BB responde a la apertura del BTN, predomina el call, pero si la SB responde a la apertura de UTG, el call se reduce drásticamente."
        ),
        "hole-cards" to GlossaryText(
            name = "Cartas ocultas",
            shortDefinition = "Las 2 cartas personales que se reparten a cada jugador boca abajo, sin que se vea su cara.",
            detail = "Tus cartas ocultas no las ve el rival y, combinadas con el board, forman las 7 cartas finales. Los rangos preflop se clasifican por el rango y la relación de palos de estas 2 cartas.",
            example = "As Kd son unas cartas ocultas AKo, as y rey de palos distintos."
        ),
        "hand-rankings" to GlossaryText(
            name = "Ranking de manos",
            shortDefinition = "Orden de fuerza de las manos de póker, de arriba abajo: escalera real de color, escalera de color, póker, full house, color, escalera, trío, doble pareja, pareja y carta alta.",
            detail = "En hold'em se comparan las mejores 5 cartas entre tus 2 ocultas y las 5 del board, 7 en total. El empate solo ocurre cuando las mejores cinco quedan totalmente empatadas, y en ese caso el pozo se reparte.",
            example = "Si el board es Ks Qd 7c 4h 2s y tus cartas son Kh 3d, tu mano es una pareja de reyes."
        ),
        "suited" to GlossaryText(
            name = "Suited (del mismo palo)",
            shortDefinition = "Combinación en la que las 2 cartas ocultas son del mismo palo. En la notación se añade la letra 's'. Por ejemplo: AKs, 76s.",
            detail = "Una mano suited tiene 4 combinaciones de palo, así que ocupa 4 combos. Como permite proyecto de color y de escalera de color, suele valorarse más que su versión offsuit.",
            example = "As Ks, Ah Kh, Ad Kd, Ac Kc: en total hay 4 combos de AKs."
        ),
        "offsuit" to GlossaryText(
            name = "Offsuit (de palos distintos)",
            shortDefinition = "Combinación en la que las 2 cartas ocultas son de palos distintos. En la notación se añade la letra 'o'. Por ejemplo: AKo, QJo.",
            detail = "Una mano offsuit tiene 4 por 3 igual a 12 opciones de palo, así que ocupa 12 combos. Al no poder formar color, normalmente se valora más débil que la suited, y las offsuit fuertes como AKo son una excepción que se trata con más fuerza.",
            example = "Si los palos son distintos, como en As Kd, es AKo y tiene 12 combos."
        ),
        "pocket-pair" to GlossaryText(
            name = "Par de mano (pocket pair)",
            shortDefinition = "Mano en la que las 2 cartas ocultas tienen el mismo rango. Por ejemplo: 77, QQ, AA.",
            detail = "Una pareja de mano tiene 6 combinaciones de palo, así que ocupa 6 combos. En el flop puede convertirse en set, y las parejas altas se juegan con fuerza como overpair.",
            example = "El 77 tiene 6 combos en total, como 7♠7♥ o 7♦7♣, y si aparece un 7 en el flop se convierte en set."
        ),
        "set" to GlossaryText(
            name = "Set (trío cerrado)",
            shortDefinition = "Mano en la que tu pareja de mano y una carta del board forman 3 cartas del mismo rango, es decir, el trío formado desde una pareja de mano.",
            detail = "Se distingue del trío, o trips, que se completa con una carta tuya usando una pareja del board. El set es más difícil de detectar para el rival y suele tratarse como una mano fuerte más oculta que el trío basado en pareja del board.",
            example = "Tus cartas ocultas 99 y board 9♥ 4♣ 2♠ forman un set de nueves."
        ),
        "combo" to GlossaryText(
            name = "Combo",
            shortDefinition = "Unidad de conteo de combinaciones reales de cartas en la notación de rangos. Hay 1.326 combos en total al elegir 2 cartas de un mazo de 52.",
            detail = "Los 169 tipos de mano (13 parejas, 78 suited y 78 offsuit) tienen distinto número de combos: pareja 6 combos, suited 4 combos, offsuit 12 combos. La cuenta es 13 por 6 más 78 por 4 más 78 por 12 igual a 1.326.",
            example = "AA tiene 6 combos, AKs tiene 4 combos y AKo tiene 12 combos, así que todo el AK suma 16 combos."
        ),
        "range" to GlossaryText(
            name = "Rango",
            shortDefinition = "No una sola mano, sino el conjunto de todas las manos posibles en ese momento. Toda la mano posible del rival se estima como un rango.",
            detail = "La habilidad en póker no consiste en memorizar una mano, sino en ver la relación entre el rango del rival y tu rango. La matriz 13 por 13 de esta app es precisamente una herramienta para visualizar rangos, y la distribución de colores muestra las proporciones de raise, call y fold.",
            example = "El 'rango de apertura del BTN' se refiere a todas las manos, aproximadamente el 30 al 45 por ciento superior, con las que puedes abrir desde el botón."
        ),
        "vpip" to GlossaryText(
            name = "VPIP",
            shortDefinition = "Sigla de Voluntarily Put money In Pot. Proporción de manos en las que en el preflop pusiste dinero por tu voluntad para entrar en el pozo.",
            detail = "Hacer check gratis en la BB o las ciegas forzadas no cuentan para el VPIP. Como mide la proporción en la que entras con call o raise, un jugador tight tiene un VPIP bajo y uno loose lo tiene alto. El porcentaje de VPIP en la parte superior de la pestaña GTO de esta app es la tasa de participación de ese rango en ese spot.",
            example = "Si el VPIP del rango RFI del BTN es 42 por ciento, significa que desde el botón entras en el pozo con combos equivalentes al 42 por ciento del mazo."
        ),
        "pfr" to GlossaryText(
            name = "PFR",
            shortDefinition = "Sigla de Pre-Flop Raise. Proporción de manos en las que haces raise en el preflop. Al VPIP restándole la parte de call se obtiene el PFR.",
            detail = "La diferencia entre VPIP y PFR, o gap, muestra la tendencia al call. Un calling station tiene un VPIP alto pero un PFR bajo, mientras que un jugador agresivo mantiene ambos valores muy cercanos.",
            example = "Un jugador con VPIP 25 por ciento y PFR 20 por ciento abrió la mayoría de los pozos en los que entró con un raise."
        ),
        "rfi" to GlossaryText(
            name = "RFI",
            shortDefinition = "Raise First In. Acción, o rango, de hacer el primer raise de apertura en un pozo en el que nadie ha entrado todavía.",
            detail = "El rango de RFI cambia por completo según la posición. UTG abre tight y el BTN abre amplio. El escenario 'RFI' de la pestaña de búsqueda GTO de esta app muestra el rango de apertura inicial según posición y stack.",
            example = "El RFI del BTN se amplía hasta aproximadamente el 40 por ciento superior, mientras que el RFI de UTG empieza alrededor del 12 por ciento superior."
        ),
        "open-raise" to GlossaryText(
            name = "Open raise",
            shortDefinition = "Acción de hacer un raise mayor que la apuesta de referencia, las ciegas, cuando nadie ha hecho call en el pozo, para iniciar la primera acción.",
            detail = "Normalmente se abre con unas 2 a 2.5BB. El tamaño de apertura debe aplicarse de forma consistente a todo el rango para que al rival le resulte difícil acotar tu mano.",
            example = "Si con stacks de 100BB unificas la apertura del BTN en 2.5BB, al hacer call puedes mezclar manos fuertes y débiles."
        ),
        "three-bet" to GlossaryText(
            name = "3-bet",
            shortDefinition = "Re-raise posterior a una apertura con raise. Contando las apuestas, es la tercera apuesta tras 1-bet (BB) y 2-bet (apertura), por eso se llama 3-bet.",
            detail = "El rango de 3-bet se compone mezclando manos de valor y manos de bluff. Si el rival hace call amplio defendiendo la BB, quien hizo el 3-bet conserva la iniciativa en posición, y si no está en posición, aumenta el fold frente al call.",
            example = "Si el BTN abre a 2.5BB, el 3-bet de la BB suele ser un raise de aproximadamente 9 a 10BB."
        ),
        "four-bet" to GlossaryText(
            name = "4-bet",
            shortDefinition = "Re-raise posterior a un 3-bet. Normalmente sigue la secuencia apertura, luego 3-bet y luego 4-bet, y es una de las etapas de apuesta más grandes del preflop.",
            detail = "El rango de 4-bet es muy tight (AA, KK, AKs, etc.). Si aparece un 5-bet, ya es prácticamente un duelo de all-in. Con stacks cortos, el 4-bet se convierte en la práctica en un compromiso equivalente al all-in.",
            example = "Ante una apertura de UTG, el BTN hace 3-bet y UTG responde con 4-bet, y el duelo se reduce en su mayoría a AA, KK y AKs."
        ),
        "squeeze" to GlossaryText(
            name = "Squeeze",
            shortDefinition = "Jugada en la que, tras una apertura de uno y el call de otro jugador, desde atrás intervienes con un 3-bet. Significa presionar a la vez el importe del call de los dos jugadores anteriores.",
            detail = "El squeeze presiona tanto al aperturista como al jugador que hizo call. En pozos multiway suele ser más ventajoso reducir el pozo con un 3-bet que hacer call, y es una técnica representativa del juego avanzado por posición.",
            example = "UTG abre y HJ hace call, y después el BTN pone un squeeze con 3-bet incluso con manos de fuerza media."
        ),
        "suited-connectors" to GlossaryText(
            name = "Conectores del mismo palo",
            shortDefinition = "Manos del mismo palo y con rangos consecutivos. Por ejemplo: 76s, T9s, JTs.",
            detail = "Aunque al acertar el flop su probabilidad de ganar es menor que la de una pareja baja, pueden evolucionar a escalera, color y doble pareja, así que su equity realizada es buena. En especial en posición, el valor del call es relativamente alto.",
            example = "Si T9s acierta un flop 8♥ 7♥ J♥, puede convertirse incluso en la mejor escalera de color, las nuts."
        ),
        "broadway" to GlossaryText(
            name = "Broadway",
            shortDefinition = "Nombre general de las manos que incluyen rangos altos T, J, Q, K y A. Forman el tramo más alto de la escalera.",
            detail = "Las manos broadway forman una carta alta o una pareja relativamente fuertes y, si incluyen un as, también dan ventaja de kicker. En la comunidad se usa para designar el tramo fuerte, como en 'rango broadway'.",
            example = "KQo, JTo y ATs pertenecen todas a broadway."
        ),
        "kicker" to GlossaryText(
            name = "Kicker",
            shortDefinition = "Carta alta restante que decide el ganador entre manos empatadas, como una pareja. Por ejemplo, si en una pareja de ases tu segunda carta es fuerte, tienes ventaja de kicker.",
            detail = "Aunque sea la misma pareja, gana quien tenga el kicker más alto. Cuando sale la pareja de ases con AK frente a AQ, el kicker rey vence al kicker dama. Una mano dominada, o dominated, suele perder por el kicker o por tener la carta alta más baja que la del rival.",
            example = "Board A♠ 9♦ 4♣ 2♠ 7♥, tus cartas A♥ K♦ contra A♥ Q♦ del rival: gana el kicker K."
        ),
        "domination" to GlossaryText(
            name = "Dominación",
            shortDefinition = "Relación en la que tu carta alta se solapa con la carta alta del rival y su kicker es más fuerte, así que pierdes cada vez que sale la carta alta del rival.",
            detail = "Por ejemplo, tu AQ contra AK del rival. Si sale un as, ambos tienen pareja de ases pero pierdes por el kicker, y si sale una dama, el AK tiene doble pareja y va por delante. Una mano dominada pierde mucha equity, así que debes tener cuidado al hacer call.",
            example = "K9s contra AKo del rival: si sale un K en el board, el rival gana con pareja de reyes y kicker as."
        ),
        "streets" to GlossaryText(
            name = "Calles (streets)",
            shortDefinition = "Etapas del juego. En orden preflop, flop, turn y river, los cinco tramos en total se llaman calles.",
            detail = "Al final de cada calle se cierra una ronda de apuestas y se muestra una nueva carta del board. El turn y el river también se llaman Fourth Street y Fifth Street, respectivamente.",
            example = "Decir 'aposté en el turn' significa que apostaste con 4 cartas del board ya mostradas."
        ),
        "preflop" to GlossaryText(
            name = "Preflop",
            shortDefinition = "Primer tramo en el que se apuesta solo con las cartas ocultas, antes de que se muestre el board.",
            detail = "Toda la matriz 13 por 13 de la pestaña GTO de esta app es la decisión del preflop. Si en el preflop divides con precisión entre raise, call y fold, las calles posteriores serán mucho más fáciles.",
            example = "Retirar el 72o en UTG es la primera decisión básica del preflop."
        ),
        "flop" to GlossaryText(
            name = "Flop",
            shortDefinition = "Segunda calle, en la que se muestran 3 cartas del board de una vez.",
            detail = "En el flop hay que leer la textura: cuánto de wet es el rango, si es de dos palos o si tiene pareja. En un board seco, o dry board, se apuesta poco centrando en las manos fuertes, y en un board wet se mezclan valor y proyectos.",
            example = "En un flop seco como 7♦ 2♣ 4♠ sirve una apuesta pequeña con overpair, mientras que en un flop wet como J♥ T♥ 8♠ se necesita un enfoque más cuidadoso."
        ),
        "board-texture" to GlossaryText(
            name = "Textura del board",
            shortDefinition = "Carácter del board. Punto de vista para leer el board: si es seco (dry) o wet, si los palos se solapan, si tiene pareja, etc.",
            detail = "La textura determina quién puede apostar con más fuerza. Por ejemplo, en un pozo con raise, un board seco favorece al agresor del preflop, mientras que en un board wet el rango del jugador que hizo call tiende a fortalecerse.",
            example = "En A♠ 7♦ 2♣ (seco) el rango de ases es fuerte, y en 9♥ 8♥ 7♣ (wet) aumentan los proyectos de escalera y color."
        ),
        "turn" to GlossaryText(
            name = "Turn",
            shortDefinition = "Tramo en el que tras el flop se muestra la cuarta carta del board. También se llama Fourth Street.",
            detail = "El turn es el punto en el que los outs restantes se reducen a la mitad. Un proyecto que en el flop se calculaba con la regla del 2 y el 4 por 4, desde el turn debe calcularse por 2. Las overcards se fortalecen y el valor de showdown gana importancia.",
            example = "Un proyecto de color de 9 outs en el flop sigue teniendo 9 outs en el turn, pero su probabilidad hasta el river se estima por 2, no por 4."
        ),
        "river" to GlossaryText(
            name = "River",
            shortDefinition = "Tramo en el que se muestra la quinta y última carta del board. Al terminar las apuestas de esta calle se pasa al showdown.",
            detail = "En el river el board ya no se completa, así que es el tramo en el que hay que contar con precisión la proporción de bluff y call frente a todo el rango del rival. La pestaña de 'river solver' de esta app calcula exactamente este tramo con CFR+.",
            example = "Si en el river apuestas el 75 por ciento del pozo, el rival según el MDF debe defender como mínimo aproximadamente el 57 por ciento de su rango para no perder."
        ),
        "c-bet" to GlossaryText(
            name = "Continuation bet (C-bet)",
            shortDefinition = "Acción en la que el último agresor del preflop, quien hizo el raise, sigue apostando en el flop.",
            detail = "El c-bet es la técnica que lleva la iniciativa del preflop al postflop. Además del rango de valor, mezcla bluffs, de modo que cada vez que el rival hace call puedes seguir presionando creando un pozo grande después.",
            example = "El BTN hace un open raise y sale un flop A♦ 7♣ 2♠; que el BTN siga apostando es el c-bet."
        ),
        "barrel" to GlossaryText(
            name = "Barrel",
            shortDefinition = "Apostar también en el turn tras el c-bet se llama double barrel, y apostar hasta el river se llama triple barrel.",
            detail = "El barrel es una presión continua que va estrechando el rango de call del rival. Cuanto más fuerte se vuelve el board, se sube la proporción de valor, y solo se mezclan bluffs cuando asusta, todo diseñado a propósito. Apostar tres veces sin pensar es un error frecuente.",
            example = "La secuencia c-bet en el flop, barrel en el turn y bluff en el river es un triple barrel."
        ),
        "semi-bluff" to GlossaryText(
            name = "Semi-bluff",
            shortDefinition = "Acción de apostar o hacer raise con una mano en proyecto que ahora pierde pero tiene posibilidades de mejorar.",
            detail = "El semi-bluff gana de dos maneras: el rival se retira, o en la siguiente calle tu mano se completa. Los proyectos de color y escalera son el ejemplo típico.",
            example = "Si en el turn haces raise con un proyecto de color, el rival puede retirarse, o puedes completarlo en el river y ganar."
        ),
        "bluff" to GlossaryText(
            name = "Bluff",
            shortDefinition = "Jugada en la que tu mano actual no gana, pero apuestas o haces raise como si tuvieras una mano fuerte para que el rival se retire.",
            detail = "El bluff se basa en la capacidad de fold del rival, cuando no tiene manos para hacer call, y en la historia que cuenta tu apuesta. No es apostar sin más, sino que se diseña ajustando la proporción con el rango de valor.",
            example = "En el river tu mano es solo carta alta, pero solo haces bluff en tramos en los que, por la textura del board, pareces tener una mano fuerte."
        ),
        "value-bet" to GlossaryText(
            name = "Apuesta de valor",
            shortDefinition = "Acción de apostar con una mano que crees que ahora va ganando, para inducir el call del rival.",
            detail = "El objetivo de la apuesta de valor es hacer crecer el pozo. Si apuestas demasiado grande, las manos débiles se retiran y pierdes valor, y si apuestas demasiado pequeño, no extraes el máximo. El tamaño se decide anticipando el rango de call del rival.",
            example = "Cuando completas una escalera, viendo el rango de doble pareja y set con el que el rival puede hacer call, apuestas el 75 por ciento del pozo."
        ),
        "float" to GlossaryText(
            name = "Floating",
            shortDefinition = "En posición, acción de hacer call ante el c-bet sin hacer raise de inmediato, con la intención de tomar la iniciativa en la siguiente calle.",
            detail = "Hacer float significa hacer call con un plan de continuar el bluff en la siguiente calle. Se suele flotar con una pareja media que tiene valor de showdown o con un proyecto backdoor. Fuera de posición casi no se usa.",
            example = "En un flop en el que el BTN hizo c-bet, HJ hace call con pareja media, y si el rival hace check en el turn, entonces busca el bluff."
        ),
        "donk-bet" to GlossaryText(
            name = "Donk bet",
            shortDefinition = "Acción en la que en el postflop, el jugador fuera de posición apuesta primero, antes del turno del agresor del preflop en posición.",
            detail = "Pese al nombre, el donk bet no es un error. En ciertas texturas de board, cuando el rango fuera de posición es más fuerte, por ejemplo en un pozo con raise del rival y board wet, existe como jugada de solver apostar de forma proactiva.",
            example = "En un flop J♥ T♥ 8♠ en el que la BB hizo call, la BB hace donk bet primero."
        ),
        "probe-bet" to GlossaryText(
            name = "Probe bet",
            shortDefinition = "Acción de, tras un check del jugador en posición en el flop o un pase del rival, apostar primero en el turn para probar el rango del rival.",
            detail = "El probe bet mezcla manos débiles con valor de showdown o bluffs para atacar el tramo en el que el rival hizo check en el turn. Se usa junto con el float al diseñar la iniciativa del turn.",
            example = "Tras check-check en el flop, si en el turn el jugador en posición hace probe bet, las manos débiles del rango de call del rival se retiran."
        ),
        "check-raise" to GlossaryText(
            name = "Check-raise",
            shortDefinition = "Acción de hacer raise tras hacer check y recibir la apuesta del rival. Puede usarse tanto como trampa de valor como bluff.",
            detail = "El check-raise da una impresión fuerte al rival, pero es fácil perder la iniciativa en las calles siguientes, así que el diseño del rango es importante. El check-3bet de la BB en el preflop también es una forma de check-raise.",
            example = "Si en el flop haces check y luego haces raise ante el c-bet del rival, puedes mezclar manos fuertes y proyectos de semi-bluff."
        ),
        "draw" to GlossaryText(
            name = "Draw (proyecto)",
            shortDefinition = "Mano incompleta que ahora no está terminada, pero puede fortalecerse con la siguiente carta.",
            detail = "Proyectos típicos: proyecto de color con 4 cartas del mismo palo y 9 outs, proyecto de escalera abierta por ambos lados, o OESD, con 8 outs por ambos extremos, y gutshot, con 4 outs interiores. El proyecto es la base para hacer call, semi-bluff o float.",
            example = "Con board J♥ 9♥ 4♣ y tus cartas A♥ K♥, tienes un proyecto de color que se completa con un corazón en turn o river."
        ),
        "backdoor" to GlossaryText(
            name = "Backdoor",
            shortDefinition = "Proyecto que solo se completa si aciertan las dos cartas, turn y river. Si en el turn solo acierta una, la probabilidad de backdoor no se realiza.",
            detail = "Un proyecto backdoor de color o escalera tiene poca base para hacer call en el flop, pero si en el turn se vuelve backdoor, sirve como base para un barrel bluff en el river. Es una de las razones para hacer float.",
            example = "Con 2 corazones en el flop, si cae el turn de corazón, al hacer check el rival puedes planear un bluff en el river."
        ),
        "overpair" to GlossaryText(
            name = "Overpair",
            shortDefinition = "Pareja de mano más alta que el rango más alto del board. Por ejemplo: AA en un board K♦ 9♣ 4♠.",
            detail = "La overpair es muy fuerte en el flop, pero si en turn y river se acumulan overcards, su valor baja. La underpair es una pareja de mano más baja que la carta alta del board.",
            example = "Con pareja de mano 99 en un flop K♦ 9♣ 4♠ tienes un set, y con pareja de mano KK tienes una overpair."
        ),
        "nut" to GlossaryText(
            name = "The nuts",
            shortDefinition = "Mano más fuerte que se puede formar con el board actual. Se refiere a la mejor mano posible con la que puedes ganar.",
            detail = "Qué es la nuts cambia según la composición del board. Si en el board ya hay un color completado, con una pareja de mano no tienes la nuts, y la mano con el color más alto pasa a ser la nuts. También se dice 'nuts'.",
            example = "En un board A♠ K♠ Q♠ J♠, quien tiene T♠ tiene una escalera real de color y por tanto la nuts."
        ),
        "made-hand" to GlossaryText(
            name = "Mano hecha",
            shortDefinition = "Mano ya completada, de pareja en adelante, con la que podrías ir al showdown ahora mismo. Es el concepto opuesto al proyecto.",
            detail = "La mano hecha compite con su valor actual, y el proyecto compite con su valor futuro. En las decisiones del postflop, esta distinción es el punto de partida para elegir entre call y apuesta.",
            example = "En un board Ks Qd 7c, una mano con K es una mano hecha de pareja de reyes, y J♠ T♠ es un proyecto de escalera."
        ),
        "equity" to GlossaryText(
            name = "Equity",
            shortDefinition = "Tu parte del pozo si fueras al showdown. Normalmente se expresa como porcentaje de victoria.",
            detail = "La equity es un valor que reparte también el empate en partes. Por ejemplo, un all-in preflop AA contra KK tiene aproximadamente 82 por ciento de equity para AA y 18 por ciento para KK. La pestaña de simulador de probabilidad de esta app calcula esta parte con Monte Carlo.",
            example = "Si el pozo es 100 y tu equity es 60 por ciento, tu parte de este pozo en términos de valor esperado es 60."
        ),
        "simulator" to GlossaryText(
            name = "Simulación Monte Carlo",
            shortDefinition = "Método de estimar la equity repitiendo simulaciones aleatorias. Si las cartas del board aún no están decididas, se lanzan el resto al azar para aproximar la probabilidad de victoria.",
            detail = "La pestaña de simulador de probabilidad de esta app ejecuta por defecto 500.000 pruebas para reducir el error, y cuando no hay C++ nativo realiza el mismo cálculo con un fallback de JVM, funcionando igual también en las pruebas de calidad de escritorio.",
            example = "Si simulas el rango AsKd contra QQ+ 500.000 veces, la equity del AK converge aproximadamente en torno al 35 al 40 por ciento."
        ),
        "pot-odds" to GlossaryText(
            name = "Pot odds",
            shortDefinition = "Proporción del pozo que puedes obtener frente al importe necesario para hacer call. Si tu equity supera esta proporción, el call es favorable en EV.",
            detail = "Fórmula: equity necesaria igual a importe del call dividido entre (pozo más apuesta del rival más tu call). Por ejemplo, pozo 100 y apuesta del rival 50 requiere un call de 50, así que la equity necesaria es 50/(100+50+50) igual a 25 por ciento. Si la probabilidad de tu proyecto supera el 25 por ciento, haz call.",
            example = "Pozo 90 y apuesta del rival 30: equity necesaria 30/(90+30+30) igual a 20 por ciento. Un proyecto de 9 outs tiene aproximadamente 19 por ciento en el turn, así que el call o fold está en el límite."
        ),
        "outs" to GlossaryText(
            name = "Outs (regla del 2 y el 4)",
            shortDefinition = "Número de cartas que completan tu proyecto, los outs. En el flop se multiplica outs por 4, y en el turn por 2, para calcular aproximadamente el porcentaje de victoria.",
            detail = "Un proyecto de color de 9 outs se completa en aproximadamente 36 por ciento en el flop y 18 por ciento en el turn. Es una aproximación para las cartas restantes, dos o una, y se usa para juzgar rápido el call comparándolo con las pot odds.",
            example = "La probabilidad en el flop de un proyecto de escalera abierta por ambos lados, con 8 outs, es aproximadamente 32 por ciento, así que en un pozo con equity necesaria del 25 por ciento el call es favorable."
        ),
        "expected-value" to GlossaryText(
            name = "Valor esperado (EV)",
            shortDefinition = "Valor que muestra cuánto ganarías o perderías a largo plazo en promedio con cada decisión. Si repites una elección con EV positivo, al final obtendrás beneficio.",
            detail = "EV igual a (probabilidad de ganar por importe ganado) menos (probabilidad de perder por importe perdido). Todas las acciones del GTO y del solver se expresan al final como elecciones que maximizan o equilibran el EV.",
            example = "Un call que gana 100 con 60 por ciento de probabilidad y pierde 50 con 40 por ciento tiene un EV de 0.6 por 100 menos 0.4 por 50 igual a +40."
        ),
        "mdf" to GlossaryText(
            name = "MDF",
            shortDefinition = "Frecuencia mínima con la que debes seguir haciendo call ante la apuesta del rival para no quedar indefenso ante sus bluffs.",
            detail = "Fórmula: MDF igual a pozo dividido entre (pozo más apuesta del rival). Por ejemplo, pozo 100 y apuesta del rival 100 da un MDF del 50 por ciento, es decir, debes hacer call con más de la mitad de tu rango. Si defiendes menos que eso, el rival gana con cualquier mano con bluffs automáticos.",
            example = "Pozo 100 y apuesta del rival 75: MDF aproximadamente 57 por ciento. Debes defender el 57 por ciento incluyendo hasta las manos débiles del extremo bajo de tu rango de call."
        ),
        "spr" to GlossaryText(
            name = "SPR",
            shortDefinition = "Valor del stack efectivo dividido entre el pozo actual. Muestra cuán profundo es el stack respecto al pozo.",
            detail = "Si el SPR es bajo, por ejemplo 3 o menos, es fácil comprometerte con manos fuertes, y si el SPR es alto, 10 o más, juegas despacio centrándote en manos hechas como sets, doble pareja y escaleras. La profundidad de stack en spots preflop, como 25BB, también afecta al SPR.",
            example = "Con stack efectivo 200 y pozo 40, el SPR es 5. Antes de crear un pozo grande tras el flop debes mirar el rango con más cuidado."
        ),
        "effective-stack" to GlossaryText(
            name = "Stack efectivo",
            shortDefinition = "El stack menor entre los dos stacks de los jugadores. Determina el importe máximo que realmente puede estar en juego.",
            detail = "Si tu stack es 200 y el del rival es 50, el stack efectivo es 50. La equity, el EV del all-in y el SPR deben calcularse siempre con el stack efectivo para ser precisos.",
            example = "En un duelo de 100BB contra 30BB debes leer los rangos preflop con un stack efectivo de 30BB."
        ),
        "gto" to GlossaryText(
            name = "GTO",
            shortDefinition = "Game Theory Optimal. Estrategia de equilibrio que no pierde aunque el rival responda como responda. Ajusta la proporción entre bluff y valor para crear un estado imposible de neutralizar.",
            detail = "El GTO no es 'la respuesta correcta que siempre debes seguir', sino la estrategia de garantía mínima que no pierde valor esperado aunque el rival contraataque con cualquier estrategia a la tuya. Los rangos y los resultados del solver CFR+ de esta app aproximan esta solución de equilibrio.",
            example = "Si en el river mezclas valor y bluff en una proporción fija, tanto si el rival hace muchos calls como si hace pocos, mantienes el EV diseñado."
        ),
        "solver" to GlossaryText(
            name = "Solver",
            shortDefinition = "Programa que calcula la solución de equilibrio GTO en un spot concreto. Con simulaciones repetidas, CFR+, obtiene la frecuencia de apuesta, call y fold de cada mano.",
            detail = "La pestaña de 'river solver' de esta app recibe las 5 cartas del board y ambos rangos para obtener la solución aproximada con CFR+. El resultado del solver no es un 'haz siempre esto', sino un valor de referencia que muestra frecuencias y EV cercanos al equilibrio.",
            example = "Con board Ks Qd 7c 4h 2s y pozo 18, la solución del solver cuando el jugador fuera de posición apuesta el 75 por ciento es la salida por defecto de la pestaña de river de esta app."
        ),
        "river-solver" to GlossaryText(
            name = "River solver",
            shortDefinition = "Solver dedicado a spots de river. Con las 5 cartas del board fijas, calcula las frecuencias de apuesta, call y fold y el EV de ambos rangos.",
            detail = "En el river las cartas ya no se abren, así que el juego se acerca a un juego de suma constante. El EV del rango fuera de posición más el EV del rango en posición debe igualar el tamaño del pozo, y esto también se usa para verificar la consistencia del solver.",
            example = "En un spot de river con pozo 18, si la suma del EV de ambos rangos se acerca a 18, el cálculo es consistente."
        ),
        "mixed-strategy" to GlossaryText(
            name = "Estrategia mixta",
            shortDefinition = "Estrategia que reparte las acciones de forma probabilística, como a veces apostar y otras veces hacer check con la misma mano.",
            detail = "Los colores divididos en las celdas de la matriz de esta app o las frecuencias del solver son precisamente el mix. Por ejemplo, si divides AKs en 70 por ciento raise y 30 por ciento call, el rival no puede identificar tu mano y el EV también se equilibra.",
            example = "Dividir QQ en un spot de 3-bet entre 60 por ciento 3-bet y 40 por ciento call es una estrategia mixta."
        ),
        "blockers" to GlossaryText(
            name = "Blockers",
            shortDefinition = "Efecto por el que tus cartas reducen el número de combos de las manos fuertes, o de las manos débiles de call, del rival. Es la base para bluffear y para hacer call.",
            detail = "Por ejemplo, si en el board hay un as y tú tienes un as, los combos de ases del rival disminuyen y el bluff tiene más éxito. Al contrario, si bloqueas las manos con las que el rival haría call, la probabilidad de atrapar bluffs baja.",
            example = "En un bluff de river, si tú tienes los ases que representan el rango de call del rival, la tasa de éxito del bluff sube."
        ),
        "equity-realization" to GlossaryText(
            name = "Realización de equity",
            shortDefinition = "Proporción de tu equity que realmente se convierte en showdown o en llevarte el pozo. La tasa de realización varía según la posición y la habilidad.",
            detail = "Aunque la equity bruta sea igual, fuera de posición el rival puede hacerte abandonar el pozo o bloquearte el proyecto y la tasa de realización baja. Hacer float y raise son medios para subir la realización.",
            example = "Con la misma equity del 55 por ciento, en posición realizas casi toda, pero fuera de posición solo realizas el 70 por ciento."
        ),
        "showdown-value" to GlossaryText(
            name = "Valor de showdown",
            shortDefinition = "Grado en el que puedes ganar llegando hasta el final sin apostar. Se refiere a manos que solo ganan hasta el showdown, como una pareja débil.",
            detail = "Una mano con valor de showdown puede ganar en silencio con un check-call, pero si apuestas grande solo quedan las manos más fuertes y pierdes. Es un concepto que se confunde fácilmente con el bluff catcher, todo lo contrario.",
            example = "En un board A Q 7 4 2, una pareja de reyes, es decir, pareja media, tiene valor de showdown, así que lo principal suele ser el check-call."
        ),
        "bluff-catcher" to GlossaryText(
            name = "Bluff catcher",
            shortDefinition = "Mano que solo puede vencer al bluff del rival. Se refiere a una mano débil de showdown que sirve como base para hacer call en el river.",
            detail = "El bluff catcher vence al tramo de bluff del rival, pero pierde contra todo el tramo de valor. Por eso solo debe juzgarse con las pot odds y el MDF, calculando 'con qué frecuencia' debes hacer call. No es hacer call siempre por sensación.",
            example = "Con pozo 100 y apuesta del rival de 50 en el river, si el MDF es 67 por ciento, haces call con el tramo superior del bluff catcher y te retiras con el inferior."
        ),
        "tilt" to GlossaryText(
            name = "Tilt",
            shortDefinition = "Estado en el que por una alteración emocional, como una racha de derrotas o un bad beat, repites decisiones peores de lo normal.",
            detail = "El tilt no es un problema de habilidad, sino de gestión. Reglas como el stop-loss, por ejemplo descansar tras perder una cantidad determinada, limitar el tiempo de sesión y revisar decisiones sin importar el resultado reducen el tilt.",
            example = "Repetir calls forzados con manos dominadas tras perder varias veces seguidas es el ejemplo típico del tilt."
        ),
        "bad-beat" to GlossaryText(
            name = "Bad beat",
            shortDefinition = "Perder tras ser superado cuando ibas con una ventaja abrumadora. Es una derrota poco frecuente en probabilidad pero que se siente grande.",
            detail = "Un bad beat no es resultado de jugar mal. El valor esperado a largo plazo se mantiene, así que no debes evaluar la decisión solo por el resultado, el error de 'resulting'. Al revisar una mano, debes juzgarla por el EV en el momento de decidir, no por el resultado.",
            example = "Cuando con AA contra 22 el board trae dos doses y gana la pareja de mano baja, perder con una equity de 95:5 es un bad beat."
        ),
        "cooler" to GlossaryText(
            name = "Cooler",
            shortDefinition = "Situación en la que ambos tienen manos muy fuertes y pierdes un pozo grande sin poder evitarlo. También se expresa como 'cold deck'.",
            detail = "Un cooler es una situación estructural ajena al error de juego. Duelos como AA contra KK, set contra set superior, o color contra color más alto son típicos. No hay forma de evitar un cooler, solo acumular EV con perspectiva a largo plazo.",
            example = "Cuando tu KK se enfrenta al AA del rival en un all-in preflop, aunque ambos jueguen bien, uno de los dos sufre un cooler."
        ),
        "call-station" to GlossaryText(
            name = "Calling station",
            shortDefinition = "Apodo slang para el tipo de jugador que hace call demasiado a menudo y con manos demasiado débiles. Es vulnerable a las apuestas de valor pero no se retira ante los bluffs.",
            detail = "Contra un calling station, en lugar de reducir los bluffs, la vía correcta es apostar valor sólido, incluyendo valor fino. El patrón típico es un VPIP alto con un PFR bajo.",
            example = "En lugar de intentar un bluff en el river, cuando vas ganando apuestas grande para inducir el call, y esa es la forma de explotar a un calling station."
        ),
        "protection" to GlossaryText(
            name = "Protección (apuesta de protección)",
            shortDefinition = "Acción de apostar para proteger una mano que vas ganando pero que tiene muchos outs que pueden darle la vuelta. Su objetivo es cobrarle al proyecto del rival.",
            detail = "La protección no sirve para que una mano mejor haga call, sino que es una apuesta defensiva para que un proyecto débil no se complete gratis. Sin embargo, no siempre es rentable, y el solver moderno lo explica sustituyéndolo por el diseño de proporciones de valor y bluff.",
            example = "Con pareja alta en un board con proyecto de color, con una apuesta media empeoras las pot odds del proyecto del rival."
        ),
        "implied-odds" to GlossaryText(
            name = "Implied odds",
            shortDefinition = "Recompensa real del call calculada incluyendo también la posibilidad de ganarle más fichas al rival en la siguiente calle tras hacer call.",
            detail = "Las pot odds solo miran el pozo actual, pero las implied odds suman el importe que puedes ganar en calles futuras cuando aciertas. Si al acertar un set o un color puedes llevarte todo el stack del rival, el call puede ser favorable aunque las odds actuales no lo sean.",
            example = "En una situación de proyecto de set con pozo 100 y call de 25, si al acertar puedes ganar el stack de 300 del rival, el call se justifica considerando también las implied odds."
        ),
        "reverse-implied-odds" to GlossaryText(
            name = "Reverse implied odds",
            shortDefinition = "Situación en la que aunque completes el proyecto pierdes contra una mano más fuerte del rival y acabas perdiendo aún más. Es lo contrario de las implied odds.",
            detail = "Proyectos de color o escalera bajos, aunque se completen, el rival puede tener un color o una escalera más alta. Si las reverse implied odds son grandes, aunque las pot odds actuales parezcan correctas, el call da pérdida.",
            example = "En un board J♥ T♥ 8♠ haces call con un proyecto bajo de corazones, pero en el river cae un corazón y el rival tiene un color más alto: ese es el ejemplo de reverse implied odds."
        ),
        "bet-sizing" to GlossaryText(
            name = "Tamaño de apuesta",
            shortDefinition = "Técnica de decidir el importe de apuesta según la situación. Con la misma mano, según el tamaño cambia la distribución de call y fold del rival.",
            detail = "El solver normalmente divide el rango del rival con algunos tamaños estándar, por ejemplo el 33, 75 y 125 por ciento del pozo. Si usas el tamaño de forma consistente en todo tu rango, el rival no puede acotar tu mano.",
            example = "Si unificas siempre el open raise en 2.5BB, aunque mezcles manos fuertes y bluffs, el rival no puede leerte."
        ),
        "overbet" to GlossaryText(
            name = "Overbet",
            shortDefinition = "Acción de apostar un importe mayor que el pozo. Normalmente se llama overbet a apostar el 125 por ciento del pozo o más.",
            detail = "El overbet maximiza la fold equity y presiona el tramo de fuerza media del rival. En el river se usa principalmente cuando tienes ventaja de nuts, y deja al rival una decisión difícil entre call y fold.",
            example = "En el river, cuando tienes muchas de las mejores manos posibles y el rango del rival es débil, apostar el 150 por ciento del pozo es el ejemplo típico."
        ),
        "pot-control" to GlossaryText(
            name = "Control del pozo",
            shortDefinition = "Jugada de impedir que el pozo crezca con una mano que tiene valor de showdown pero es ambigua para crear un pozo grande.",
            detail = "Si mantienes el pozo pequeño con un check back o una apuesta pequeña, evitas perder un pozo grande ante una mano fuerte del rival. Se usa con manos como la pareja media, que pueden ganar pero dan carga para hacer call ante una apuesta grande.",
            example = "En el turn, mantener el pozo pequeño haciendo check con tu pareja media es control del pozo."
        ),
        "thin-value" to GlossaryText(
            name = "Thin value (valor fino)",
            shortDefinition = "Apuesta de valor fina. Apuesta de valor pequeña que solo se hace cuando la probabilidad de ganar es alta pero si el rival hace call en su mayoría tendrá una mano más fuerte.",
            detail = "El thin value es una apuesta que toma como objetivo también el rango débil de call del rival. Si lo haces demasiado a menudo, pierdes repetidamente ante bluff catchers, y si no lo haces, pierdes beneficio. El solver diseña fino el extremo bajo de su rango de valor para equilibrarlo.",
            example = "En el river apostar solo el 25 por ciento del pozo con pareja alta para que el rival haga call con su bluff catcher y sus parejas débiles es thin value."
        ),
        "hero-call" to GlossaryText(
            name = "Hero call",
            shortDefinition = "Call que, basándose en la intuición y el análisis del rival, hace call con una mano ambigua matemáticamente ante un importe grande para atrapar un bluff.",
            detail = "El hero call solo se justifica si observaste que el rival mete bluffs a menudo. Según el criterio GTO es una mano límite incluida en la frecuencia de call, pero en la práctica la clave es leer la tendencia del rival.",
            example = "Hacer call en el river ante una apuesta grande con una mano a nivel de carta alta para atrapar los bluffs continuos del rival es un hero call."
        ),
        "range-advantage" to GlossaryText(
            name = "Ventaja de rango",
            shortDefinition = "Ventaja que viene de tener en general un rango más fuerte que el rival, como el agresor del preflop.",
            detail = "El agresor tiene más manos fuertes que el rival en el flop, así que puede apostar con más frecuencia y con tamaños más grandes. Junto con el concepto contrario, la ventaja de nuts, es decir, la proporción de mejores manos, sirve como base para los tamaños del solver.",
            example = "Tras una apertura del BTN, si en el flop sale A K 2, el BTN tiene mucho AK en su rango y tiene ventaja de rango sobre la BB."
        ),
        "nut-advantage" to GlossaryText(
            name = "Ventaja de nuts",
            shortDefinition = "Grado de ventaja por tener más manos mejores posibles, las nuts, del board que el rival.",
            detail = "Si la ventaja de nuts es grande, puedes presionar al rival con apuestas de tamaño grande o overbet, y si es pequeña, equilibras con tamaños pequeños o check. El solver elige el tamaño mirando este indicador.",
            example = "En un board monocolor, si tu probabilidad de tener color es mayor que la del rival, la ventaja de nuts está de tu lado."
        ),
        "range-narrowing" to GlossaryText(
            name = "Estrechamiento de rango",
            shortDefinition = "Proceso de estrechar el rango del rival cada vez que ves su acción, call, raise o fold.",
            detail = "Toda acción aporta información. Si el rival hace call quedan manos débiles y proyectos fuertes, y si hace raise quedan tramos fuertes, por ejemplo. Cuanto más estrechas el rango, mayor es la precisión de las decisiones posteriores.",
            example = "Si el rival hace un 3-bet, su rango se estrecha a manos premium y algunos bluffs."
        ),
        "polarized-range" to GlossaryText(
            name = "Rango polarizado",
            shortDefinition = "Rango compuesto solo por manos fuertes de valor y bluffs. Casi no hay manos medias.",
            detail = "El rango polarizado encaja bien con apuestas grandes. El rival debe hacer call ante manos fuertes y retirarse ante débiles, y al no haber manos medias puedes empujar la decisión a un extremo. El rango de 4-bet es el ejemplo típico.",
            example = "El rango de 4-bet solo tiene AA, KK y AKs y algunos bluffs, así que es un rango polarizado típico."
        ),
        "merged-range" to GlossaryText(
            name = "Rango fusionado",
            shortDefinition = "Rango continuo sin cortes, desde manos fuertes hasta manos medias.",
            detail = "El rango fusionado encaja bien con apuestas pequeñas o un juego centrado en call. Como también puede ganar con manos medias, dificulta que el rival meta solo bluffs, y tú también puedes seguir jugando con manos variadas.",
            example = "El rango de defensa de la BB suele continuar de forma fusionada desde parejas débiles hasta broadway."
        ),
        "equity-denial" to GlossaryText(
            name = "Denegación de equity",
            shortDefinition = "Acción de apostar para impedir que el proyecto del rival se complete gratis, bloqueando la realización de su equity.",
            detail = "Si al rival con proyecto le das carta gratuita, su equity se realiza tal cual. Si apuestas para que haga call o se retire, puedes recortar su equity. Es un concepto similar a la protección, pero explicado desde el punto de vista de la equity.",
            example = "En un board con proyecto de color, apostar con pareja alta para empeorar las pot odds del proyecto del rival es denegación de equity."
        ),
        "multiway" to GlossaryText(
            name = "Pozo multiway",
            shortDefinition = "Estado en el que han participado 3 o más jugadores en un pozo. A diferencia del heads-up, los rangos de los rivales se solapan y el juego cambia.",
            detail = "En multiway, como hay varios rivales, el valor de las manos fuertes sube pero los bluffs tienen más dificultad para triunfar. Brillan jugadas que buscan un pozo grande al acertar, como el set mining, y el float cuando la posición es buena.",
            example = "En un pozo multiway con apertura de UTG, call de HJ y call de BTN, es difícil crear un pozo grande con una sola pareja."
        ),
        "heads-up" to GlossaryText(
            name = "Heads-up",
            shortDefinition = "Duelo en el que solo compiten 2 jugadores. O situación de pozo en la que solo quedan 2 jugadores.",
            detail = "En heads-up cambian la estructura de ciegas y el concepto de posición, y casi todas las manos pasan a ser jugables. El botón y las ciegas se alternan, y en el postflop el BTN está en posición y la BB fuera de posición.",
            example = "Cuando un torneo se queda con solo 2 jugadores, entra en la fase heads-up en la que todas las manos se juegan amplio."
        ),
        "icm" to GlossaryText(
            name = "ICM",
            shortDefinition = "Cálculo que modela cómo el valor de las fichas en un torneo cambia según la estructura de premios. Distingue el EV en fichas del EV en dinero real.",
            detail = "En la fase final de un torneo, la proporción en la que una ficha se convierte en premio real cambia continuamente. Por eso, en una mesa final, incluso un all-in ligeramente favorable puede tener EV negativo por la presión ICM en la burbuja.",
            example = "En la burbuja, lo que para un stack grande es un call fácil, para un stack medio que si queda eliminado termina sin premio puede ser una pérdida según el ICM."
        ),
        "bubble" to GlossaryText(
            name = "Burbuja",
            shortDefinition = "Etapa justo antes del número de jugadores que cobran premios en un torneo. Cuando revienta la burbuja, a todos los restantes se les garantiza premio.",
            detail = "En la burbuja el coste de quedar eliminado aumenta y se juega tight, y los stacks grandes lo aprovechan para presionar. Es el tramo en el que el ICM es más importante.",
            example = "Aunque queden 101 jugadores para 100 premios, el líder en fichas puede meter presión preflop incluso con manos débiles."
        ),
        "variance" to GlossaryText(
            name = "Varianza",
            shortDefinition = "Volatilidad que indica cuánto se tambalea el resultado sin importar la habilidad.",
            detail = "Aunque el valor esperado sea positivo, el resultado a corto plazo sube y baja mucho por la varianza. Cuanto mayor es la varianza, más converge a la media en una muestra larga, así que no debes juzgar la habilidad solo por resultados cortos.",
            example = "Un torneo en el que a menudo entras en all-in tiene más varianza que el cash game, y una racha de derrotas puede alargarse."
        ),
        "bankroll" to GlossaryText(
            name = "Gestión del bankroll",
            shortDefinition = "Técnica de gestión de fondos que consiste en dividir y proteger el dinero de juego, el bankroll, según la apuesta.",
            detail = "Si el bankroll es pequeño frente a la apuesta, puedes quebrar sin importar la habilidad. Normalmente se recomiendan al menos 20 a 30 buy-ins, y en torneos de gran varianza aún más.",
            example = "Con un bankroll de 2000000 solo jugando partidas con buy-in de 100000, es difícil aguantar la varianza."
        ),
        "downswing" to GlossaryText(
            name = "Downswing",
            shortDefinition = "Tramo de bajada en el que el resultado sigue siendo malo contra lo esperado.",
            detail = "Un downswing muchas veces no es una bajada de habilidad, sino resultado de la varianza. En este periodo lo correcto es bajar la apuesta y aumentar la frecuencia de revisión, y si sigues jugando emocionalmente lleva al tilt.",
            example = "Un tramo en el que el EV de tus all-ins sigue saliendo desafortunado y pierdes 10 buy-ins es un downswing."
        ),
        "regular" to GlossaryText(
            name = "Regular",
            shortDefinition = "Forma de llamar a un jugador habitual y habilidoso que aparece a menudo en la misma partida.",
            detail = "En duelos entre regulares importan el equilibrio y leer al rival. Como ambos van estrechando sus rangos, es más difícil ganar valor esperado que contra un fish.",
            example = "Los regulares de mesas de apuestas altas conocen las frecuencias de 3-bet y de bluff mutuas."
        ),
        "fish" to GlossaryText(
            name = "Fish",
            shortDefinition = "Slang para un jugador de bajo nivel que entrega valor esperado fácilmente a los rivales.",
            detail = "Un fish juega rangos amplios, hace muchos calls y repite errores grandes. Contra un fish, la clave del beneficio es reducir los bluffs y repetir valor sólido, es decir, explotar al rival débil.",
            example = "Un calling station que hace call con cualquier mano es un tipo típico de fish."
        ),
        "nit" to GlossaryText(
            name = "Nit",
            shortDefinition = "Tipo de jugador que juega solo extremadamente tight y casi no tiene bluffs.",
            detail = "Un nit solo juega manos fuertes, así que su rango es estrecho y predecible. En cambio, si le metes un bluff en su mayoría se retira y ganas al momento, pero si dos nits se enfrentan el pozo se hace pequeño.",
            example = "Si apuestas grande contra un nit con VPIP del 8 por ciento, en su mayoría se retira."
        ),
        "punt" to GlossaryText(
            name = "Punt",
            shortDefinition = "Acción de cometer un error grande y claramente perdedor. Se expresa como 'hacer punt'.",
            detail = "Un punt se refiere a un call que pierde mucho EV o a un bluff temerario. Aparece a menudo en estado de tilt, y al revisar es el patrón que primero debes corregir.",
            example = "Hacer un overbet bluff grande en el river con una mano de aire que ni siquiera se lee como algo es un punt."
        )
    )
}
