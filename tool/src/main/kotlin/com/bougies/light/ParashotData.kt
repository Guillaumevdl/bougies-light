package com.bougies.light

import java.text.Normalizer

data class ParashaDetails(
    val title: Map<String, String>,
    val book: Map<String, String>,
    val summary: Map<String, String>
)

object ParashotData {
    val DATA = mapOf(
        "bereshit" to ParashaDetails(
            title = mapOf("FR" to "Bereshit (Au commencement)", "EN" to "Bereshit (In the beginning)", "HE" to "בראשית", "ES" to "Bereshit (En el principio)", "RU" to "Берешит (В начале)", "PT" to "Bereshit (No princípio)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Création du monde en six jours et repos du Shabbat. Adam et Ève désobéissent dans le jardin d'Éden et sont exilés. Caïn tue son frère Abel. La lignée humaine se corrompt jusqu'à l'époque de Noé.", "EN" to "Creation of the world in six days and the first Shabbat. Adam and Eve disobey in the Garden of Eden and are expelled. Cain kills Abel. Humankind's moral decline leads to the generation of the Flood.", "HE" to "בריאת העולם בשישה ימים והשבת הראשונה. חטא אדם וחוה בגן עדן וגירושם. קין רוצח את הבל. שקיעה מוסרית של האנושות עד לדור המבול.", "ES" to "Creación del mundo en seis días y el primer Shabat. Adán y Eva desobedecen en el Jardín de Edén y son expulsados. Caín mata a Abel. Declinación moral de la humanidad hasta la generación del Diluvio.", "RU" to "Сотворение мира за шесть дней и первый Шаббат. Адам и Ева нарушают запрет в Эдемском саду и изгоняются. Каин убивает Авеля. Моральный упадок человечества ведет к Потопу.", "PT" to "Criação do mundo em seis dias e o primeiro Shabat. Adão e Eva desobedecem no Jardim do Éden e são expulsos. Caim mata Abel. O declínio moral da humanidade leva à geração do Dilúvio.")
        ),
        "noach" to ParashaDetails(
            title = mapOf("FR" to "Noach (Noé)", "EN" to "Noach (Noah)", "HE" to "נח", "ES" to "Noaj (Noé)", "RU" to "Ноах (Ной)", "PT" to "Noach (Noé)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Dieu commande à Noé de construire l'Arche pour sauver sa famille et les couples d'animaux du Déluge. Après la décrue, l'Alliance de l'arc-en-ciel est établie. Construction et chute de la Tour de Babel.", "EN" to "God commands Noah to build an Ark to save his family and animal species from the Great Flood. After the waters recede, God establishes the rainbow covenant. The generation of Babel builds the Tower.", "HE" to "ה' מצווה על נח לבנות תיבה כדי להציל את משפחתו וזוגות של בעלי חיים מהמבול. ברית הקשת בענן נכרתת לאחר המבול. בניית מגדל בבל ובלבול השפות.", "ES" to "Dios ordena a Noé construir el Arca para salvar a su familia y animales del Gran Diluvio. Tras el diluvio, se establece el pacto del arcoíris. La humanidad construye la Torre de Babel y es dispersada.", "RU" to "Б-г велит Ною построить Ковчег для спасения семьи и животных от Всемирного потопа. После потопа устанавливается Завет радуги. Строительство Вавилонской башни и рассеяние народов.", "PT" to "Deus ordena que Noé construa uma Arca para salvar sua família e as espécies de animais do Grande Dilúvio. Após as águas baixarem, estabelece-se a aliança do arco-íris. Construção da Torre de Babel.")
        ),
        "lechlecha" to ParashaDetails(
            title = mapOf("FR" to "Lech-Lecha (Va vers toi)", "EN" to "Lech-Lecha (Go forth)", "HE" to "לך-לך", "ES" to "Lej Lejá (Vete de tu tierra)", "RU" to "Лех Леха (Уходи)", "PT" to "Lech-Lecha (Vai-te)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Dieu appelle Abram à quitter sa terre pour Canaan, lui promettant une descendance innombrable. Abram et Sara font face à la famine et l'exil. Alliance entre les morceaux et commandement de la circoncision (Brit Milah).", "EN" to "God commands Abram to leave his homeland for Canaan, promising to make him a great nation. Abram and Sarai face famine in Egypt. God establishes the Covenant between the Parts; Abram is circumcised.", "HE" to "ה' מצווה על אברם לעזוב את ארצו אל כנען ומבטיח לו זרע רב. אברם ושרי מתמודדים עם רעב וגלות. ברית בין הבתרים ומצוות ברית מילה.", "ES" to "Dios ordena a Abram dejar su tierra para ir a Canaán, prometiéndole descendencia. Abram y Sarai enfrentan hambre en Egipto. Dios establece el Pacto entre las Partes; Abram recibe el precepto de la circuncisión.", "RU" to "Б-г велит Авраму оставить родину ради Ханаана, обещая великое потомство. Аврам и Сарай сталкиваются с голодом. Союз между частями и заповедь обрезания (Брит Мила).", "PT" to "Deus ordena que Abrão deixe sua terra natal rumo a Canaã, prometendo-lhe descendência. Abrão e Sarai enfrentam a fome no Egito. Estabelece-se a Aliança entre as Partes e o mandamento da circuncisão.")
        ),
        "vayeira" to ParashaDetails(
            title = mapOf("FR" to "Vayeira (Et il apparut)", "EN" to "Vayeira (And He appeared)", "HE" to "וירא", "ES" to "Vayerá (Y se apareció)", "RU" to "Вайера (И явился)", "PT" to "Vayeira (E apareceu)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Trois anges visitent Abraham pour annoncer la naissance d'Isaac. Destruction de Sodome et Gomorrhe; sauvetage de Loth. Naissance d'Isaac et renvoi d'Ismaël. L'épreuve suprême de la ligature d'Isaac (Akeidat Yitzhak).", "EN" to "Three angels visit Abraham to announce Isaac's birth. Abraham pleads for Sodom and Gomorrah, which are destroyed. Isaac is born; Hagar and Ishmael are sent away. Abraham faces the ultimate test: the Binding of Isaac.", "HE" to "שלושה מלאכים מבקרים את אברהם ומבשרים על הולדת יצחק. מהפכת סדום ועמורה והצלת לוט. הולדת יצחק וגירוש ישמעאל. הניסיון העשירי והקשה מכולם: עקדת יצחק.", "ES" to "Tres ángeles visitan a Abraham para anunciar el nacimiento de Isaac. Abraham intercede por Sodoma y Gomorra, que acaban destruidas. Nace Isaac; Agar e Ismael son expulsados. Abraham supera la prueba de la Atadura de Isaac.", "RU" to "Три ангела навещают Авраама и возвещают о рождении Ицхака. Гибель Содома и Гоморры; спасение Лота. Рождение Ицхака и изгнание Ишмаэля. Великое испытание веры: Связывание Ицхака (Акеда).", "PT" to "Três anjos visitam Abraão para anunciar o nascimento de Isaque. Destruição de Sodoma e Gomorra; salvamento de Ló. Nascimento de Isaque e envio de Ismael. A provação máxima do Sacrifício de Isaque.")
        ),
        "chayeisara" to ParashaDetails(
            title = mapOf("FR" to "Chayei Sara (Vie de Sarah)", "EN" to "Chayei Sarah (Life of Sarah)", "HE" to "חיי שרה", "ES" to "Jayé Sará (Vida de Sara)", "RU" to "Хайей Сара (Жизнь Сары)", "PT" to "Chayei Sara (Vida de Sara)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Sarah meurt et Abraham achète la grotte de Makhpéla à Hébron pour l'ensevelir. Abraham envoie son serviteur Eliézer chercher une épouse pour Isaac; il rencontre Rébecca au puits. Mort d'Abraham.", "EN" to "Sarah dies; Abraham purchases the Cave of Machpelah in Hebron as a burial site. Abraham sends Eliezer to find a wife for Isaac; Eliezer meets Rebecca at the well. Abraham dies and is buried next to Sarah.", "HE" to "שרה נפטרה ואברהם רוכש את מערת המכפלה בחברון כמקום קבורה. אברהם שולח את אליעזר למצוא כלה ליצחק; אליעזר מוצא את רבקה ליד הבאר. מות אברהם וקבורתו.", "ES" to "Fallece Sara; Abraham compra la Cueva de Macpelá en Hebrón para enterrarla. Abraham envía a Eliezer a buscar esposa para Isaac, quien encuentra a Rebeca junto al pozo. Abraham fallece.", "RU" to "Сара умирает; Авраам приобретает пещеру Махпела в Хевроне для её погребения. Авраам отправляет Элиэзера найти жену Ицхаку; тот встречает Ривку у колодца. Смерть Авраама.", "PT" to "Sarah morre; Abraão compra a Caverna de Macpela em Hebron para sepultá-la. Abraão envia seu servo Eliézer para buscar uma esposa para Isaque; ele encontra Rebeca junto ao poço. Morte de Abraão.")
        ),
        "toledot" to ParashaDetails(
            title = mapOf("FR" to "Toledot (Engendrements)", "EN" to "Toledot (Generations)", "HE" to "תולדות", "ES" to "Toledot (Generaciones)", "RU" to "Толдот (Родословие)", "PT" to "Toledot (Gerações)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Naissance des jumeaux Ésaü et Jacob, qui s'affrontent dès le sein maternel. Ésaü vend son droit d'aînesse à Jacob pour un plat de lentilles. Jacob obtient par ruse la bénédiction d'Isaac destinée à Ésaü.", "EN" to "Rebecca gives birth to twins Esau and Jacob, who struggle in the womb. Esau sells his birthright to Jacob for red lentil stew. Later, Jacob disguises himself as Esau and receives Isaac's primary blessing.", "HE" to "רבקה יולדת את התאומים עשו ויעקב הנאבקים עוד בבטנה. עשו מוכר ליעקב את הבכורה עבור נזיד עדשים. יעקב מקבל במרמה את ברכת יצחק שיועדה לעשו.", "ES" to "Rebeca da a luz a los mellizos Esaú y Jacob, en conflicto desde el vientre. Esaú vende su primogenitura a Jacob por un plato de lentejas. Jacob obtiene con astucia la bendición paterna destinada a Esaú.", "RU" to "Рождение близнецов Эсава и Яакова. Эсав продает право первородства Яакову за чечевичную похлебку. С помощью Ривки Яаков хитростью получает от Ицхака благословение первородного.", "PT" to "Nascimento dos gêmeos Esaú e Jacó. Esaú vende seu direito de primogenitura a Jacó por um prato de lentilhas. Jacó, incentivado por Rebeca, obtém com astúcia a bênção de Isaque destinada a Esaú.")
        ),
        "vayetzei" to ParashaDetails(
            title = mapOf("FR" to "Vayetzei (Et il sortit)", "EN" to "Vayetzei (And he went out)", "HE" to "ויצא", "ES" to "Vayetzé (Y salió)", "RU" to "Вайеце (И вышел)", "PT" to "Vayetzei (E saiu)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Fuyant la colère d'Ésaü, Jacob rêve de l'échelle céleste. Il travaille 14 ans chez son oncle Laban pour épouser Léa et Rachel. Naissance de ses onze premiers fils et d'une fille. Prospérité et fuite de chez Laban.", "EN" to "Fleeing Esau, Jacob dreams of a ladder reaching to heaven. He works 14 years for Laban to marry Leah and Rachel. Eleven sons and one daughter are born to Jacob in Haran. Jacob prospers and secretly flees Laban.", "HE" to "יעקב בורח מעשו וחולם על סולם שראשו מגיע השמימה. הוא עובד 14 שנים אצל לבן כדי לשאת את לאה ורחל. נולדים לו 11 בנים ובת בחרן. יעקב מעשיר ובורח מלבן.", "ES" to "Huyendo de Esaú, Jacob sueña con una escalera que llega al cielo. Trabaja 14 años para Labán para casarse con Lea y Raquel. Le nacen once hijos y una hija. Jacob prospera y escapa de la casa de Labán.", "RU" to "Спасаясь от Эсава, Яаков видит сон о лестнице в небо. Он работает 14 лет у Лавана, чтобы жениться на Лее и Рахели. В Харане у него рождаются 11 сыновей и дочь. Яаков богатеет и тайно уходит от Лавана.", "PT" to "Fugindo de Esaú, Jacó sonha com uma escada que atinge o céu. Ele trabalha 14 anos para Labão para casar com Leia e Raquel. Nascem-lhe 11 filhos e uma filha em Harã. Jacó enriquece e foge.")
        ),
        "vayishlach" to ParashaDetails(
            title = mapOf("FR" to "Vayishlach (Et il envoya)", "EN" to "Vayishlach (And he sent)", "HE" to "וישלח", "ES" to "Vayishlaj (Y envió)", "RU" to "Вайишлах (И отправил)", "PT" to "Vayishlach (E enviou)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Jacob se prépare à retrouver Ésaü. Il lutte avec un ange mystérieux et reçoit le nom d'Israël. Réconciliation pacifique des frères. Tragédie de Dina à Sichem. Mort de Rachel en donnant naissance à Benjamin.", "EN" to "Jacob prepares to meet Esau. He wrestles with a mysterious angel and is renamed Israel. The brothers reconcile peacefully. Dinah is abducted in Shechem. Rachel dies giving birth to Benjamin; Isaac dies.", "HE" to "יעקב נערך לפגוש את עשו. הוא נאבק בלילה עם מלאך ומקבל את השם 'ישראל'. האחים מתפייסים בשלום. מעשה דינה ושכם. רחל נפטרת בלידת בנימין; יצחק נפטר.", "ES" to "Jacob se prepara para reencontrarse con Esaú. Lucha por la noche con un ángel y es renombrado Israel. Los hermanos se reconcilian en paz. Tragedia de Dina en Siquem. Raquel muere al dar a luz a Benjamín.", "RU" to "Яаков готовится к встрече с Эсавом. Он борется со странным ангелом и получает имя Израиль. Примирение братьев. Похищение Дины в Шхеме. Рахель умирает при родах Биньямина; смерть Ицхака.", "PT" to "Jacó prepara-se para reencontrar Esaú. Luta com um anjo misterioso e é renomeado Israel. Reconciliação pacífica dos irmãos. Tragédia de Diná em Siquém. Raquel morre ao dar à luz Benjamim.")
        ),
        "vayeshev" to ParashaDetails(
            title = mapOf("FR" to "Vayeshev (Et il s'établit)", "EN" to "Vayeshev (And he dwelt)", "HE" to "וישב", "ES" to "Vayishev (Y habitó)", "RU" to "Вайешев (И поселился)", "PT" to "Vayeshev (E habitou)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Joseph, préféré de Jacob, raconte ses rêves prophétiques. Jaloux, ses frères le vendent comme esclave en Égypte. Histoire de Juda et Tamar. Joseph résiste à la femme de Putiphar et se retrouve injustement emprisonné.", "EN" to "Jacob's favorite son, Joseph, shares dreams of future rule. Jealous, his brothers sell him into Egyptian slavery. Judah and Tamar's narrative. Joseph resists Potiphar's wife, is falsely accused and imprisoned.", "HE" to "יוסף, הבן המועדף על יעקב, מספר את חלומותיו. אחיו המקנאים מוכרים אותו לעבד למצרים. מעשה יהודה ותמר. יוסף מסרב לאשת פוטיפר ונשלח לכלא באשמת שווא.", "ES" to "José, el hijo predilecto de Jacob, tiene sueños proféticos. Sus hermanos, celosos, lo venden como esclavo a Egipto. Relato de Judá y Tamar. José rechaza a la esposa de Potifar y termina encarcelado injustamente.", "RU" to "Яаков выделяет Иосифа, который видит пророческие сны. Братья из ревности продают Иосифа в рабство в Египет. История Иегуды и Тамар. Иосиф отвергает жену Потифара и попадает в тюрьму.", "PT" to "José, o preferido de Jacó, conta seus sonhos proféticos. Seus irmãos o vendem como escravo para o Egito. História de Judá e Tamar. José resiste à esposa de Potifar e é injustamente encarcerado.")
        ),
        "miketz" to ParashaDetails(
            title = mapOf("FR" to "Miketz (Au bout de)", "EN" to "Miketz (At the end of)", "HE" to "מקץ", "ES" to "Miketz (Al cabo de)", "RU" to "Микец (В конце)", "PT" to "Miketz (Ao fim de)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Pharaon rêve de vaches et d'épis. Joseph sort de prison pour interpréter ces rêves de famine, et devient vice-roi d'Égypte. Ses frères viennent chercher du blé; Joseph les teste sans révéler son identité.", "EN" to "Pharaoh has dreams of cows and grain. Joseph is freed from prison to interpret them as seven years of plenty and seven of famine. Joseph becomes ruler of Egypt. His brothers arrive to buy grain; he tests them.", "HE" to "פרעה חולם על הפרות והשיבולים. יוסף מובא מהכלא כדי לפתור את החלומות וממונה למשנה למלך מצרים. אחיו יורדים למצרים לשבור שבר; יוסף בוחן אותם בחשאי.", "ES" to "Faraón tiene sueños proféticos de vacas y espigas. José es liberado para interpretarlos como años de abundancia y hambruna. Convertido en virrey, José pone a prueba a sus hermanos cuando estos van a comprar trigo.", "RU" to "Фараон видит сны о коровах и колосьях. Иосифа освобождают для толкования: впереди 7 лет изобилия и 7 лет голода. Иосиф становится правителем Египта. Братья приходят за зерном, Иосиф испытывает их.", "PT" to "Faraó sonha com vacas e espigas. José sai da prisão para interpretar os sonhos de fartura e fome, tornando-se vice-rei do Egito. Seus irmãos vêm comprar trigo; José os testa sob disfarce.")
        ),
        "vayigash" to ParashaDetails(
            title = mapOf("FR" to "Vayigash (Et il s'approcha)", "EN" to "Vayigash (And he drew near)", "HE" to "ויגש", "ES" to "Vayigash (Y se acercó)", "RU" to "Вайигаш (И подошел)", "PT" to "Vayigash (E aproximou-se)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Juda supplie Joseph d'épargner Benjamin en s'offrant comme esclave à sa place. Bouleversé, Joseph révèle son identité à ses frères. Il pardonne et invite Jacob et toute sa famille à s'installer en Égypte.", "EN" to "Judah pleads eloquently for Benjamin's release, offering himself as a slave instead. Overcome, Joseph reveals his identity to his brothers. Joseph forgives them and invites Jacob's family to settle in Goshen.", "HE" to "יהודה ניגש אל יוסף ומציע את עצמו כעבד במקום בנימין. יוסף נרעש ומגלה את זהותו לאחיו. הוא מוחל להם ומזמין את יעקב וכל משפחתו לרדת לגושן שבמצרים.", "ES" to "Judá suplica a José por la libertad de Benjamín, ofreciéndose en su lugar. Conmovido, José revela su identidad a sus hermanos, los perdona y los invita junto con Jacob a establecerse en la tierra de Gosén.", "RU" to "Иегуда просит Иосифа отпустить Биньямина, предлагая себя в рабство вместо него. Растроганный Иосиф открывается братьям, прощает их и приглашает отца Яакова со всей семьей переселиться в Египет.", "PT" to "Judá suplica por Benjamin, oferecendo-se como escravo em seu lugar. Emocionado, José revela sua identidade aos irmãos. Perdoa-os e convida Jacó e toda a família a residir na região de Gósen.")
        ),
        "vayechi" to ParashaDetails(
            title = mapOf("FR" to "Vayechi (Et il vécut)", "EN" to "Vayechi (And he lived)", "HE" to "ויחי", "ES" to "Vayejí (Y vivió)", "RU" to "Вайехи (И жил)", "PT" to "Vayechi (E viveu)"),
            book = mapOf("FR" to "Genèse", "EN" to "Genesis", "HE" to "בראשית", "ES" to "Génesis", "RU" to "Бытие", "PT" to "Gênesis"),
            summary = mapOf("FR" to "Jacob vit ses dernières années en Égypte. Il adopte et bénit les fils de Joseph, Éphraïm et Manassé, puis prophétise sur le destin de ses douze fils. Mort de Jacob, puis mort de Joseph, fermant le livre de la Genèse.", "EN" to "Jacob spends his final years in Egypt. He adopts and blesses Joseph's sons, Ephraim and Manasseh, then gives blessings to all twelve of his sons. Jacob dies and is buried in Hebron; Joseph dies in Egypt.", "HE" to "יעקב חי את שנותיו האחרונות במצרים. הוא מאמץ ומברך את בני יוסף, אפרים ומנשה, ומנבא את עתיד 12 השבטים. יעקב נפטר ונקבר בחברון. מות יוסף חותם את ספר בראשית.", "ES" to "Jacob vive sus últimos años en Egipto. Adopta y bendice a los hijos de José, Efraín y Manasés, y profetiza sobre el destino de sus doce hijos. Jacob muere y es enterrado en Hebrón; fallece José.", "RU" to "Яаков живет последние годы в Египте. Он благословляет сыновей Иосифа, Эфраима и Менаше, и дает пророческие благословения своим 12 сыновьям. Яаков умирает и погребен в Хевроне; смерть Иосифа.", "PT" to "Jacó vive seus últimos anos no Egito. Adota e abençoa os filhos de José, Efraim e Manassés, e profetiza o futuro das doze tribos. Morte de Jacó e subsequente morte de José, fechando o livro do Gênesis.")
        ),
        "shemot" to ParashaDetails(
            title = mapOf("FR" to "Shemot (Noms)", "EN" to "Shemot (Names)", "HE" to "שמות", "ES" to "Shemot (Nombres)", "RU" to "Шемот (Имена)", "PT" to "Shemot (Nomes)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Les enfants d'Israël se multiplient et sont réduits en esclavage par un nouveau Pharaon. Moïse est sauvé des eaux. Dieu lui apparaît au Buisson Ardent et l'envoie délivrer Son peuple avec son frère Aaron.", "EN" to "The Israelites multiply in Egypt and are enslaved by a new Pharaoh. Moses is rescued from the Nile. God speaks to Moses from a Burning Bush, sending him and Aaron to demand Israel's release from Pharaoh.", "HE" to "בני ישראל מתרבים במצרים ומשועבדים בפרך על ידי פרעה חדש. משה ניצל מהיאור. ה' נגלה אליו בסנה הבוער ושולח אותו ואת אהרן לגאול את עם ישראל.", "ES" to "Los israelitas se multiplican y un nuevo faraón los esclaviza. Moisés es salvado de las aguas del Nilo. Dios se le revela en la Zarza Ardiente y lo envía junto con Aarón para liberar al pueblo de la opresión.", "RU" to "Сыны Израиля множатся и попадают под жестокий гнет нового Фараона. Младенец Моше спасен из Нила. Б-г открывается ему в Неопалимой купине и направляет его избавить народ от рабства.", "PT" to "Os filhos de Israel multiplicam-se e são escravizados por um novo Faraó. Moisés é salvo das águas. Deus revela-Se a ele na Sarça Ardente e o envia para libertar o povo, junto com Arão.")
        ),
        "vaera" to ParashaDetails(
            title = mapOf("FR" to "Vaera (Et je suis apparu)", "EN" to "Vaera (And I appeared)", "HE" to "וארא", "ES" to "Vaerá (Y aparecí)", "RU" to "Вайера (И явился я)", "PT" to "Vaera (E apareci)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Dieu réaffirme Son Alliance avec les Patriarches. Pharaon refuse de libérer les hébreux. Dieu frappe l'Égypte avec les sept premières plaies : le sang, les grenouilles, les poux, les bêtes sauvages, la peste, les ulcères et la grêle.", "EN" to "God promises redemption based on His Covenant. When Pharaoh stubbornly refuses to free the Hebrews, God strikes Egypt with the first seven plagues: Blood, Frogs, Lice, Wild Beasts, Pestilence, Boils, and Hail.", "HE" to "ה' מבטיח את הגאולה ומזכיר את הברית. פרעה מקשה את לבו ומסרב לשלח את העם. ה' מכה את מצרים בשבע המכות הראשונות: דם, צפרדע, כינים, ערוב, דבר, שחין וברד.", "ES" to "Dios reafirma su Pacto. Ante la obstinación de Faraón, Dios envía las primeras siete plagas sobre Egipto: sangre, ranas, piojos, animales salvajes, peste animal, sarna y granizo ardiente.", "RU" to "Б-г подтверждает Свой Союз. Фараон упорствует. Б-г обрушивает на Египет первые семь казней: кровь, жаб, вшей, диких зверей, мор скота, язвы и град.", "PT" to "Deus reafirma a Aliança. Diante da recusa do Faraó, Deus envia as primeiras sete pragas sobre o Egito: sangue, rãs, piolhos, animais selvagens, peste nos animais, sarna e saraiva.")
        ),
        "bo" to ParashaDetails(
            title = mapOf("FR" to "Bo (Viens)", "EN" to "Bo (Come)", "HE" to "בא", "ES" to "Bo (Ven)", "RU" to "Бо (Иди)", "PT" to "Bo (Vem)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Les trois dernières plaies s'abattent : les sauterelles, les ténèbres, et la mort des premiers-nés. Institution de la Pâque (Pessah). Les enfants d'Israël quittent enfin l'Égypte en hâte, emportant du pain azyme (Massa).", "EN" to "Egypt is struck by the final three plagues: Locusts, Darkness, and Death of the Firstborn. God institutes the Passover sacrifice and the Feast of Matzot. The Israelites finally leave Egypt in great haste.", "HE" to "שלוש המכות האחרונות ניחתות על מצרים: ארבה, חושך ומכת בכורות. מצוות קורבן פסח ואכילת מצה. בני ישראל יוצאים ממצרים בחיפזון לקראת הגאולה.", "ES" to "Se desatan las últimas tres plagas: langostas, tinieblas y la muerte de los primogénitos. Se instituye el sacrificio de Pésaj y el precepto de comer Matzá. Los israelitas finalmente marchan de Egipto de prisa.", "RU" to "Египет поражают последние три казни: саранча, тьма и смерть первенцев. Установление праздника Песах и заповеди о маце. Евреи в спешке покидают Египет.", "PT" to "As três últimas pragas acontecem: gafanhotos, trevas e morte dos primogênitos. Instituição do sacrifício de Pessach e do pão ázimo. Os israelitas finalmente partem do Egito apressadamente.")
        ),
        "beshalach" to ParashaDetails(
            title = mapOf("FR" to "Beshalach (Quand il laissa partir)", "EN" to "Beshalach (When he let go)", "HE" to "בשלח", "ES" to "Beshalaj (Cuando dejó ir)", "RU" to "Бешалах (Когда отпустил)", "PT" to "Beshalach (Quando deixou ir)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Pharaon poursuit les hébreux. Dieu ouvre miraculeusement la mer Rouge pour les laisser passer, puis engloutit les égyptiens. Chant de la mer (Shirat HaYam). Début de la Manne céleste. Attaque d'Amalek.", "EN" to "Pharaoh pursues the fleeing Israelites. God splits the Red Sea, allowing Israel to cross safely while engulfing the Egyptian army. Moses leads the Song of the Sea. God provides Manna; Amalek attacks.", "HE" to "פרעה רודף אחרי בני ישראל. ה' בוקע את ים סוף, ישראל עוברים ביבשה והמצרים טובעים. שירת הים. ירידת המן במדבר ומלחמת עמלק.", "ES" to "El faraón persigue a los hebreos. Dios parte las aguas del Mar Rojo para el cruce a salvo de Israel y luego ahoga al ejército egipcio. Canto del Mar. Comienza a caer el Maná. Victoria contra Amalec.", "RU" to "Фараон преследует евреев. Б-г разделяет Красное море, пропуская Израиль и затапливая египетское войско. Песнь на море (Шират а-Ям). Начало дарования Манны. Битва с Амалеком.", "PT" to "Faraó persegue os hebreus. Deus abre o Mar Vermelho para a travessia segura de Israel e submerge o exército egípcio. Canto do Mar. Início do envio do Maná no deserto. Batalha contra Amaleque.")
        ),
        "yitro" to ParashaDetails(
            title = mapOf("FR" to "Yitro (Jethro)", "EN" to "Yitro (Jethro)", "HE" to "יתרו", "ES" to "Yitró (Jetró)", "RU" to "Итро (Иофор)", "PT" to "Yitro (Jetro)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Jethro, beau-père de Moïse, le rejoint et lui conseille d'établir un système de juges. Révélation divine historique au mont Sinaï : Dieu prononce les Dix Commandements devant le peuple d'Israël rassemblé.", "EN" to "Moses' father-in-law, Jethro, advises him to establish a judicial system. The Israelites gather at the base of Mount Sinai, where God reveals Himself and proclaims the Ten Commandments.", "HE" to "יתרו, חותן משה, מגיע למדבר ומציע להקים מערכת שיפוטית. מעמד הר סיני ההיסטורי: ה' מתגלה ומשמיע את עשרת הדיברות לכל עם ישראל.", "ES" to "Jetró, suegro de Moisés, llega al desierto y sugiere delegar la justicia en tribunales menores. Revelación histórica en el Monte Sinaí: Dios proclama los Diez Mandamientos ante todo Israel.", "RU" to "Тесть Моше, Итро, приходит в лагерь и советует назначить судей для народа. Историческое Откровение у горы Синай: Б-г провозглашает Десять Заповедей перед лицом всего народа.", "PT" to "Jetro, sogro de Moisés, chega e aconselha a estruturação de um sistema judicial de apoio. O evento monumental no Monte Sinai: Deus proclama os Dez Mandamentos para todo Israel.")
        ),
        "mishpatim" to ParashaDetails(
            title = mapOf("FR" to "Mishpatim (Ordonnances)", "EN" to "Mishpatim (Laws)", "HE" to "משפטים", "ES" to "Mishpatim (Leyes)", "RU" to "Мишпатим (Законы)", "PT" to "Mishpatim (Leis)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Ensemble de lois civiles, morales et criminelles (esclaves, dommages, vols, veuves, prêts, fêtes). Le peuple s'engage envers l'Alliance avec les mots célèbres : \"Naassé VéNishma\" (Nous ferons et nous écouterons).", "EN" to "A comprehensive series of civil, social, and moral laws regarding servants, personal injury, property, charity, and festivals. Israel accepts the Covenant, declaring: 'We will do and we will obey.'", "HE" to "מגוון חוקים ומשפטים סוציאליים ופליליים (עבדים, נזיקין, הלוואות, שומרים, חגים). העם כורת את הברית ומצהיר את האמירה המפורסמת: 'נעשה ונשמע'.", "ES" to "Detallado conjunto de leyes civiles, penales y éticas sobre siervos, daños, préstamos y festividades. El pueblo sella el pacto declarando unánime: 'Haremos y escucharemos' (Naasé VeNishmá).", "RU" to "Свод законов, касающихся гражданского, уголовного права и социальной справедливости. Народ подтверждает вступление в Союз, провозглашая: «Будем исполнять и слушать» (Наасе ве-нишма).", "PT" to "Conjunto detalhado de preceitos civis, morais e criminais (servidão, indenizações, empréstimos, justiça social). Israel aceita solenemente a Aliança exclamando: 'Faremos e ouviremos'.")
        ),
        "terumah" to ParashaDetails(
            title = mapOf("FR" to "Terumah (Offrande)", "EN" to "Terumah (Offering)", "HE" to "תרומה", "ES" to "Terumá (Ofrenda)", "RU" to "Трума (Пожертвование)", "PT" to "Terumah (Oferta)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Dieu ordonne aux hébreux d'apporter des offrandes pour construire le Tabernacle (Mishkan) afin de résider parmi eux. Instructions de fabrication pour l'Arche d'Alliance, la Table, le Chandelier (Menorah) et l'Autel.", "EN" to "God commands the Israelites to bring voluntary offerings to construct the Tabernacle (Mishkan) so He may dwell among them. Instructions are given for the Ark, the Table, the Menorah, and the Altar.", "HE" to "ה' מצווה על העם להביא תרומה לבניית המשכן כדי שיוכל לשכון בתוכם. פירוט הנחיות לבניית ארון הברית, השולחן, המנורה, המזבח ויריעות המשכן.", "ES" to "Dios ordena recolectar ofrendas voluntarias para la construcción del Tabernáculo (Mishkán) para residir en medio de ellos. Planos detallados para el Arca del Pacto, la Mesa, la Menorá y el Altar.", "RU" to "Б-г велит собрать добровольные дары для постройки Переносного Храма (Мишкана). Даются подробные указания по созданию Ковчега Завета, Стола, Золотого Светильника (Меноры) и Жертвенника.", "PT" to "Deus solicita contribuições voluntárias para erguer o Tabernáculo (Mishkan) para habitar no meio deles. Instruções para modelar a Arca, a Mesa, o Candelabro (Menorá) e o Altar de sacrifícios.")
        ),
        "tetzaveh" to ParashaDetails(
            title = mapOf("FR" to "Tetzaveh (Tu ordonneras)", "EN" to "Tetzaveh (You shall command)", "HE" to "תצוה", "ES" to "Tetzavé (Mandarás)", "RU" to "Тецаве (Повели)", "PT" to "Tetzaveh (Ordenarás)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Instructions pour l'huile pure de la Menorah. Dieu définit les vêtements sacrés des Cohanim (Prêtres) : le Pectoral (Hoshen) contenant l'Ourim et Toumim, l'Éphod, la Tunique et la tiare. Rituel d'initiation d'Aaron et de ses fils.", "EN" to "Instructions are given for the pure olive oil of the Menorah. God details the sacred vestments of the Priests (Cohanim), including the Breastplate (Hoshen), Ephod, Robe, and Crown. Consecration rites of Aaron.", "HE" to "ציווי על הדלקת שמן זית זך למנורה. פירוט בגדי הכהונה הקדושים (חושן, אפוד, מעיל, ציץ וכדומה) לאהרן ובניו, וסדר חנוכת המזבח והכהנים לעבודה.", "ES" to "Instrucciones sobre el aceite puro de oliva para la Menorá. Diseño de las vestiduras sagradas de los Sacerdotes (Cohanim): el Pectoral con los Urim y Tumim, el Éfod y la túnica. Consagración de Aarón.", "RU" to "Инструкции по приготовлению чистого оливкового масла для Меноры. Подробное описание священных одежд Коэнов (Жрецов): Наперсника (Хошен), Эфода, Ризы. Обряд посвящения Аарона и его сыновей.", "PT" to "Preceitos para purificar o azeite da Menorá. Detalhes das vestes sagradas dos Sacerdotes (Cohanim), como o Peitoral (Hoshen), o Éfode e a mitra. Cerimônia de investidura e sagração de Arão.")
        ),
        "kitisa" to ParashaDetails(
            title = mapOf("FR" to "Ki Tisa (Quand tu compteras)", "EN" to "Ki Tisa (When you elevate)", "HE" to "כי תשא", "ES" to "Ki Tisá (Cuando cuentes)", "RU" to "Ки Тиса (Когда будешь вести счет)", "PT" to "Ki Tisa (Quando levantares)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Le demi-sicle pour le recensement. Moïse tardant à descendre, le peuple commet le péché du Veau d'Or. Moïse brise les Tables de la Loi, intercède pour sauver le peuple, puis reçoit les Secondes Tables.", "EN" to "The half-shekel census. Believing Moses is lost, the people build and worship the Golden Calf. Moses shatters the Tablets, pleads for mercy, and returns with a second set of Tablets, his face radiant.", "HE" to "מחצית השקל לפדיון נפשות. חטא העגל הנורא בעקבות עיכוב רדתו של משה. משה משבר את לוחות הברית, מתפלל ומכפר על העם, ומקבל את הלוחות השניים.", "ES" to "El censo mediante el medio siclo. Ante la aparente tardanza de Moisés, el pueblo peca construyendo el Becerro de Oro. Moisés rompe las Tablas, intercede ante Dios y desciende con el segundo juego de Tablas.", "RU" to "Перепись через приношение половины шекеля. Пока Моше на горе, народ создает Золотого Тельца. Моше разбивает Скрижали Завета, молит о прощении народа и приносит Вторые Скрижали.", "PT" to "Censo através do meio siclo. Diante do atraso de Moisés, o povo comete o grave pecado do Bezerro de Ouro. Moisés quebra as Tábuas, intercede para obter o perdão divino e recebe as Segundas Tábuas.")
        ),
        "vayakhel" to ParashaDetails(
            title = mapOf("FR" to "Vayakhel (Et il assembla)", "EN" to "Vayakhel (And he assembled)", "HE" to "ויקהל", "ES" to "Vayakhel (Y convocó)", "RU" to "Вайякгель (И собрал)", "PT" to "Vayakhel (E reuniu)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Moïse rassemble l'assemblée d'Israël pour rappeler le repos sacré du Shabbat. Les artisans inspirés, conduits par Betsalel, collectent les généreux dons du peuple et entament la fabrication du Tabernacle.", "EN" to "Moses gathers Israel, emphasizing Shabbat observance. He calls upon craftsmen, led by Bezalel, to build the Tabernacle. The people bring so many voluntary contributions that Moses orders them to stop.", "HE" to "משה מקהיל את העם ומזהיר שוב על קדושת השבת. קריאה לבניית המשכן בראשות בצלאל ואהליאב. תרומת העם כה רבה עד שמשה מורה להפסיק להביא נדבות.", "ES" to "Moisés reúne a la congregación para recordar la santidad del Shabat. Convoca a los artesanos bajo el liderazgo de Betsalel para iniciar la edificación del Tabernáculo con las abundantes ofrendas.", "RU" to "Моше собирает народ и напоминает о святости Шаббата. Мастера под началом Бецалеля приступают к созданию деталей Храма на основе обильных добровольных приношений общины.", "PT" to "Moisés reúne a assembleia de Israel reiterando a guarda do Shabat. Sob o comando de Betsalel, artesãos utilizam as abundantes ofertas doadas pelo povo para iniciar a montagem do Tabernáculo.")
        ),
        "pekudei" to ParashaDetails(
            title = mapOf("FR" to "Pekudei (Comptes)", "EN" to "Pekudei (Accounts)", "HE" to "פקודי", "ES" to "Pekudé (Cuentas)", "RU" to "Пекудей (Подсчеты)", "PT" to "Pekudei (Contas)"),
            book = mapOf("FR" to "Exode", "EN" to "Exodus", "HE" to "שמות", "ES" to "Éxodo", "RU" to "Исход", "PT" to "Êxodo"),
            summary = mapOf("FR" to "Inventaire précis des métaux et matériaux précieux utilisés pour le Tabernacle. Les vêtements sacerdotaux sont achevés. Moïse érige le sanctuaire le premier jour de Nissan; la nuée divine remplit le lieu.", "EN" to "An accounting is presented of all materials used for the Tabernacle. Sacerdotal garments are completed. Moses inspects, approves, and erects the Tabernacle; God's glory fills the Sanctuary.", "HE" to "פירוט מדויק ודין וחשבון על כל החומרים ששימשו להקמת המשכן ובגדי הכהונה. משה מקים את המשכן בראשון לניסן, וענן כבוד ה' שוכן עליו וממלא את המשכן.", "ES" to "Meticuloso inventario de los metales y materiales del Tabernáculo. Finalización de las vestiduras de Aarón. Moisés ensambla el santuario el primer día de Nisán; la gloria divina colma el recinto.", "RU" to "Подробный отчет обо всех материалах и средствах, потраченных на Мишкан. Завершение шитья священных одежд. Моше воздвигает Святилище в первый день Нисана; Слава Б-жья наполняет Храм.", "PT" to "Apresentação do balanço exato das doações e materiais empregados no Tabernáculo. Moisés ergue oficialmente a estrutura sagrada no primeiro dia de Nissan, e a nuvem divina preenche o local.")
        ),
        "vayikra" to ParashaDetails(
            title = mapOf("FR" to "Vayikra (Et il appela)", "EN" to "Vayikra (And He called)", "HE" to "ויקרא", "ES" to "Vayikrá (Y llamó)", "RU" to "Вайикра (И воззвал)", "PT" to "Vayikra (E chamou)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Dieu appelle Moïse depuis le Tabernacle pour lui transmettre les lois des sacrifices (Korbanot) : holocauste, offrande de farine, sacrifice de paix, sacrifices d'expiation pour fautes involontaires.", "EN" to "God calls to Moses from the Tabernacle to introduce the sacrificial laws (Korbanot). These include voluntary offerings (burnt, meal, peace offerings) and mandatory expiation offerings for sins.", "HE" to "ה' קורא למשה מתוך אוהל מועד ומלמד את הלכות הקורבנות השונות (עולה, מנחה, שלמים, חטאת ואשם) המובאים על ידי יחידים או הציבור כפרה והתקרבות.", "ES" to "Dios llama a Moisés desde el Tabernáculo para instruir sobre las leyes de los sacrificios (Korbanot): ofrendas de ascensión, de harina, de paz, y las ofrendas para expiar pecados involuntarios.", "RU" to "Б-г взывает к Моше из Мишкана и излагает законы о жертвоприношениях (Корбанот): всесожжения, мирных дарах, искупительных жертвах за неумышленные грехи.", "PT" to "Deus chama Moisés de dentro do Tabernáculo para enunciar as leis dos sacrifícios (Korbanot): holocaustos, ofertas de manjares, sacrifícios de paz e de expiação por faltas involuntárias.")
        ),
        "tzav" to ParashaDetails(
            title = mapOf("FR" to "Tzav (Ordonne)", "EN" to "Tzav (Command)", "HE" to "צו", "ES" to "Tzav (Ordena)", "RU" to "Цав (Прикажи)", "PT" to "Tzav (Ordena)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Dieu commande à Aaron et ses fils leurs devoirs spécifiques liés à l'autel : maintenir le feu allumé en permanence, consumer les graisses, et manger les parties sacrées. Cérémonie d'investiture de sept jours.", "EN" to "God commands Aaron and the priests regarding their sacrificial duties: keeping the altar fire burning continuously, removing ashes, and consuming portions. Aaron and his sons are consecrated.", "HE" to "הנחיות ישירות לאהרן ובניו הכהנים לגבי עבודת המזבח: אש תמיד, תרומת הדשן, אכילת חלקי הקורבנות שניתנו להם. טקס שבעת ימי המילואים לחנוכת הכהנים.", "ES" to "Dios manda a Aarón y a sus hijos sus tareas sacerdotes específicas: mantener el fuego del altar ardiendo de forma continua, el retiro de cenizas, y el consumo de ofrendas. Rito de consagración.", "RU" to "Б-г велит Аарону и коэнам строго блюсти правила служения на жертвеннике: вечный огонь, удаление пепла, употребление священных частей. Обряд помазания священников.", "PT" to "Deus ordena a Arão e seus filhos sobre seus deveres rituais junto ao altar: manter o fogo sagrado aceso perpetuamente e o consumo de porções devidas. Sagração dos sacerdotes.")
        ),
        "shemini" to ParashaDetails(
            title = mapOf("FR" to "Shemini (Huitième)", "EN" to "Shemini (Eighth)", "HE" to "שמיני", "ES" to "Sheminí (Octavo)", "RU" to "Шмини (Восьмой)", "PT" to "Shemini (Oitavo)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Le huitième jour de l'inauguration, la présence divine se manifeste. Drame de la mort de Nadav et Avihou, fils d'Aaron, consumés par un feu étranger. Présentation des règles alimentaires de la Cacherout (animaux permis et interdits).", "EN" to "On the eighth day of consecration, God's presence appears. Aaron's sons, Nadab and Abihu, offer 'strange fire' and die before God. God defines the dietary laws of Kashrut (kosher vs. non-kosher).", "HE" to "ביום השמיני לחנוכת המשכן שוכן כבוד ה'. נדב ואביהו בני אהרן מקריבים אש זרה ומתים במשכן. פירוט חוקי הכשרות במאכלים: חיות, דגים ועופות טהורים וטמאים.", "ES" to "En el octavo día de consagración, desciende la presencia divina. Nadab y Abihú, hijos de Aarón, ofrecen un fuego extraño y mueren devorados por una llama celestial. Leyes dietéticas de Cashrut.", "RU" to "На восьмой день освящения Храма Слава Б-жья является общине. Сыновья Аарона, Надав и Авигу, приносят «чуждый огонь» и погибают. Даются законы Кашрута о чистых и нечистых животных.", "PT" to "No oitavo dia de consagração, a Presença Divina manifesta-se. Morte trágica de Nadabe e Abiú, filhos de Arão, consumidos ao oferecerem 'fogo estranho'. Leis alimentares da Casherut.")
        ),
        "tazria" to ParashaDetails(
            title = mapOf("FR" to "Tazria (Elle concevra)", "EN" to "Tazria (She conceives)", "HE" to "תזריע", "ES" to "Tazría (Concebirá)", "RU" to "Тазриа (Зачнет)", "PT" to "Tazria (Conceberá)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Lois de pureté rituelle après l'accouchement. Diagnostic spirituel de l'affection cutanée appelée Tzaraat (traduit par lèpre, causée par la médisance Lashon Hara). Le Cohen examine l'impureté et prescrit la quarantaine.", "EN" to "Laws of ritual purification following childbirth. Detailed guidelines for diagnosing Tzaraat (a spiritual skin affliction, often translated as leprosy, associated with slander). The priest decides isolation.", "HE" to "דיני טומאה וטהרה של יולדת. הלכות אבחון נגעי הצרעת (מחלה רוחנית הבאה על עוון לשון הרע) בעור האדם ובבגדיו, וסמכות הכהן להכריז על טומאה או הסגר.", "ES" to "Leyes de purificación ritual tras el parto. Normas para diagnosticar la Tzaraat (afección espiritual de la piel, causada habitualmente por difamación). El sacerdote determina el confinamiento.", "RU" to "Законы очищения женщины после родов. Правила диагностики Цараат (духовного поражения кожи, связанного со злословием Лашон а-Ра). Определение коэном признаков скверны.", "PT" to "Lois de pureza após o parto. Critérios para diagnosticar a Tzaraat (aflição espiritual na pele associada à maledicência ou Lashon Hará). O sacerdote dita o período de quarentena.")
        ),
        "metzora" to ParashaDetails(
            title = mapOf("FR" to "Metzora (Lépreux)", "EN" to "Metzora (Leper)", "HE" to "מצורע", "ES" to "Metzorá (Leproso)", "RU" to "Мецора (Прокаженный)", "PT" to "Metzora (Leproso)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Rituel de purification du lépreux guéri impliquant deux oiseaux, de l'eau vive et du cèdre. Phénomène de lèpre sur les pierres des habitations. Lois d'impuretés corporelles et rituels d'ablutions au Mikvé.", "EN" to "The elaborate purification ritual for a healed Metzora involving two birds, cedarwood, and spring water. Tzaraat on residential stone walls. Laws of bodily emissions and the purification baths (Mikveh).", "HE" to "סדר טהרת המצורע שהתרפא באמצעות ציפורים, מים חיים ועץ ארז. נגעי צרעת בבתי מגורים ודיניהם. הלכות טומאת הגוף בשל הפרשות שונות וחובת הטבילה במקווה.", "ES" to "Ritual para purificar al Metzora curado empleando aves, madera de cedro e hisopo. Tzaraat en paredes de casas. Leyes de impurezas debidas a flujos corporales y la inmersión en el Mikvé.", "RU" to "Сложный обряд очищения исцелившегося от Цараат с помощью птиц, кедра и живой воды. Поражение плесенью стен домов. Законы очищения тела через погружение в Микве.", "PT" to "Procedimento de purificação do Metzora curado com duas aves, madeira de cedro e água corrente. Tsaraat nas paredes de pedra das casas. Leis de impurezas físicas e banhos de imersão (Micvê).")
        ),
        "achareimot" to ParashaDetails(
            title = mapOf("FR" to "Acharei Mot (Après la mort)", "EN" to "Acharei Mot (After the death)", "HE" to "אחרי מות", "ES" to "Ajarei Mot (Después de la muerte)", "RU" to "Ахарей Мот (После смерти)", "PT" to "Acharei Mot (Depois da morte)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Conséquence du décès des fils d'Aaron. Dieu prescrit le service solennel de Yom Kippour (Grand Pardon) mené par le Grand Prêtre, incluant le bouc émissaire pour Azazel. Interdiction de consommer le sang et interdiction d'unions incestueuses.", "EN" to "Instruction following the death of Aaron's sons. God details the High Priest's service for Yom Kippur, including the scapegoat sent to Azazel. Prohibition against eating blood and strictly forbidden unions.", "HE" to "הנחיות קודש בעקבות מות בני אהרן. תיאור עבודת הכהן הגדול ביום הכיפורים בקודש הקודשים, שילוח השעיר לעזאזל, איסור חמור על אכילת דם ודיני גילוי עריות.", "ES" to "Prescripciones solemnes tras la muerte de los hijos de Aarón. Ceremonias para el Día del Perdón (Yom Kipur), incluyendo el rito del macho cabrío enviado a Azazel. Prohibición de consumir sangre.", "RU" to "Заповеди после гибели сыновей Аарона. Служба Первосвященника в Йом Кипур (День Искупления), обряд отпущения козла для Азазеля. Запрет на употребление крови; законы о запретных связях.", "PT" to "Preceitos instruídos após o falecimento dos filhos de Arão. Serviço sagrado do Sumo Sacerdote no Yom Kipur, destacando o bode expiatório para Azazel. Proibição de ingerir sangue e restrições matrimoniais.")
        ),
        "kedoshim" to ParashaDetails(
            title = mapOf("FR" to "Kedoshim (Saints)", "EN" to "Kedoshim (Holy ones)", "HE" to "קדושים", "ES" to "Kedoshim (Santos)", "RU" to "Кдошим (Святы)", "PT" to "Kedoshim (Santos)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Le code de sainteté : \"Soyez saints, car Je suis saint\". Lois morales et éthiques majeures : respect des parents, justice sociale, charité envers les pauvres, et le principe suprême : \"Tu aimeras ton prochain comme toi-même\".", "EN" to "The Holiness Code: 'You shall be holy, for I, God, am holy.' Social and ethical duties: respecting parents, leaving produce for the poor, honest business, and the golden rule: 'Love your fellow as yourself.'", "HE" to "קוד הקדושה: 'קדושים תהיו כי קדוש אני ה' אלקיכם'. שלל מצוות מוסריות וחברתיות: מורא אב ואם, מתנות עניים, משפט צדק, והכלל הגדול בתורה: 'ואהבת לרעך כמוך'.", "ES" to "El código de santidad: 'Santos seréis, porque Yo soy santo'. Deberes éticos y sociales fundamentales: honra a los padres, caridad a los desvalidos, comercio honesto, y la regla de oro: 'Amarás a tu prójimo como a ti mismo'.", "RU" to "Заповедь святости: «Будьте святы, ибо свят Я, Б-г ваш». Моральные и этические законы: почтение к родителям, забота о бедных, честный суд и золотое правило: «Люби ближнего своего, как самого себя».", "PT" to "Código de Santidade: 'Sereis santos, porque Eu sou santo'. Deveres morais profundos: temor aos pais, auxílio aos carentes, balanças justas, e o mandamento áureo: 'Amarás o teu próximo como a ti mesmo'.")
        ),
        "emor" to ParashaDetails(
            title = mapOf("FR" to "Emor (Dis)", "EN" to "Emor (Say)", "HE" to "אמור", "ES" to "Emor (Di)", "RU" to "Эмор (Скажи)", "PT" to "Emor (Diz)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Règles strictes de pureté pour les Cohanim et intégrité des offrandes. Calendrier complet des fêtes d'Israël : Shabbat, Pessah, Shavouot, Roch Hachana, Yom Kippour et Souccot. Lois du blasphème.", "EN" to "Rules of purity and marriage for the Priests (Cohanim). God lists the annual sacred festivals: Shabbat, Passover, Shavuot, Rosh Hashanah, Yom Kippur, Sukkot, and Shemini Atzeret. The blasphemer's law.", "HE" to "הלכות טהרה ואיסורי נישואין מיוחדים לכהנים. לוח מועדי השנה המקודשים: שבת, פסח, שבועות (ספירת העומר), ראש השנה, יום הכיפורים, חג הסוכות ושמיני עצרת.", "ES" to "Normas de pureza y restricciones para los sacerdotes. Dios detalla el ciclo festivo anual de Israel: Shabat, Pésaj, Shavuot, Rosh Hashaná, Yom Kipur, Sucot y Sheminí Atzeret.", "RU" to "Ограничения в служении и браке для коэнов. Описание календаря годовых праздников: Шаббат, Песах, Шавуот, Рош а-Шана, Йом Кипур, Суккот и Шмини Ацерет. История о богохульнике.", "PT" to "Prescrições rituais e restrições matrimoniais para os Cohanim. Calendário detalhado das festividades de Israel: Shabat, Pessach, Shavuot, Rosh Hashaná, Yom Kipur e Sucot.")
        ),
        "behar" to ParashaDetails(
            title = mapOf("FR" to "Behar (Sur la montagne)", "EN" to "Behar (On the mount)", "HE" to "בהר", "ES" to "Behar (En el monte)", "RU" to "Бехар (На горе)", "PT" to "Behar (No monte)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Lois agricoles et sociales données au mont Sinaï. L'année sabbatique de la terre (Chemitah) tous les sept ans, et le jubilé (Yovel) tous les cinquante ans, marquant l'affranchissement des esclaves et la restitution des terres.", "EN" to "Sabbatical laws commanded at Sinai. Every seventh year, the land rests (Shemitah); every fiftieth year is the Jubilee (Yovel), when debts are forgiven, land returns to original owners, and servants go free.", "HE" to "מצוות שמיטת הקרקעות אחת לשבע שנים, ושנת היובל אחת ל-50 שנה שבה חוזרות הקרקעות לבעליהן המקוריים, עבדים משתחררים וחובות נמחקים.", "ES" to "Leyes agrícolas dadas en el Sinaí. Cada siete años la tierra descansa (Shemitá); cada cincuenta años es el Jubileo (Yovel), donde los siervos son liberados y las tierras restituidas.", "RU" to "Законы о субботнем годе земли (Шмита) раз в семь лет и о Юбилейном годе (Йовель) раз в пятьдесят лет, когда освобождаются рабы и земли возвращаются прежним владельцам.", "PT" to "Lois agrícolas instituídas no Sinai. A cada sete anos a terra descansa (Shemitá); a cada cinquenta anos celebra-se o Jubileu (Yovel), com perdão de dívidas, devolução de terras e libertação de servos.")
        ),
        "bechukotai" to ParashaDetails(
            title = mapOf("FR" to "Bechukotai (Dans mes lois)", "EN" to "Bechukotai (By My decrees)", "HE" to "בחוקותי", "ES" to "Bejukotai (En mis estatutos)", "RU" to "Бехукотай (По законам Моим)", "PT" to "Bechukotai (Nos meus estatutos)"),
            book = mapOf("FR" to "Lévitique", "EN" to "Leviticus", "HE" to "ויקרא", "ES" to "Levítico", "RU" to "Левит", "PT" to "Levítico"),
            summary = mapOf("FR" to "Promesse de paix et de récoltes abondantes si Israël observe les décrets divins. Sévères réprimandes (To'hékha) et avertissements en cas de désobéissance. Lois des engagements et dîmes. Clôture du Lévitique.", "EN" to "God promises material blessings of rain, peace, and abundance if Israel obeys. He warns of intense afflictions (Tochachah) if they violate the Covenant. Laws of vows and tithes. Leviticus is completed.", "HE" to "הבטחות ה' לברכה, שלום ושפע גשמים אם ישמרו מצוותיו. אזהרת התוכחה הנוקבת על פורענויות במקרה של הפרת הברית. דיני ערכים ומעשר בהמה. חזק חזק ונתחזק לספר ויקרא.", "ES" to "Promesas de bendiciones materiales, lluvia y paz si Israel guarda los preceptos. Advertencia severa (Tojajá) de calamidades en caso de desobediencia. Leyes de promesas y diezmos. Final del Levítico.", "RU" to "Обещание дождей, мира и изобилия при верности заповедям. Предупреждение о суровых бедствиях (Тохаха) в случае отступничества. Законы о клятвенных обетах и десятинах. Книга Левит завершена.", "PT" to "Deus promete chuvas a tempo, paz e colheitas fartas se Israel seguir Seus estatutos. Forte advertência de calamidades (Tochachá) em caso de rebeldia. Leis de votos e dízimos. Conclusão do Levítico.")
        ),
        "bamidbar" to ParashaDetails(
            title = mapOf("FR" to "Bamidbar (Dans le désert)", "EN" to "Bamidbar (In the wilderness)", "HE" to "במִדבר", "ES" to "Bamidbar (En el desierto)", "RU" to "Бамидбар (В пустыне)", "PT" to "Bamidbar (No deserto)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Dieu ordonne un recensement complet des hommes aptes au combat dans le désert du Sinaï. Organisation rigoureuse du campement des douze tribus autour du Tabernacle. Rôle et recensement de la tribu de Lévi.", "EN" to "God commands a census of men fit for war in the Sinai desert. Israel's tribes are arranged in a specific formation surrounding the Tabernacle. Duties of the Levites and their individual census.", "HE" to "ה' מצווה על מפקד של הגברים יוצאי הצבא במדבר סיני. חלוקת השבטים למחנות מסביב למשכן. הגדרת תפקידי הלויים הנושאים את כלי המקדש.", "ES" to "Dios ordena un censo de varones aptos para la guerra en el Sinaí. Las doce tribus se organizan en campamentos formando un cuadrado alrededor del Tabernáculo. Censos y deberes de la tribu de Leví.", "RU" to "Б-г велит исчислить мужчин, способных воевать, в Синайской пустыне. Расположение колен четырьмя станами вокруг Скинии. Определение обязанностей и перепись левитов.", "PT" to "Deus ordena o censo dos homens aptos para o exército no deserto do Sinai. Organização estratégica das tribos formando um quadrilátero ao redor do Tabernáculo. Deveres dos Levitas.")
        ),
        "nasso" to ParashaDetails(
            title = mapOf("FR" to "Nasso (Prends la somme)", "EN" to "Nasso (Take a census)", "HE" to "נשא", "ES" to "Nasó (Eleva)", "RU" to "Насо (Подсчитай)", "PT" to "Nasso (Levanta)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Fin du recensement des Lévites. Lois de la femme soupçonnée d'infidélité (Sotah) et vœu d'ascétisme du Nazir. Dieu enseigne la Bénédiction Sacerdotale sacrée aux Cohanim. Offrandes inaugurales des princes des tribus.", "EN" to "Census of Levite families completed. Laws regarding the unfaithful wife (Sotah) and the ascetic vows of the Nazirite. God teaches Aaron the Priestly Blessing. Dedication offerings of the tribal princes.", "HE" to "השלמת מפקד הלויים. הלכות אישה סוטה ודיני נזירות (פרישות מיין ותספורת). ה' מלמד את ברכת כהנים המשולשת לשמירה ושלום. קורבנות חנוכת המזבח של נשיאי השבטים.", "ES" to "Finaliza el censo levita. Leyes sobre la sospecha de infidelidad (Sotá) y los votos de ascetismo del Nazareo. Dios enseña la Bendición Sacerdotal a los Cohanim. Ofrendas de inauguración de los príncipes.", "RU" to "Завершение переписи левитов. Законы о жене, подозреваемой в измене (Сота), и о принятии обета Назорейства. Б-г дает формулу Благословения Коэнов. Дары глав колен на освящение жертвенника.", "PT" to "Conclusão do censo levita. Leis para a mulher suspeita de adultério (Sotá) e para o voto de consagração do Nazireu. Deus dita a Bênção Sacerdotinal para os Cohanim. Ofrendas dos príncipes das tribos.")
        ),
        "beha_alotcha" to ParashaDetails(
            title = mapOf("FR" to "Beha'alotcha (Quand tu feras monter)", "EN" to "Beha'alotcha (When you raise)", "HE" to "בהעלותך", "ES" to "Behaalotjá (Cuando enciendas)", "RU" to "Бехаалотха (Когда будешь зажигать)", "PT" to "Beha'alotcha (Quando acenderes)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Allumage quotidien de la Menorah par Aaron. Deuxième Pâque (Pessah Chéni). Départ ordonné du Sinaï guidé par la nuée et les trompettes d'argent. Murmures du peuple pour la viande. Myriam est frappée de lèpre.", "EN" to "Aaron is commanded to light the Menorah. Pesach Sheni is established. Israel journeys guided by the divine cloud and silver trumpets. Complaints lead to fire and a plague of quail. Miriam is struck with leprosy.", "HE" to "ציווי אהרן על העלאת נרות המנורה. מצוות פסח שני. מסע המחנות לפי הענן ושתי חצוצרות הכסף. תלונות העם על המן והכמיהה לבשר. מרים נענשת בצרעת בעקבות דיבורה על משה.", "ES" to "Aarón recibe el mandato de encender la Menorá. Se crea Pésaj Shení. Israel marcha guiado por la nube divina y trompetas de plata. Quejas del pueblo por comida. Miriam sufre de Tzaraat provisional.", "RU" to "Повеление Аарону о зажигании Меноры. Установление Второго Песаха. Путешествие общины по знаку облака и серебряных труб. Жалобы народа на манну. Мирьям поражена цараат за критику Моше.", "PT" to "Arão é instruído sobre o acendimento da Menorá. Estabelece-se o Segundo Pessach (Pessach Sheni). Israel inicia as jornadas guiado por trombetas de prata e pela nuvem divina. Miriam é afligida por Tsaraat.")
        ),
        "sh_lach" to ParashaDetails(
            title = mapOf("FR" to "Sh'lach (Envoie des hommes)", "EN" to "Shelach (Send forth)", "HE" to "שלח-לך", "ES" to "Shelaj (Envía)", "RU" to "Шлах (Пошли)", "PT" to "Sh'lach (Envia)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Moïse envoie douze explorateurs visiter Canaan. Dix reviennent avec un rapport décourageant, provoquant la panique. Dieu condamne Israël à errer 40 ans dans le désert. Lois de la prémisse de pâte (Hala) et des Franges (Tzitzit).", "EN" to "Moses sends twelve spies to scout Canaan. Ten return with a terrifying report, causing mass panic. God decrees Israel must wander in the wilderness for 40 years. Laws of Challah offering and Tzitzit.", "HE" to "שליחת 12 המרגלים לתור את כנען. עשרה מהם חוזרים עם דיווח מייאש ומסיתים את העם. ה' גוזר 40 שנות נדודים במדבר עד שיימוג דור המדבר. מצוות חלה וציצית בבגדים.", "ES" to "Moisés envía doce exploradores a Canaán. Diez traen un reporte desalentador, desatando la histeria general. Dios condena al pueblo a vagar 40 años por el desierto. Leyes del diezmo de masa (Jalá) y los Tzitzit.", "RU" to "Моше посылает 12 лазутчиков в Ханаан. Десять возвращаются с пугающими вестями, сея панику. Б-г выносит приговор: 40 лет странствий в пустыне. Заповеди об отделении теста (Хала) и о нитях Цицит.", "PT" to "Moisés envia doze espiões para inspecionar Canaã. Dez retornam com relato aterrorizante, causando pânico generalizado. Deus decreta quarenta anos de peregrinação no deserto. Leis da Chalá e dos Tzitzit.")
        ),
        "korach" to ParashaDetails(
            title = mapOf("FR" to "Korach (Coré)", "EN" to "Korach (Korah)", "HE" to "קרח", "ES" to "Kóraj (Coré)", "RU" to "Корах (Корей)", "PT" to "Korach (Coré)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Coré mène une mutinerie contre Moïse et Aaron, contestant leur autorité spirituelle. La terre s'ouvre pour engloutir les meneurs; un feu céleste consume les autres. Le bâton d'Aaron fleurit pour confirmer son choix.", "EN" to "Korah incites a rebellion against Moses and Aaron, contesting the priesthood. The ground miraculously splits, swallowing Korah and his core leaders. Aaron's staff blossoms to confirm his divine selection.", "HE" to "קורח ועדתו מתמרדים נגד מנהיגות משה וכהונת אהרן. האדמה פוצה את פיה ובולעת את ראשי המרד, ואש אוכלת את מקריבי הקטורת. מטה אהרן פורח ומניב שקדים לאות בחירה.", "ES" to "Coré lidera una insurrección cuestionando el liderazgo de Moisés y Aarón. La tierra se abre devorando a los líderes de la rebelión. La vara de Aarón florece milagrosamente confirmando su autoridad sacerdotal.", "RU" to "Корах поднимает бунт против Моше и Аарона, оспаривая священство. Земля разверзается и поглощает мятежников; огонь сжигает остальных. Расцветший посох Аарона подтверждает его избрание.", "PT" to "Coré lidera uma rebelião contestando a liderança de Moisés e o sacerdócio de Arão. A terra abre-se engolindo os rebeldes. O cajado de Arão floresce, produzindo amêndoas para confirmar sua eleição.")
        ),
        "chukat" to ParashaDetails(
            title = mapOf("FR" to "Chukat (Statut)", "EN" to "Chukat (Decree)", "HE" to "חקת", "ES" to "Jukat (Estatuto)", "RU" to "Хукат (Закон)", "PT" to "Chukat (Estatuto)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Rituel mystérieux de purification de la Vache Rousse. Mort de Myriam et d'Aaron. Moïse frappe le rocher au lieu de lui parler pour obtenir de l'eau, et perd le droit d'entrer en Canaan. Fléau des serpents d'airain.", "EN" to "The mysterious purification ritual using the ashes of the Red Heifer. Miriam and Aaron pass away. Moses strikes the rock to get water instead of speaking to it; he is barred from entering Canaan.", "HE" to "הלכות פרה אדומה המטהרת מטומאת מת. פטירת מרים ואהרן. משה מכה בסלע במקום לדבר אליו ונענש שלא ייכנס לארץ. נחש הנחושת המרפא את נשוכי הנחשים במדבר.", "ES" to "El enigmático ritual de purificación con las cenizas de la Vaca Roja. Mueren Miriam y Aarón. Moisés golpea la roca en vez de hablarle para extraer agua, y Dios le prohíbe entrar a Canaán.", "RU" to "Загадочный ритуал очищения пеплом Красной Коровы. Смерть Мирьям и Аарона. Моше бьет по скале вместо того, чтобы сказать ей дать воду, и лишается права войти в Ханаан. Медный змей.", "PT" to "O enigmático preceito da purificação com as cinzas da Novilha Vermelha. Falecimento de Miriam e Arão. Moisés fere a rocha em vez de falar-lhe para brotar água, sendo impedido de entrar na Terra Prometida.")
        ),
        "balak" to ParashaDetails(
            title = mapOf("FR" to "Balak", "EN" to "Balak", "HE" to "בלק", "ES" to "Balak", "RU" to "Балак", "PT" to "Balak"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Balak, roi de Moab, engage le prophète Balaam pour maudire le peuple d'Israël. L'ânesse de Balaam lui parle en chemin. Guidé par Dieu, Balaam finit par prononcer de sublimes bénédictions à la place des malédictions.", "EN" to "Balak, King of Moab, hires the sorcerer Balaam to curse the Israelites. On his journey, Balaam's donkey speaks to him. Controlled by God, Balaam utters poetic blessings for Israel instead of curses.", "HE" to "בלק מלך מואב שוכר את בלעם הקוסם לקלל את עם ישראל. אתונו של בלעם מדברת אליו בדרך. ה' הופך את קללות בלעם לברכות נשגבות ומפורסמות של שבח לישראל.", "ES" to "Balak, rey de Moab, contrata al vidente Balaam para maldecir a Israel. La asna de Balaam le habla en el camino. Dios interviene y Balaam termina pronunciando sublimes bendiciones de amor sobre Israel.", "RU" to "Балак, царь Моава, нанимает прорицателя Билама проклясть израильтян. Говорящая ослица Билама препятствует ему. Б-г обращает проклятия Билама в великие благословения для еврейского народа.", "PT" to "Balaque, rei de Moabe, contrata o mago Balaão para amaldiçoar Israel. A jumenta de Balaão fala com ele no caminho. Sob controle divino, Balaão acaba proferindo belíssimas bênçãos em vez de maldições.")
        ),
        "pinchas" to ParashaDetails(
            title = mapOf("FR" to "Pinchas (Phinées)", "EN" to "Pinchas (Phinehas)", "HE" to "פינחס", "ES" to "Pinjas (Finees)", "RU" to "Пинхас (Финеес)", "PT" to "Pinchas (Fineias)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Phinées reçoit une Alliance de Paix pour son zèle. Nouveau recensement de la génération qui entrera en Canaan. Moïse résout la question de l'héritage des filles de Tselofhad. Josué est désigné comme successeur.", "EN" to "Phinehas is rewarded with a Covenant of Peace for his zeal. A new census of the wilderness generation is conducted. The daughters of Zelophehad secure inheritance rights. Joshua is chosen to succeed Moses.", "HE" to "פינחס מקבל ברית שלום על קנאותו. מפקד נוסף לדור הנכנס לארץ. משפט בנות צלפחד הקובע את דיני ירושת נשים. יהושע נבחר בפומבי להנהיג את העם אחרי משה.", "ES" to "Finees es recompensado con un Pacto de Paz. Nuevo censo de la generación que entrará a la Tierra. Moisés legisla sobre los derechos de herencia de las hijas de Tzelofjad. Josué es consagrado líder.", "RU" to "Пинхас получает Завет Мира за свою ревность по Б-гу. Проводится новая перепись поколения, идущего в Ханаан. Дочери Цлофхада получают право наследования земли. Иисус Навин назначен преемником Моше.", "PT" to "Fineias recebe a Aliança da Paz por seu zelo. Realiza-se um novo censo da geração do deserto. Moisés dita as regras de herança após apelo das filhas de Zelofeade. Josué é consagrado sucessor.")
        ),
        "matot" to ParashaDetails(
            title = mapOf("FR" to "Matot (Tribus)", "EN" to "Matot (Tribes)", "HE" to "מטות", "ES" to "Matot (Tribus)", "RU" to "Матот (Колена)", "PT" to "Matot (Tribos)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Règles strictes régissant l'annulation des vœux et promesses. Guerre défensive contre Madian. Les tribus de Ruben et de Gad demandent à s'installer à l'est du Jourdain, s'engageant à mener l'avant-garde militaire en Canaan.", "EN" to "Laws concerning the annulment of vows. Defensive military campaign against Midian. The tribes of Reuben and Gad request to settle East of the Jordan, promising to spearhead the conquest of Canaan.", "HE" to "הלכות נדרים ושבועות והתרתם. מלחמת מצווה נגד מדין. שבטי ראובן וגד מבקשים להתיישב בעבר הירדן המזרחי ומתחייבים לעבור חלוצים לפני המחנה למלחמה.", "ES" to "Leyes sobre la anulación de promesas y votos. Campaña militar defensiva contra Madián. Las tribus de Rubén y Gad piden asentarse al este del Jordán, comprometiéndose a pelear al frente en Canaán.", "RU" to "Законы об отмене обетов и клятв. Защитная военная кампания против Мидьяна. Колена Реувена и Гада просят у Моше земли к востоку от Иордана, обещая идти первыми в авангарде завоевания.", "PT" to "Preceitos relativos à anulação de votos. Campanha militar contra Midiã. As tribos de Rúben e Gade solicitam terras a leste do Jordão, comprometendo-se a marchar na vanguarda da conquista.")
        ),
        "masei" to ParashaDetails(
            title = mapOf("FR" to "Masei (Étapes)", "EN" to "Masei (Journeys)", "HE" to "מסעי", "ES" to "Masei (Etapas)", "RU" to "Масей (Дороги)", "PT" to "Masei (Estações)"),
            book = mapOf("FR" to "Nombres", "EN" to "Numbers", "HE" to "במדבר", "ES" to "Números", "RU" to "Числа", "PT" to "Números"),
            summary = mapOf("FR" to "Rétrospective des 42 étapes d'Israël à travers le désert. Délimitation des futures frontières de la Terre Sainte. Établissement des villes de refuge pour les homicides involontaires. Clôture des Nombres.", "EN" to "A review of the 42 journeys of Israel through the wilderness. God delineates the boundaries of the Promised Land. Setting aside cities of refuge for accidental killers. Numbers is completed.", "HE" to "פירוט 42 המסעות של עם ישראל במדבר מצרים ועד הירדן. הגדרת גבולות הארץ המובטחת וירושתה. הפרשת ערי מקלט להגנת רוצח בשוגג. חזק חזק ונתחזק לספר במדבר.", "ES" to "Resumen de las 42 jornadas de Israel por el desierto. Definición de las fronteras de la Tierra Prometida. Designación de ciudades de refugio para homicidas involuntarios. Conclusión de Números.", "RU" to "Обзор всех 42 переходов Израиля по пустыне. Очертание будущих границ Земли Обетованной. Создание городов-убежищ для совершивших непреднамеренное убийство. Книга Чисел завершена.", "PT" to "Retrospectiva das 42 estações e jornadas de Israel no deserto. Delimitação das futuras fronteiras da Terra Prometida. Estabelece-se as cidades de refúgio para homicidas acidentais. Conclusão de Números.")
        ),
        "devarim" to ParashaDetails(
            title = mapOf("FR" to "Devarim (Paroles)", "EN" to "Devarim (Words)", "HE" to "דברים", "ES" to "Devarim (Palabras)", "RU" to "Дварим (Слова)", "PT" to "Devarim (Palavras)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse commence son long discours d'adieu dans les plaines de Moab. Il récapitule les miracles de l'Exode, l'épisode tragique des explorateurs et les victoires militaires, rappelant la loyauté divine envers l'Alliance.", "EN" to "Moses begins his final discourse to Israel on the Moab plains. He reviews the 40-year journey, the tragedy of the spies, and recent military victories, emphasizing God's loyalty and guidance.", "HE" to "משה מתחיל את נאום הפרידה הגדול שלו בערבות מואב. הוא סוקר את אירועי 40 השנים, חטא המרגלים, הנדודים והניצחונות, ומטיף לעם לשמור אמונים לתורה.", "ES" to "Moisés inicia su extenso discurso de despedida en las llanuras de Moab. Repasa la travesía de 40 años, el pecado de los espías y las victorias recientes, exhortando al pueblo a guardar la fe.", "RU" to "Моше начинает прощальное обращение к Израилю в степях Моава. Он воссоздает историю странствий, грех лазутчиков, недавние победы и призывает народ хранить верность Завету.", "PT" to "Moisés inicia seu discurso de despedida nas planícies de Moabe. Relembra a peregrinação de quarenta anos, o erro dos espiões e as vitórias militares, exortando Israel à fidelidade ao pacto divino.")
        ),
        "va_etchanan" to ParashaDetails(
            title = mapOf("FR" to "Va'etchanan (Et je suppliais)", "EN" to "Va'etchanan (And I pleaded)", "HE" to "ואתחנן", "ES" to "Vaetjanán (Y supliqué)", "RU" to "Ваэтханан (И умолял я)", "PT" to "Va'etchanan (E supliquei)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse supplie Dieu de le laisser entrer en Canaan, mais essuie un refus. Il exhorte le peuple à la fidélité. Répétition des Dix Commandements et proclamation du Shema Israël, déclaration de foi universelle.", "EN" to "Moses pleads to cross the Jordan, but God refuses. He exhorts Israel to remain faithful to the Torah. Moses repeats the Ten Commandments and proclaims the Shema Yisrael, the central declaration of faith.", "HE" to "משה מתחנן לה' שיתיר לו להיכנס לארץ אך נענה בשלילה. הוא מזהיר את העם מפני עבודה זרה, חוזר על עשרת הדיברות, ונושא את קריאת 'שמע ישראל' המצהירה על ייחוד ה'.", "ES" to "Moisés suplica a Dios cruzar el Jordán, pero es rechazado. Exhorta a Israel a no caer en la idolatría. Moisés repite los Diez Mandamientos y proclama el Shemá Israel, pilar de la fe judía.", "RU" to "Моше молит Б-га впустить его в Ханаан, но получает отказ. Он призывает народ строго соблюдать Тору. Повторение Десяти Заповедей; провозглашение молитвы «Шма Исраэль».", "PT" to "Moisés suplica para cruzar o Jordão, mas Deus não consente. Ele exorta Israel a manter a integridade espiritual. Moisés repete os Dez Mandamentos e proclama o Shemá Israel.")
        ),
        "eikev" to ParashaDetails(
            title = mapOf("FR" to "Eikev (En conséquence)", "EN" to "Eikev (Because)", "HE" to "עקב", "ES" to "Ékev (A consecuencia)", "RU" to "Экев (Вследствие)", "PT" to "Eikev (Como consequência)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse promet prospérité et victoires si Israël garde les lois. Il rappelle les péchés passés pour enseigner l'humilité. Description des sept espèces agricoles de Canaan. Deuxième paragraphe du Shema.", "EN" to "Moses promises rain, food, and victory if Israel keeps the commandments. He reviews past rebellions to teach humility. Description of the seven species of Canaan. The second paragraph of the Shema.", "HE" to "משה מבטיח שפע, בריאות וניצחון בזכות שמירת המצוות. הוא מזכיר את חטאי העבר כדי לחנך לענווה. שבח ארץ ישראל ושבעת המינים. הפרשייה השנייה של קריאת שמע.", "ES" to "Moisés promete lluvias, cosechas y triunfos militares si Israel cumple las leyes. Recuerda las rebeldías del desierto para infundir humildad. Alabanza de las siete especies de Canaán. Segundo párrafo del Shemá.", "RU" to "Моше обещает благополучие и победы при верности законам. Он напоминает о грехах в пустыне для воспитания скромности. Описание семи плодов Ханаана. Второй абзац молитвы «Шма».", "PT" to "Moisés promete fartura, chuvas e vitórias se Israel obedecer aos preceitos. Recorda transgressões passadas para semear humildade. Descrição das sete espécies da Terra e o segundo parágrafo do Shemá.")
        ),
        "re_eh" to ParashaDetails(
            title = mapOf("FR" to "Re'eh (Vois)", "EN" to "Re'eh (See)", "HE" to "ראה", "ES" to "Reé (Mira)", "RU" to "Рээ (Смотри)", "PT" to "Re'eh (Vê)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse place le peuple devant le choix de la bénédiction ou de la malédiction. Centralisation du culte au Temple de Jérusalem. Interdiction de l'idolâtrie. Répétition des règles de Cacherout et des fêtes de pèlerinage.", "EN" to "Moses presents the choice between a blessing and a curse. Instructions to establish a central Temple. Warning against false prophets and idolatry. Laws of Kashrut are repeated; laws of the Pilgrim Festivals.", "HE" to "משה מציב בפני העם את הברירה: ברכה או קללה. ציווי על ריכוז עבודת המקדש במקום שיבחר ה'. אזהרות חמורות על עבודה זרה ונביאי שקר. חזרה על חוקי כשרות ומצוות שלוש הרגלים.", "ES" to "Moisés plantea la elección entre la bendición y la maldición. Mandato de centralizar el culto en el sitio elegido por Dios. Advertencias contra falsos profetas. Repetición de las leyes de Cashrut y festividades.", "RU" to "Моше предлагает выбор между благословением и проклятием. Закон о едином Храме. Предупреждение о лжепророках и идолопоклонстве. Повторение диетарных законов и правил паломнических праздников.", "PT" to "Moisés apresenta a escolha entre a bênção e a maldição. Mandato para centralizar o culto sacrificial na futura Casa de Deus. Alerta contra falsos profetas. Leis de Casherut e as três festas de peregrinação.")
        ),
        "shoftim" to ParashaDetails(
            title = mapOf("FR" to "Shoftim (Juges)", "EN" to "Shoftim (Judges)", "HE" to "שופטים", "ES" to "Shoftim (Jueces)", "RU" to "Шофтим (Судьи)", "PT" to "Shoftim (Juízes)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Établissement de tribunaux justes et intègres : \"La justice, la justice tu poursuivras\". Règles constitutionnelles pour le Roi, les Cohanim et les Prophètes. Lois de la guerre et rituel de la génisse brisée (Egla Aroufa).", "EN" to "Establishment of fair judicial courts: 'Justice, justice shall you pursue.' Constitutional laws governing the King, Priests, and true Prophets. Laws of warfare and the ritual of the broken-necked heifer.", "HE" to "הוראה להקים בתי דין צדק בכל שער: 'צדק צדק תרדוף'. הגבלות וחוקים על המלך, כהנים ונביאי אמת. הלכות גיוס ויציאה למלחמה ודין עגלה ערופה במקרה של חלל אלמוני.", "ES" to "Establecimiento de tribunales de justicia incorruptibles: 'Justicia, justicia perseguirás'. Leyes constitucionales para el Rey, Sacerdotes y Profetas. Leyes de la guerra y el ritual de la Egla Arufá.", "RU" to "Установление справедливого суда: «Праведности, праведности ищи». Законы о Царе, Коэнах и истинных Пророках. Правила ведения войны; ритуал искупления нераскрытого убийства (Эгла Аруфа).", "PT" to "Determinação de cortes de justiça integras: 'Justiça, justiça perseguirás'. Normas constitucionais sobre o Rei, Cohanim e Profetas legítimos. Leis de conduta militar e combate.")
        ),
        "ki_teitzei" to ParashaDetails(
            title = mapOf("FR" to "Ki Teitzei (Quand tu iras)", "EN" to "Ki Teitzei (When you go forth)", "HE" to "כי תצא", "ES" to "Ki Teitzé (Cuando salgas)", "RU" to "Ки Тейце (Когда выйдешь)", "PT" to "Ki Teitzei (Quando saíres)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Contient 74 ordonnances diverses régissant la vie sociale et familiale : renvoi des captives, fils rebelle, objets perdus, vêtements, mariage, divorce, poids et mesures honnêtes. Commandement de se souvenir d'Amalek.", "EN" to "Contains 74 diverse commandments covering civil and family life: treating war captives humanely, return of lost property, marital integrity, fair wages, and honest weights. Obligation to remember Amalek.", "HE" to "פרשה עשירה המכילה 74 מצוות שונות לחיי משפחה וחברה: אשת יפת תואר, בן סורר ומורה, השבת אבידה, כלאיים, גירושין, משקולות צדק, והמצווה למחות את זכר עמלק.", "ES" to "Contiene 74 leyes diversas sobre la vida civil, familiar y militar: trato a cautivos, el hijo rebelde, devolución de objetos perdidos, divorcio, pesos y medidas justas, y el deber de recordar a Amalec.", "RU" to "Содержит 74 разноплановые заповеди гражданской, семейной жизни: о гуманности к пленникам, возвращении утерянного, честном разводе, весах. Заповедь помнить о злодеяниях Амалека.", "PT" to "Contém 74 mandamentos diversos sobre direito civil, social e familiar: cativas de guerra, filho rebelde, restituição de achados, leis matrimoniais, pesos honestos e a recordação de Amaleque.")
        ),
        "ki_tavo" to ParashaDetails(
            title = mapOf("FR" to "Ki Tavo (Quand tu entreras)", "EN" to "Ki Tavo (When you enter)", "HE" to "כי תבוא", "ES" to "Ki Tavó (Cuando entres)", "RU" to "Ки Таво (Когда придешь)", "PT" to "Ki Tavo (Quando entrares)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Rituel des prémisses des récoltes (Bikourim) offertes au Temple avec action de grâce. Moïse prononce les bénédictions pour le respect de la Loi, suivies d'une terrible section de réprimandes et malédictions (To'hékha) en cas d'infidélité.", "EN" to "The ritual of offering first fruits (Bikkurim) at the Temple. Moses describes the blessings for loyalty to the Covenant, followed by a solemn list of warnings and curses (Tochachah) if Israel turns away.", "HE" to "מצוות הביכורים והצהרת הכרת הטוב במקדש. שלל ברכות הנובעות משמירת המצוות, ומיד אחריהן אזהרת התוכחה השנייה והקשה המפרטת עונשים וגלות במקרה של עזיבת ה'.", "ES" to "Ritual de las primicias (Bicurim) en el Templo. Moisés detalla las bendiciones por guardar el pacto, seguidas de una extensa y sobrecogedora advertencia de maldiciones (Tojajá) en caso de idolatría.", "RU" to "Обряд приношения первых плодов (Бикурим) в Храм. Провозглашение благословений за преданность законам и следом за тем — длинный список грозных проклятий (Тохаха) за нарушение Завета.", "PT" to "Ritual de gratidão das primícias (Bicurim) no Templo. Bênçãos estipuladas por observar a Aliança, seguidas pela solene advertência de maldições (Tochachá) em caso de desvio espiritual.")
        ),
        "nitzavim" to ParashaDetails(
            title = mapOf("FR" to "Nitzavim (Présents)", "EN" to "Nitzavim (Standing)", "HE" to "נצבים", "ES" to "Nitzavim (Estáis hoy)", "RU" to "Ницавим (Стоите вы)", "PT" to "Nitzavim (Estais postos)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse rassemble tout Israël pour renouveler l'Alliance divine. Il annonce que la Techouva (repentir) est toujours accessible. Le choix existentiel : \"J'ai mis devant toi la vie et la mort... Choisis la vie !\"", "EN" to "Moses gathers all Israel to renew their covenant with God. He reassures them that repentance (Teshuva) is always possible and attainable. The ultimate choice: 'I have set before you life and death... Choose life!'", "HE" to "משה מקהיל את כל העם, מקטן ועד גדול, בברית ערבות הדדית. הבטחת התשובה והגאולה העתידית. הבחירה החופשית הנצחית: 'החיים והמוות נתתי לפניך... ובחרת בחיים!'.", "ES" to "Moisés reúne a todo Israel para ratificar la Alianza. Enseña que el retorno espiritual (Teshuvá) está al alcance de todos. La gran elección: 'He puesto ante ti la vida y la muerte... ¡Elige la vida!'.", "RU" to "Моше собирает весь народ для вступления в союз с Б-гом. Он напоминает, что Раскаяние (Тешува) всегда близко к человеку. Свобода выбора: «Жизнь и смерть предложил я тебе... Выбери жизнь!»", "PT" to "Moisés reúne todo o povo para renovar a aliança. Enfatiza que o retorno sincero (Teshuvá) é acessível a qualquer tempo. A escolha existencial: 'Coloquei diante de ti a vida e a morte... Escolhe a vida!'")
        ),
        "vayeilech" to ParashaDetails(
            title = mapOf("FR" to "Vayeilech (Et il alla)", "EN" to "Vayeilech (And he went)", "HE" to "וילך", "ES" to "Vayélej (Y fue)", "RU" to "Вайелех (И пошел)", "PT" to "Vayeilech (E foi)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Dernier jour de vie de Moïse (120 ans). Il transmet l'autorité de chef à Josué. Commandement de lire la Torah au peuple assemblé tous les sept ans lors du Hakhel. Moïse achève l'écriture du premier rouleau de la Torah.", "EN" to "On his final day of life, 120-year-old Moses encourages Joshua as leader. God commands the public Torah reading during the Hakhel assembly every seven years. Moses completes writing the first physical Torah scroll.", "HE" to "יומו האחרון של משה בגיל 120. הוא מעודד את יהושע ומסמיך אותו להנהגה. מצוות 'הקהל' - קריאת התורה בפני כל העם בחג הסוכות במוצאי שמיטה. משה משלים את כתיבת ספר התורה.", "ES" to "Último día de Moisés en la tierra (120 años). Entrega formal del mando a Josué. Mandamiento de reunir al pueblo cada siete años para leer la Torá (Jaquel). Moisés termina de escribir el Rollo de la Torá.", "RU" to "Последний день земной жизни Моше (ему 120 лет). Он передает руководство Иисусу Навину. Заповедь всенародного чтения Торы раз в 7 лет (Хакгель). Моше завершает написание первого Свитка Торы.", "PT" to "Moisés, com 120 anos, transfere o comando da nação para Josué. Institui o mandamento de reunir o povo a cada sete anos para leitura da Torá (Hakhel). Moisés conclui a escrita do primeiro rolo da Torá.")
        ),
        "ha_azinu" to ParashaDetails(
            title = mapOf("FR" to "Ha'azinu (Prêtez l'oreille)", "EN" to "Ha'azinu (Give ear)", "HE" to "האזינו", "ES" to "Haazinu (Escuchad)", "RU" to "Хаазину (Внемлите)", "PT" to "Ha'azinu (Inclinai os ouvidos)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "La sublime chanson prophétique d'adieu de Moïse. Un poème lyrique prenant à témoin le ciel et la terre, détaillant l'ingratitude passagère d'Israël, la punition divine et la rédemption finale de Son peuple. Dieu ordonne à Moïse de gravir le mont Nebo.", "EN" to "Moses delivers his poetic, lyrical farewell song to Israel, calling heaven and earth to witness. The song describes Israel's history, their departure from God, exile, and final ultimate redemption. Moses is told to climb Nebo.", "HE" to "שירת הפרידה הנבואית והפיוטית של משה, המעידה את השמים והארץ. השירה מתארת את חסדי ה', כפיות הטובה הזמנית של העם, הגלות והסליחה והגאולה הסופית. משה מצווה לעלות להר נבו.", "ES" to "Cántico lírico de despedida de Moisés, tomando por testigos al cielo y la tierra. Relata la fidelidad de Dios, los desvíos del pueblo, el exilio purificador y la redención última de Israel. Moisés sube al monte Nebo.", "RU" to "Прощальная пророческая песнь Моше, свидетелями которой призываются небо и земля. В ней описывается история Израиля, наказание за грехи и финальное избавление. Моше получает приказ взойти на гору Нево.", "PT" to "O belíssimo poema lírico de despedida de Moisés, convocando os céus e a terra como testemunhas. Retrata as bênçãos de Deus, a rebeldia do povo, o exílio e a salvação final de Israel. Moisés sobe ao Nebo.")
        ),
        "v_zothaberachah" to ParashaDetails(
            title = mapOf("FR" to "V'Zot HaBerachah (Et voici la bénédiction)", "EN" to "V'Zot HaBerachah (And this is the blessing)", "HE" to "וזאת הברכה", "ES" to "Vezot Haberajá (Y esta es la bendición)", "RU" to "Ве-зот а-браха (И вот благословение)", "PT" to "V'Zot HaBerachah (E esta é a bênção)"),
            book = mapOf("FR" to "Deutéronome", "EN" to "Deuteronomy", "HE" to "דברים", "ES" to "Deuteronomio", "RU" to "Второзаконие", "PT" to "Deuteronômio"),
            summary = mapOf("FR" to "Moïse prononce ses bénédictions poétiques individuelles sur chacune des douze tribus avant sa disparition. Il gravit le mont Nebo pour contempler la Terre Sainte, puis meurt. Dieu l'ensevelit; Josué prend la relève.", "EN" to "Moses offers final poetic blessings to each tribe before his death. He climbs Mount Nebo to view the Promised Land, then dies and is buried by God. Israel mourns, and Joshua takes leadership. Deuteronomy ends.", "HE" to "משה מברך בברכות נבואיות מיוחדות את שבטי ישראל לפני מותו. הוא עולה להר נבו, צופה על הארץ המובטחת, נפטר ונקבר על ידי ה'. תום תקופת האבל ועליית יהושע. חזק חזק ונתחזק!", "ES" to "Moisés imparte bendiciones proféticas individuales a cada tribu. Sube al monte Nebo, divisa la Tierra de Israel, fallece y es sepultado por Dios. Josué asume el mando. Conclusión de la Torá.", "RU" to "Моше дает индивидуальные поэтические благословения каждому колену Израиля. Он поднимается на гору Нево, обозревает Обетованную Землю, умирает и погребен Б-гом. Иисус Навин принимает руководство. Конец Торы.", "PT" to "Moisés profere bênçãos proféticas individuais para cada uma das tribos. Ele sobe ao topo do Monte Nebo, contempla a Terra Prometida, falece e é sepultado pelo próprio Deus. Josué assume o comando.")
        ),
        "rosh_hashana" to ParashaDetails(
            title = mapOf("FR" to "Roch Hachana (Nouvel An Juif)", "EN" to "Rosh Hashanah (Jewish New Year)", "HE" to "ראש השנה (יום תרועה)", "ES" to "Rosh Hashaná (Año Nuevo Judío)", "RU" to "Рош ха-Шана (Новый Год)", "PT" to "Rosh Hashaná (Ano Novo Judaico)"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Roch Hachana marque le début de la nouvelle année juive et l'anniversaire de la création de l'humanité. C'est le Jour du Jugement (Yom HaDin) et le jour de la sonnerie du Chofar (Yom Terouah). Les lectures de la Torah décrivent la naissance d'Isaac et l'épreuve de la ligature d'Isaac (Akedat Yitzchak).",
                "EN" to "Rosh Hashanah marks the beginning of the Jewish New Year and the anniversary of humanity's creation. It is the Day of Judgment (Yom HaDin) and the Day of the Shofar (Yom Teruah). Torah readings feature the miraculous birth of Isaac and the Binding of Isaac (Akedat Yitzchak).",
                "HE" to "ראש השנה מציין את בריאת האדם ופתיחת השנה היהודית החדשה. זהו יום הדין ויום תרועת השופר המעוררת לתשובה. בקריאת התורה קוראים על פקידת שרה ולידת יצחק, וביום השני על עקידת יצחק.",
                "ES" to "Rosh Hashaná conmemora el inicio del año nuevo judío y la creación del ser humano. Es el Día del Juicio (Yom HaDin) y el Día del Toque del Shofar. En la Torá se lee el nacimiento milagroso de Isaac y el relato de la Akedá (la atadura de Isaac).",
                "RU" to "Рош ха-Шана — еврейский Новый год и годовщина сотворения человека. День Суда (Йом ха-Дин) и день трубления в Шофар. Читаются главы о рождении Ицхака и о жертвоприношении Акедат Ицхак.",
                "PT" to "Rosh Hashaná marca o início do ano novo judaico e o aniversário da criação da humanidade. É o Dia do Julgamento e o dia do toque do Shofar. Na Torá, lê-se sobre o nascimento de Isaac e o sacrifício de Isaac (Akedat Yitzchak)."
            )
        ),
        "yom_kippur" to ParashaDetails(
            title = mapOf("FR" to "Yom Kippour (Grand Pardon)", "EN" to "Yom Kippur (Day of Atonement)", "HE" to "יום כיפור (שבת שבתון)", "ES" to "Yom Kipur (Día del Perdón)", "RU" to "Йом Кипур (День Искупления)", "PT" to "Yom Kipur (Dia do Perdão)"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Yom Kippour est le jour le plus saint de l'année, consacré au jeûne, à la prière et au pardon des fautes (Teshouva). La lecture de la Torah (Lévitique 16) relate le service solennel du Grand Prêtre dans le Saint des Saints, et la Haftara de Min'ha est le livre de Jonas.",
                "EN" to "Yom Kippur is the holiest day of the year, devoted to fasting, prayer, and repentance (Teshuvah). The Torah reading (Leviticus 16) recounts the solemn service of the High Priest in the Holy of Holies, and the afternoon Haftarah is the Book of Jonah.",
                "HE" to "יום כיפור הוא היום הקדוש ביותר בשנה, המוקדש לצום, תפילה, מחילה ותשובה. בקריאת התורה (ויקרא טז) קוראים על סדר עבודת הכהן הגדול בבית המקדש בקודש הקודשים, ובמנחה קוראים את ספר יונה.",
                "ES" to "Yom Kipur es el día más sagrado del año, dedicado al ayuno, la plegaria y el arrepentimiento (Teshuvá). La lectura de la Torá (Levítico 16) describe el servicio del Sumo Sacerdote en el Santísimo, y en Minjá se lee el Libro de Jonás.",
                "RU" to "Йом Кипур — самый святой день года, день поста, молитвы и искупления грехов (Тшува). В Торе (Левит 16) читается служение Первосвященника в Святая Святых, а в Минху читается Книга Ионы.",
                "PT" to "Yom Kipur é o dia mais sagrado do ano, dedicado ao jejum, à oração e ao arrependimento (Teshuvá). Na Torá (Levítico 16), lê-se o serviço do Sumo Sacerdote no Santo dos Santos, e na tarde de Minchá lê-se o Livro de Jonas."
            )
        ),
        "sukkot" to ParashaDetails(
            title = mapOf("FR" to "Souccot (Fête des Cabanes)", "EN" to "Sukkot (Feast of Tabernacles)", "HE" to "סוכות (חג האסיף)", "ES" to "Sucot (Fiesta de las Cabañas)", "RU" to "Суккот (Праздник Кущей)", "PT" to "Sucot (Festa das Cabanas)"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Souccot célèbre la protection divine lors de la traversée du désert. Les mitsvot centrales sont d'habiter dans la Soucca et de réunir les Quatre Espèces (Loulav, Etrog, Hadassim, Aravot). C'est le temps de notre réjouissance (Zman Sim'haténou).",
                "EN" to "Sukkot celebrates God's sheltering presence during the desert wanderings. The core mitzvot are dwelling in the Sukkah and waving the Four Species (Lulav, Etrog, Myrtle, Willow). It is celebrated as the Season of our Joy (Zman Simchateinu).",
                "HE" to "חג הסוכות מציין את ענני הכבוד שהגנו על עם ישראל במדבר. המצוות המרכזיות הן ישיבה בסוכה ונטילת ארבעת המינים (לולב, אתרוג, הדסים וערבות). החג מוגדר בתפילה כ'זמן שמחתנו'.",
                "ES" to "Sucot conmemora la protección de Dios en el desierto. Los preceptos fundamentales son habitar en la Sucá y unir las Cuatro Especies (Lulav, Etrog, Hadasim y Aravot). Se denomina en las oraciones 'el tiempo de nuestra alegría'.",
                "RU" to "Суккот напоминает о Божественной защите в пустыне. Главные заповеди — пребывание в Сукке и благословение на Четыре вида растений (Лулав, Этрог, Мирт, Ива). Время нашей радости (Зман Симхатейну).",
                "PT" to "Sucot celebra a proteção divina no deserto. Os mandamentos centrais são habitar na Sucá e segurar as Quatro Espécies (Lulav, Etrog, Hadassim e Aravot). É chamado de o 'tempo da nossa alegria'."
            )
        ),
        "shmini_atzeret" to ParashaDetails(
            title = mapOf("FR" to "Chemini Atseret & Sim'hat Torah", "EN" to "Shemini Atzeret & Simchat Torah", "HE" to "שמיני עצרת ושמחת תורה", "ES" to "Sheminí Atzéret y Simjat Torá", "RU" to "Шмини Ацерет и Симхат Тора", "PT" to "Shemini Atzeret e Simchat Torá"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Fête de clôture des solennités d'automne, où l'on récite la prière pour la pluie (Geshem). Avec Sim'hat Torah, on termine la lecture annuelle de la Torah (Vezot Haberakha) et on recommence immédiatement avec Bereshit dans la joie des Hakafot et des danses.",
                "EN" to "The concluding holiday of the autumn festivals, featuring the solemn prayer for rain (Tefillat Geshem). On Simchat Torah, the annual Torah cycle is completed with V'Zot HaBerachah and immediately restarted with Bereshit amid joyful dancing and Hakafot.",
                "HE" to "יום חג ועת נעילה לתקופת החגים, בו מתפללים תפילת גשם. בשמחת תורה מסיימים את קריאת התורה כולה (בפרשת וזאת הברכה) ומתחילים מיד מבראשית בריקודים, שמחה והקפות.",
                "ES" to "Fiesta de conclusión del ciclo festivo otoñal, donde se reza por la lluvia. En Simjat Torá se concluye la lectura de la Torá (Vezot Haberajá) y se recomienza con Bereshit entre danzas y Hakafot.",
                "RU" to "Завершающий праздник осеннего цикла, в который читается молитва о дожде (Гешем). На Симхат Тора завершается годовой цикл чтения Торы (Ве-зот а-браха) и сразу начинается с Берешит под радостные танцы и Акафот.",
                "PT" to "Festa de encerramento do ciclo de festas de outono, onde se recita a oração pela chuva. Em Simchat Torá, conclui-se a leitura da Torá (V'Zot HaBerachah) e reinicia-se com Bereshit com danças e Hakafot."
            )
        ),
        "pesach" to ParashaDetails(
            title = mapOf("FR" to "Pessah (Pâque Juive)", "EN" to "Passover (Pesach)", "HE" to "פסח (חג המצות)", "ES" to "Pésaj (Pascua Judía)", "RU" to "Песах (Праздник Освобождения)", "PT" to "Pessach (Páscoa Judaica)"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Pessah commémore la sortie d'Égypte et la libération du peuple juif. Célébrée par le Seder et la consommation de la Matsa en s'abstenant de tout 'Hamets. Les lectures décrivent le miracle de la Mer Rouge et les lois de la Pâque (Exode 12).",
                "EN" to "Passover commemorates the Exodus from Egypt and the liberation from slavery. Observed with the Seder night and eating Matzah while avoiding all Chametz. Torah readings include Exodus 12 and the miraculous splitting of the Red Sea.",
                "HE" to "חג הפסח מציין את יציאת מצרים מעבדות לחירות. נחוג בליל הסדר ובאכילת מצה תוך איסור חמץ. בקריאת התורה קוראים על מכות מצרים, קרבן פסח (שמות יב) וקריעת ים סוף.",
                "ES" to "Pésaj celebra la salida de Egipto y la liberación del pueblo judío. Se celebra con la noche del Séder y comiendo Matzá, evitando todo Jametz. Las lecturas de la Torá relatan las plagas, el cordero pascual y la partición del Mar Rojo.",
                "RU" to "Песах отмечает исход из Египта и освобождение от рабства. Отмечается ночью Седера и вкушением мацы при строгом запрете на хамец. В Торе читаются законы Песаха (Исход 12) и рассечение Красного моря.",
                "PT" to "Pessach comemora o Êxodo do Egito e a libertação do povo judeu. Celebrado com o Seder e comendo Matsá, evitando qualquer Chametz. As leituras relatam as pragas e a divisão milagrosa do Mar Vermelho."
            )
        ),
        "shavuot" to ParashaDetails(
            title = mapOf("FR" to "Chavouot (Don de la Torah)", "EN" to "Shavuot (Feast of Weeks)", "HE" to "שבועות (זמן מתן תורתנו)", "ES" to "Shavuot (Entrega de la Torá)", "RU" to "Шавуот (Дарование Торы)", "PT" to "Shavuot (Outorga da Torá)"),
            book = mapOf("FR" to "Fêtes / Mo'adim", "EN" to "Festivals / Mo'adim", "HE" to "מועדים", "ES" to "Festividades / Moadim", "RU" to "Праздники / Моадим", "PT" to "Festividades / Moadim"),
            summary = mapOf(
                "FR" to "Chavouot célèbre le Don de la Torah au mont Sinaï (Zman Matan Toraténou), sept semaines après Pessah. On y lit les Dix Commandements (Exode 19-20) et le Livre de Ruth (Meguilat Ruth), avec la coutume d'étudier toute la nuit (Tikoun Leil Chavouot).",
                "EN" to "Shavuot commemorates the Giving of the Torah at Mount Sinai, seven weeks after Passover. Readings include the Ten Commandments (Exodus 19-20) and the Book of Ruth, with the custom of staying up all night for Torah study (Tikkun Leil Shavuot).",
                "HE" to "חג השבועות חוגג את מתן תורה לעם ישראל במעמד הר סיני. בקריאת התורה קוראים את עשרת הדיברות (שמות יט-כ) וקוראים את מגילת רות, לצד מנהג לימוד תורה כל הלילה (תיקון ליל שבועות).",
                "ES" to "Shavuot conmemora la Entrega de la Torá en el Monte Sinaí. En la lectura se proclaman los Diez Mandamientos (Éxodo 19-20) y el Libro de Rut, junto a la costumbre del estudio nocturno (Tikún Leil Shavuot).",
                "RU" to "Шавуот празднует Дарование Торы у горы Синай. В Торе читаются Десять Заповедей (Исход 19-20) и свиток Рут, с обычаем бодрствовать всю ночь за изучением Торы (Тикун Лейл Шавуот).",
                "PT" to "Shavuot celebra a Outorga da Torá no Monte Sinai. Nas leituras proclama-se os Dez Mandamentos (Êxodo 19-20) e o Livro de Rute, com o costume de estudo noturno (Tikun Leil Shavuot)."
            )
        ),
        "chanukah" to ParashaDetails(
            title = mapOf(
                "FR" to "Hanoucca (Fête des Lumières)",
                "EN" to "Chanukah (Festival of Lights)",
                "HE" to "חנוכה (חג האורים)",
                "ES" to "Janucá (Fiesta de las Luminarias)",
                "RU" to "Ханука (Праздник Огней)",
                "PT" to "Chanucá (Festa das Luzes)"
            ),
            book = mapOf(
                "FR" to "Fêtes / Mo'adim",
                "EN" to "Festivals / Mo'adim",
                "HE" to "מועדים",
                "ES" to "Festividades / Moadim",
                "RU" to "Праздники / Моадим",
                "PT" to "Festividades / Moadim"
            ),
            summary = mapOf(
                "FR" to "Hanoucca commémore pendant huit jours la réinauguration du Second Temple de Jérusalem et le miracle de la fiole d'huile qui brûla huit jours durant. On allume chaque soir la Hanoukia en ajoutant une bougie (de 1 à 8). La lecture de la Torah (Nombres 7) relate les offrandes des chefs des douze tribus lors de la dédicace du Tabernacle.",
                "EN" to "Chanukah commemorates the rededication of the Second Temple in Jerusalem and the miracle of the single cruse of oil that burned for eight days. Each evening an additional candle is lit on the Chanukiyah (from 1 to 8). The Torah reading (Numbers 7) recounts the dedication offerings brought by the leaders of the twelve tribes.",
                "HE" to "חנוכה מציין במשך שמונה ימים את חנוכת בית המקדש השני בירושלים ואת נס פך השמן שדלק שמונה ימים. מדי ערב מדליקים נר נוסף בחנוכייה (מנר אחד עד שמונה). בקריאת התורה (במדבר ז) קוראים על קורבנות הנשיאים בחנוכת המשכן.",
                "ES" to "Janucá conmemora durante ocho días la rededicación del Segundo Templo de Jerusalén y el milagro de la vasija de aceite que ardió ocho días. Cada noche se enciende una vela más en la Janukiá (de 1 a 8). La lectura de la Torá (Números 7) relata las ofrendas de los príncipes de las doce tribus.",
                "RU" to "Ханука отмечает в течение восьми дней освящение Второго Храма в Иерусалиме и чудо с кувшином масла, горевшего восемь дней. Каждый вечер в ханукии зажигают на одну свечу больше (от 1 до 8). В Торе (Бемидбар 7) читается о приношениях глав двенадцати колен Израиля.",
                "PT" to "Chanucá comemora por oito dias a reinauguração do Segundo Templo em Jerusalém e o milagre do azeite que queimou por oito dias. A cada noite acende-se uma vela adicional na Chanukiá (de 1 a 8). A leitura da Torá (Números 7) narra as ofertas dos líderes das doze tribos."
            )
        ),
        "purim" to ParashaDetails(
            title = mapOf(
                "FR" to "Pourim (Fête des Sorts)",
                "EN" to "Purim (Feast of Lots)",
                "HE" to "פורים",
                "ES" to "Purim (Fiesta de las Suertes)",
                "RU" to "Пурим (Праздник Жребия)",
                "PT" to "Purim (Festa das Sortes)"
            ),
            book = mapOf(
                "FR" to "Fêtes / Mo'adim",
                "EN" to "Festivals / Mo'adim",
                "HE" to "מועדים",
                "ES" to "Festividades / Moadim",
                "RU" to "Праздники / Моадим",
                "PT" to "Festividades / Moadim"
            ),
            summary = mapOf(
                "FR" to "Pourim célèbre la délivrance miraculeuse du peuple juif dans l'Empire perse, face au décret d'Haman, grâce à Esther et Mardochée. On y lit le Livre d'Esther (Méguilat Esther), on échange des présents alimentaires (Mishloa'h Manot) et l'on aide les nécessiteux (Matanot LaEvyonim).",
                "EN" to "Purim celebrates the miraculous deliverance of the Jewish people in the Persian Empire from Haman's decree through Esther and Mordechai. Observances include reading the Megillah (Book of Esther), sending food gifts (Mishloach Manot), giving charity to the poor, and a festive meal.",
                "HE" to "פורים חוגג את הצלת עם ישראל באימפריה הפרסית מגזירת המן בזכות אסתר ומרדכי. מצוות החג הן קריאת מגילת אסתר, משלוח מנות, מתנות לאביונים וסעודת פורים שמחה.",
                "ES" to "Purim celebra la salvación milagrosa del pueblo judío en el Imperio Persa frente al decreto de Hamán, gracias a Ester y Mordejái. Se lee la Meguilat Ester, se envían presentes de comida (Mishloaj Manot) y se da caridad a los necesitados.",
                "RU" to "Пурим празднует чудесное спасение еврейского народа в Персидской империи от замысла Амана благодаря Эстер и Мордехаю. В этот день читают Свиток Эстер, посылают угощения (Мишлоах манот) и помогают нуждающимся.",
                "PT" to "Purim celebra o livramento milagroso do povo judeu no Império Persa do decreto de Hamã, por meio de Ester e Mordechai. Lê-se o Livro de Ester (Meguilá), enviam-se porções de alimentos (Mishloach Manot) e ajuda-se os necessitados."
            )
        )
    )

    private fun normalizeStr(s: String): String {
        val temp = Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD)
        return temp.replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
            .replace("[^a-z0-9]".toRegex(), "")
    }

    private fun findSingleKey(rawName: String): String? {
        val norm = normalizeStr(rawName)
        if (norm.isEmpty()) return null

        // 1. Direct match with normalized DATA key
        for (key in DATA.keys) {
            if (normalizeStr(key) == norm) {
                return key
            }
        }

        // 2. Specific aliases / transliterations
        when {
            norm == "vayera" -> return "vayeira"
            norm == "toldot" -> return "toledot"
            norm == "shmini" -> return "shemini"
            norm == "shelach" || norm == "shlach" -> return "sh_lach"
            norm == "behaalotcha" || norm == "behalotcha" -> return "beha_alotcha"
            norm == "vaetchanan" -> return "va_etchanan"
            norm == "reeh" -> return "re_eh"
            norm.startsWith("kiteitzei") || norm.startsWith("kitzetze") || norm.startsWith("kiteitze") -> return "ki_teitzei"
            norm.startsWith("kitavo") -> return "ki_tavo"
            norm.startsWith("haazinu") -> return "ha_azinu"
            norm.startsWith("vzot") || norm.startsWith("vezot") -> return "v_zothaberachah"
            norm.startsWith("chayei") -> return "chayeisara"
            norm.startsWith("acharei") || norm.startsWith("achrei") -> return "achareimot"
            norm == "kitisa" -> return "kitisa"
            norm.startsWith("roshhashana") -> return "rosh_hashana"
            norm.startsWith("yomkippur") || norm.startsWith("kippour") || norm == "kippur" -> return "yom_kippur"
            norm.startsWith("souccot") || norm.startsWith("soukkot") || norm.startsWith("sukkot") -> return "sukkot"
            norm.startsWith("shminiatzeret") || norm.startsWith("simchattorah") || norm.startsWith("simhattorah") -> return "shmini_atzeret"
            norm.startsWith("pessah") || norm.startsWith("pesach") || norm.startsWith("passover") -> return "pesach"
            norm.startsWith("chavouot") || norm.startsWith("shavuot") || norm.startsWith("chavouoth") -> return "shavuot"
            norm.startsWith("chanukah") || norm.startsWith("hanukkah") || norm.startsWith("hanoucca") || norm.startsWith("chanukkah") || norm.startsWith("hanukka") -> return "chanukah"
            norm.startsWith("purim") || norm.startsWith("pourim") -> return "purim"
        }

        // 3. Prefix match with key of length >= 4
        for (key in DATA.keys) {
            val keyNorm = normalizeStr(key)
            if (keyNorm.length >= 4 && (norm.startsWith(keyNorm) || keyNorm.startsWith(norm))) {
                return key
            }
        }

        return null
    }

    private fun formatDetails(details: ParashaDetails, lang: String, fallbackName: String): Map<String, String> {
        val titleVal = details.title[lang] ?: details.title["FR"] ?: fallbackName
        val rawBook = details.book[lang] ?: details.book["FR"] ?: "Torah"
        val summaryVal = details.summary[lang] ?: details.summary["FR"] ?: ""

        var formattedBook = rawBook
        if (lang == "FR") {
            when (rawBook) {
                "Genèse" -> formattedBook = "Livre de la Genèse / Bereshit"
                "Exode" -> formattedBook = "Livre de l'Exode / Shemot"
                "Lévitique" -> formattedBook = "Livre du Lévitique / Vayikra"
                "Nombres" -> formattedBook = "Livre des Nombres / Bamidbar"
                "Deutéronome" -> formattedBook = "Livre du Deutéronome / Devarim"
            }
        } else if (lang == "EN") {
            when (rawBook) {
                "Genesis" -> formattedBook = "Book of Genesis / Bereshit"
                "Exodus" -> formattedBook = "Book of Exodus / Shemot"
                "Leviticus" -> formattedBook = "Book of Leviticus / Vayikra"
                "Numbers" -> formattedBook = "Book of Numbers / Bamidbar"
                "Deuteronomy" -> formattedBook = "Book of Deuteronomy / Devarim"
            }
        } else if (lang == "ES") {
            when (rawBook) {
                "Génesis" -> formattedBook = "Libro de Génesis / Bereshit"
                "Éxodo" -> formattedBook = "Libro de Éxodo / Shemot"
                "Levítico" -> formattedBook = "Libro de Levítico / Vayikra"
                "Números" -> formattedBook = "Libro de Números / Bamidbar"
                "Deuteronomio" -> formattedBook = "Libro de Deuteronomio / Devarim"
            }
        } else if (lang == "PT") {
            when (rawBook) {
                "Gênesis" -> formattedBook = "Livro de Gênesis / Bereshit"
                "Êxodo" -> formattedBook = "Livro de Êxodo / Shemot"
                "Levítico" -> formattedBook = "Livro de Levítico / Vayikra"
                "Números" -> formattedBook = "Livro de Números / Bamidbar"
                "Deuteronômio" -> formattedBook = "Livro de Deuteronômio / Devarim"
            }
        } else if (lang == "RU") {
            when (rawBook) {
                "Бытие" -> formattedBook = "Книга Бытие / Берешит"
                "Исход" -> formattedBook = "Книга Исход / Шемот"
                "Левит" -> formattedBook = "Книга Левит / Вайикра"
                "Числа" -> formattedBook = "Книга Числа / Бамидбар"
                "Второзаконие" -> formattedBook = "Книга Второзаконие / Деварим"
            }
        } else if (lang == "HE") {
            when (rawBook) {
                "בראשית" -> formattedBook = "ספר בראשית"
                "שמות" -> formattedBook = "ספר שמות"
                "ויקרא" -> formattedBook = "ספר ויקרא"
                "במדבר" -> formattedBook = "ספר במדבר"
                "דברים" -> formattedBook = "ספר דברים"
            }
        }

        return mapOf("title" to titleVal, "book" to formattedBook, "summary" to summaryVal)
    }

    fun getParashaSummary(name: String, lang: String): Map<String, String> {
        val cleanName = name
            .replace("Parashat ", "", ignoreCase = true)
            .replace("Parachat ", "", ignoreCase = true)
            .replace("Parashah ", "", ignoreCase = true)
            .replace("Parasha ", "", ignoreCase = true)
            .trim()

        // 1. Single parasha or holiday lookup first (handles hyphenated names like Lech-Lecha)
        val directKey = findSingleKey(cleanName)
        if (directKey != null && DATA.containsKey(directKey)) {
            return formatDetails(DATA[directKey]!!, lang, name)
        }

        // 2. Check for double parashot if separators are present
        val parts = cleanName.split("-", " - ", " et ", " and ", "/")
        if (parts.size >= 2) {
            val k1 = findSingleKey(parts[0])
            val k2 = findSingleKey(parts[1])
            if (k1 != null && k2 != null && DATA.containsKey(k1) && DATA.containsKey(k2)) {
                val d1 = formatDetails(DATA[k1]!!, lang, parts[0])
                val d2 = formatDetails(DATA[k2]!!, lang, parts[1])

                val combinedTitle = "${d1["title"]} - ${d2["title"]}"
                val combinedBook = d1["book"] ?: d2["book"] ?: "Torah"
                val combinedSummary = "${d1["summary"]}\n\n${d2["summary"]}"

                return mapOf("title" to combinedTitle, "book" to combinedBook, "summary" to combinedSummary)
            } else if (k1 != null && DATA.containsKey(k1)) {
                return formatDetails(DATA[k1]!!, lang, parts[0])
            } else if (k2 != null && DATA.containsKey(k2)) {
                return formatDetails(DATA[k2]!!, lang, parts[1])
            }
        }

        // 3. Generic fallback summary
        val fallbackSummary = when (lang) {
            "FR" -> "Résumé de la parachat $name. Cette paracha est l'une des sections de lecture hebdomadaire de la Torah, lue le Shabbat matin par les communautés juives du monde entier pour approfondir l'étude et le lien avec la tradition spirituelle."
            "EN" -> "Summary of parashat $name. This parashah is one of the weekly reading sections of the Torah, read on Shabbat morning by Jewish communities worldwide to deepen learning and connection with spiritual tradition."
            "HE" -> "פרשת $name. פרשה זו היא חלק מסדר קריאת התורה השבועי, הנקראת בשבת בבוקר בבתי הכנסת ברחבי העולם במטרה להעמיק את הלימוד והחיבור למסורת הרוחנית."
            "ES" -> "Resumen de la parashat $name. Esta sección es parte de la lectura semanal de la Torá en Shabat por las comunidades judías de todo el mundo para profundizar el estudio y la conexión espiritual tradicional."
            "RU" -> "Краткое содержание недельной главы $name. Эта глава читается в Шаббат в синагогах по всему миру для изучения традиции, укрепления веры и связи со всемирным еврейским наследием."
            "PT" -> "Resumo da parashat $name. Esta seção faz parte da leitura semanal da Torá em Shabat pelas comunidades judaicas de todo o mundo para aprofundar o estudo et a conexão tradicional espiritual."
            else -> "Résumé de la parachat $name."
        }

        val fallbackBook = when (lang) {
            "HE" -> "תורה"
            "RU" -> "Тора"
            else -> "Torah"
        }

        return mapOf("title" to name, "book" to fallbackBook, "summary" to fallbackSummary)
    }
}
