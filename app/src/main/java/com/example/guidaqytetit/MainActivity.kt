package com.example.guidaqytetit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.guidaqytetit.ui.theme.GuidaQytetitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val llogaria = Llogaria(applicationContext)

        setContent {
            var tema by remember { mutableStateOf(llogaria.tema()) }
            val erret = when (tema) {
                TEMA_ERRET -> true
                TEMA_CELET -> false
                else -> isSystemInDarkTheme()
            }

            // Ikonat lart (ora, bateria) i ndjekin temës së zgjedhur
            DisposableEffect(erret) {
                val transparent = android.graphics.Color.TRANSPARENT
                val stili = if (erret) {
                    SystemBarStyle.dark(transparent)
                } else {
                    SystemBarStyle.light(transparent, transparent)
                }
                enableEdgeToEdge(statusBarStyle = stili, navigationBarStyle = stili)
                onDispose { }
            }

            GuidaQytetitTheme(darkTheme = erret) {
                GuidaApp(
                    llogaria = llogaria,
                    tema = tema,
                    onTema = {
                        tema = it
                        llogaria.ruajTemen(it)
                    }
                )
            }
        }
    }
}

// Tri skedat poshtë
enum class Skeda(val titulli: String, val ikona: Int) {
    VENDET("Vendet", R.drawable.ic_vendet),
    PREFERUARAT("Të preferuarat", R.drawable.ic_zemra),
    PROFILI("Profili", R.drawable.ic_profili)
}

// Nëse askush s'është i kyçur shfaqet ekrani i hyrjes, përndryshe aplikacioni.
@Composable
fun GuidaApp(llogaria: Llogaria, tema: String, onTema: (String) -> Unit) {
    var perdoruesi by remember { mutableStateOf(llogaria.aktual()) }

    AnimatedContent(
        targetState = perdoruesi,
        transitionSpec = { fadeIn(tween(350)) togetherWith fadeOut(tween(250)) },
        label = "hyrja"
    ) { email ->
        if (email == null) {
            HyrjaEkrani(llogaria = llogaria, onHyri = { perdoruesi = llogaria.aktual() })
        } else {
            AppKryesore(
                llogaria = llogaria,
                email = email,
                tema = tema,
                onTema = onTema,
                onDil = {
                    llogaria.dil()
                    perdoruesi = null
                }
            )
        }
    }
}

@Composable
fun AppKryesore(
    llogaria: Llogaria,
    email: String,
    tema: String,
    onTema: (String) -> Unit,
    onDil: () -> Unit
) {
    var skeda by rememberSaveable { mutableStateOf(Skeda.VENDET) }
    var emriZgjedhur by rememberSaveable { mutableStateOf<String?>(null) }
    var filtri by rememberSaveable { mutableStateOf(TE_GJITHA) }
    var kerkimi by rememberSaveable { mutableStateOf("") }
    val preferuarat = remember(email) {
        mutableStateListOf<String>().apply { addAll(llogaria.preferuarat(email)) }
    }
    val listState = rememberLazyListState()
    val vendiZgjedhur = vendet.find { it.emri == emriZgjedhur }

    // Zemra: shton ose heq vendin dhe e ruan në telefon
    fun ndryshoZemren(vendi: Vendi) {
        if (vendi.emri in preferuarat) preferuarat.remove(vendi.emri) else preferuarat.add(vendi.emri)
        llogaria.ruajPreferuarat(email, preferuarat.toList())
    }

    // Back nga skeda tjetër të kthen te "Vendet"
    BackHandler(enabled = vendiZgjedhur == null && skeda != Skeda.VENDET) {
        skeda = Skeda.VENDET
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (vendiZgjedhur == null) {
                ShiritiPoshte(aktive = skeda, onZgjidh = { skeda = it })
            }
        }
    ) { innerPadding ->
        // Animacioni: detajet hyjnë duke u zbehur dhe duke u ngritur pak nga poshtë
        AnimatedContent(
            targetState = vendiZgjedhur,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            transitionSpec = {
                if (targetState != null) {
                    (fadeIn(tween(320)) + slideInVertically(tween(320)) { it / 12 }) togetherWith
                            fadeOut(tween(150))
                } else {
                    fadeIn(tween(220)) togetherWith
                            (fadeOut(tween(200)) + slideOutVertically(tween(200)) { it / 12 })
                }
            },
            label = "ekranet"
        ) { vendi ->
            if (vendi != null) {
                BackHandler { emriZgjedhur = null }
                DetajetEkrani(
                    vendi = vendi,
                    eshtePreferuar = vendi.emri in preferuarat,
                    onZemra = { ndryshoZemren(vendi) },
                    onKthehu = { emriZgjedhur = null },
                    onVendiTjeter = { emriZgjedhur = it.emri }
                )
            } else {
                when (skeda) {
                    Skeda.VENDET -> ListaEkrani(
                        emriPerdoruesit = llogaria.emri(email),
                        filtri = filtri,
                        onFiltri = { filtri = it },
                        kerkimi = kerkimi,
                        onKerkimi = { kerkimi = it },
                        preferuarat = preferuarat,
                        onZemra = { ndryshoZemren(it) },
                        listState = listState,
                        onVendiClick = { emriZgjedhur = it.emri }
                    )
                    Skeda.PREFERUARAT -> PreferuaratEkrani(
                        preferuarat = preferuarat,
                        onZemra = { ndryshoZemren(it) },
                        onVendiClick = { emriZgjedhur = it.emri },
                        onShfletoVendet = { skeda = Skeda.VENDET }
                    )
                    Skeda.PROFILI -> ProfiliEkrani(
                        emri = llogaria.emri(email),
                        email = email,
                        numriPreferuarave = preferuarat.size,
                        tema = tema,
                        onTema = onTema,
                        onDil = onDil
                    )
                }
            }
        }
    }
}

// Shiriti poshtë me tri skedat
@Composable
fun ShiritiPoshte(aktive: Skeda, onZgjidh: (Skeda) -> Unit) {
    val ngjyra = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .background(ngjyra.background)
            .navigationBarsPadding()
    ) {
        Vije()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Skeda.entries.forEach { s ->
                val zgjedhur = s == aktive
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { onZgjidh(s) }
                ) {
                    Icon(
                        painter = painterResource(
                            if (s == Skeda.PREFERUARAT && zgjedhur) R.drawable.ic_zemra_plot else s.ikona
                        ),
                        contentDescription = null,
                        tint = if (zgjedhur) ngjyra.tertiary else ngjyra.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = s.titulli,
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.3.sp),
                        color = if (zgjedhur) ngjyra.onBackground else ngjyra.onSurfaceVariant
                    )
                }
            }
        }
    }
}
