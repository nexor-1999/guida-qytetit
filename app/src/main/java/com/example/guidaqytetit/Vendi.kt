package com.example.guidaqytetit

data class Vendi(
    val emri: String,
    val kategoria: String,
    val pershkrimi: String,
    val adresa: String,
    val telefoni: String,
    val orari: String,
    val foto: Int,
    val fotoAutori: String // kush e ka bërë foton dhe licenca (Wikimedia Commons)
)

// 8 vende në Drenas (Gllogoc)
val vendet = listOf(
    Vendi(
        emri = "Sheshi i Drenasit",
        kategoria = "Qendra e qytetit",
        pershkrimi = "Sheshi është zemra e qytetit, i rrethuar nga kafene, dyqane dhe ndërtesa e komunës. " +
                "Këtu banorët dalin për shëtitje, takohen me shokë dhe mblidhen gjatë festave.",
        adresa = "Sheshi i qytetit, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën",
        foto = R.drawable.sheshi_drenas,
        fotoAutori = "Edukatori · CC BY 4.0"
    ),
    Vendi(
        emri = "Stadiumi \"Rexhep Rexhepi\"",
        kategoria = "Sport",
        pershkrimi = "Në këtë stadium luan ndeshjet e veta klubi KF Feronikeli. " +
                "Ka rreth 6 000 ulëse dhe e mban emrin e ish-kapitenit të klubit, Rexhep Rexhepi, i cili ra në luftën e vitit 1999.",
        adresa = "Stadiumi Rexhep Rexhepi, Poklek, Drenas",
        telefoni = "080013050",
        orari = "Sipas orarit të ndeshjeve",
        foto = R.drawable.stadiumi_rexhep_rexhepi,
        fotoAutori = "Itsb010 · CC0"
    ),
    Vendi(
        emri = "Liqeni i Vasilevës",
        kategoria = "Natyrë",
        pershkrimi = "Liqen i vogël mes Drenasit dhe Fushë Kosovës, i thellë rreth 20 metra. " +
                "Në mes ka një ishull të vogël dhe është vend i preferuar për peshkatarët e për ata që duan qetësi. " +
                "Aty mund të shihen pata të egra dhe çafka.",
        adresa = "Liqeni i Vasilevës, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën",
        foto = R.drawable.liqeni_vasileves,
        fotoAutori = "Kosovare Ramadani Mehmeti · CC0"
    ),
    Vendi(
        emri = "Guri i Plakës",
        kategoria = "Monument natyror",
        pershkrimi = "Formacion shkëmbor afër fshatit Dritan, në rrëzë të malit të Çiçavicës. " +
                "Që nga viti 2006 është monument natyror i mbrojtur. Treni për Pejë kalon pikërisht mes shkëmbinjve, " +
                "dhe për këta gurë tregohen shumë legjenda.",
        adresa = "Guri i Plakës, Dritan, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën",
        foto = R.drawable.guri_plakes,
        fotoAutori = "Arben Llapashtica · CC BY-SA 4.0"
    ),
    Vendi(
        emri = "Kalaja e Vuçakut",
        kategoria = "Monument arkeologjik",
        pershkrimi = "Rrënoja të një kalaje nga antikiteti i vonë, mbi një kodër në fshatin Vuçak. " +
                "Gërmimet që nisën më 2017 kanë nxjerrë në dritë gjetje të vlefshme për jetën e lashtë në këtë zonë.",
        adresa = "Kalaja e Vuçakut, Vuçak, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën, më mirë gjatë ditës",
        foto = R.drawable.kalaja_vucakut,
        fotoAutori = "KullaAzemGalices · CC BY-SA 4.0"
    ),
    Vendi(
        emri = "Kalaja e Vërbocit",
        kategoria = "Monument arkeologjik",
        pershkrimi = "Kala ilire mbi një kodër, rreth 2 km nga fshati Vërboc. " +
                "Ishte ndër kalatë më të mëdha në Dardani dhe ka mure të brendshme e të jashtme, kulla dhe porta.",
        adresa = "Kalaja e Vërbocit, Vërboc, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën, më mirë gjatë ditës",
        foto = R.drawable.kalaja_verbocit,
        fotoAutori = "SinaniAlbert · CC BY-SA 4.0"
    ),
    Vendi(
        emri = "Lumi Drenica",
        kategoria = "Natyrë",
        pershkrimi = "Lumi që i jep emrin krahinës së Drenicës. " +
                "Rrjedh mes fushave dhe kodrave të gjelbra të komunës dhe më poshtë bashkohet me lumin Sitnica.",
        adresa = "Lumi Drenica, Drenas",
        telefoni = "080013050",
        orari = "Hapur gjithë kohën",
        foto = R.drawable.lumi_drenica,
        fotoAutori = "Drenisa · CC BY-SA 4.0"
    ),
    Vendi(
        emri = "Stacioni i trenit",
        kategoria = "Transport",
        pershkrimi = "Stacioni është në hekurudhën Fushë Kosovë – Pejë, e ndërtuar më 1936. " +
                "Prej këtu me tren arrini në Pejë për rreth një orë e njëzet minuta.",
        adresa = "Stacioni hekurudhor, Drenas",
        telefoni = "080013050",
        orari = "Sipas orarit të Trainkos",
        foto = R.drawable.stacioni_trenit_drenas,
        fotoAutori = "Jan Pešula · CC0"
    )
)
