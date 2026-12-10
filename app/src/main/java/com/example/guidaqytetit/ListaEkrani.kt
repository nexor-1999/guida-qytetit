package com.example.guidaqytetit

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

const val TE_GJITHA = "Të gjitha"

// Skeda "Vendet": hyrja, kërkimi, filtri sipas kategorisë dhe lista me 8 vendet
@Composable
fun ListaEkrani(
    emriPerdoruesit: String,
    filtri: String,
    onFiltri: (String) -> Unit,
    kerkimi: String,
    onKerkimi: (String) -> Unit,
    preferuarat: List<String>,
    onZemra: (Vendi) -> Unit,
    listState: LazyListState,
    onVendiClick: (Vendi) -> Unit
) {
    val ngjyra = MaterialTheme.colorScheme
    val focusManager = LocalFocusManager.current
    val kategorite = listOf(TE_GJITHA) + vendet.map { it.kategoria }.distinct()

    // Së pari filtri, pastaj kërkimi (në emër, kategori ose përshkrim)
    val fjala = kerkimi.trim()
    val shfaqura = vendet
        .filter { filtri == TE_GJITHA || it.kategoria == filtri }
        .filter {
            fjala.isEmpty() ||
                    it.emri.contains(fjala, ignoreCase = true) ||
                    it.kategoria.contains(fjala, ignoreCase = true) ||
                    it.pershkrimi.contains(fjala, ignoreCase = true)
        }

    LazyColumn(
        state = listState,
        contentPadding = PaddingValues(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 32.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(top = 8.dp, bottom = 22.dp)) {
                KokaDrenas()
            }
        }

        item {
            Column(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(
                    text = "MIRË SE ERDHE, ${emriPerdoruesit.uppercase()}",
                    style = MaterialTheme.typography.labelMedium,
                    color = ngjyra.tertiary
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Tetë vende për t'i parë në zemër të Drenicës",
                    style = MaterialTheme.typography.displaySmall,
                    color = ngjyra.onBackground
                )
                Spacer(Modifier.height(18.dp))
                Image(
                    painter = painterResource(R.drawable.hero_drenas),
                    contentDescription = "Guri i Plakës dhe lumi Drenica nga lart",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(6.dp))
                )
                Text(
                    text = "Guri i Plakës dhe lumi Drenica, nga lart. Foto: SUHEJLO · CC BY 4.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = ngjyra.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Drenasi shtrihet mes malit të Çiçavicës në lindje dhe kodrave të Drenicës. " +
                            "Nga kalatë e lashta te liqeni i Vasilevës, ja çka ia vlen të shihet.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = ngjyra.onBackground
                )
            }
        }

        // Kërkimi
        item {
            FushaTeksti(
                vlera = kerkimi,
                onVlera = onKerkimi,
                etiketa = "Kërko një vend",
                ikona = R.drawable.ic_kerko,
                veprimi = ImeAction.Search,
                onVeprimi = { focusManager.clearFocus() },
                ikonaDjathtas = if (kerkimi.isNotEmpty()) {
                    {
                        IconButton(onClick = { onKerkimi("") }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_mbyll),
                                contentDescription = "Fshije kërkimin",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                } else null,
                modifier = Modifier.padding(bottom = 14.dp)
            )
        }

        // Filtri sipas kategorisë (shtesë nga Hapi 10)
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(kategorite) { k ->
                    Etiketa(teksti = k, zgjedhur = k == filtri, onClick = { onFiltri(k) })
                }
            }
        }

        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 22.dp, bottom = 4.dp)
            ) {
                Text(
                    text = if (shfaqura.size == 1) "1 VEND" else "${shfaqura.size} VENDE",
                    style = MaterialTheme.typography.labelMedium,
                    color = ngjyra.onSurfaceVariant
                )
                Spacer(Modifier.width(12.dp))
                Vije(modifier = Modifier.weight(1f))
            }
        }

        items(shfaqura, key = { it.emri }) { vendi ->
            KartaVendit(
                vendi = vendi,
                eshtePreferuar = vendi.emri in preferuarat,
                onZemra = { onZemra(vendi) },
                onClick = { onVendiClick(vendi) }
            )
        }

        if (shfaqura.isEmpty()) {
            item {
                Text(
                    text = "Asnjë vend nuk përputhet me kërkimin. Provoni një fjalë tjetër ose zgjidhni \"$TE_GJITHA\".",
                    style = MaterialTheme.typography.bodyLarge,
                    color = ngjyra.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 28.dp)
                )
            }
        }

        item {
            Text(
                text = "Fotot janë nga Wikimedia Commons, me licenca të lira. " +
                        "Emri i autorit shënohet te faqja e çdo vendi.",
                style = MaterialTheme.typography.bodySmall,
                color = ngjyra.onSurfaceVariant,
                modifier = Modifier.padding(top = 28.dp)
            )
        }
    }
}
