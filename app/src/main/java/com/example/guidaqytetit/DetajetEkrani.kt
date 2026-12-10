package com.example.guidaqytetit

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Ekrani i detajeve: foto, përshkrim, adresë, orar, telefon,
// butonat "Hap në hartë" e "Telefono" dhe vende të tjera poshtë.
@Composable
fun DetajetEkrani(
    vendi: Vendi,
    eshtePreferuar: Boolean,
    onZemra: () -> Unit,
    onKthehu: () -> Unit,
    onVendiTjeter: (Vendi) -> Unit
) {
    val context = LocalContext.current
    val ngjyra = MaterialTheme.colorScheme
    val numri = vendet.indexOf(vendi) + 1

    // Së pari vendet e së njëjtës kategori, pastaj të tjerat
    val teTjera = (vendet.filter { it != vendi && it.kategoria == vendi.kategoria } +
            vendet.filter { it != vendi && it.kategoria != vendi.kategoria }).take(4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box {
            Image(
                painter = painterResource(vendi.foto),
                contentDescription = vendi.emri,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                ButoniRrumbullak(
                    ikona = R.drawable.ic_kthehu,
                    pershkrimi = "Kthehu te lista",
                    onClick = onKthehu
                )
                Spacer(Modifier.weight(1f))
                ButoniRrumbullak(
                    ikona = R.drawable.ic_shperndaj,
                    pershkrimi = "Shpërndaje",
                    onClick = {
                        val teksti = "${vendi.emri}, ${vendi.adresa}. " +
                                vendi.pershkrimi.substringBefore(". ") + ". (nga Guida Drenas)"
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, teksti)
                        }
                        context.startActivity(Intent.createChooser(intent, "Shpërndaje"))
                    }
                )
                Spacer(Modifier.width(10.dp))
                ButoniRrumbullak(
                    ikona = if (eshtePreferuar) R.drawable.ic_zemra_plot else R.drawable.ic_zemra,
                    pershkrimi = if (eshtePreferuar) "Hiqe nga të preferuarat" else "Shtoje te të preferuarat",
                    onClick = onZemra,
                    ngjyraIkones = if (eshtePreferuar) ngjyra.tertiary else ngjyra.onBackground
                )
            }
        }

        Text(
            text = "Foto: ${vendi.fotoAutori} · Wikimedia Commons",
            style = MaterialTheme.typography.bodySmall,
            color = ngjyra.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = "NR. %02d  ·  %s".format(numri, vendi.kategoria.uppercase()),
                style = MaterialTheme.typography.labelMedium,
                color = ngjyra.tertiary
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = vendi.emri,
                style = MaterialTheme.typography.headlineMedium,
                color = ngjyra.onBackground
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = vendi.pershkrimi,
                style = MaterialTheme.typography.bodyLarge,
                color = ngjyra.onBackground
            )
            Spacer(Modifier.height(26.dp))

            RreshtInfo(ikona = R.drawable.ic_harta, etiketa = "Adresa", vlera = vendi.adresa)
            RreshtInfo(ikona = R.drawable.ic_ora, etiketa = "Orari", vlera = vendi.orari)
            RreshtInfo(ikona = R.drawable.ic_telefoni, etiketa = "Telefoni", vlera = formatoTelefonin(vendi.telefoni))
            Vije()

            Spacer(Modifier.height(26.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // "Hap në hartë" e hap vendin në Google Maps
                Button(
                    onClick = {
                        val uri = Uri.parse("geo:0,0?q=" + Uri.encode(vendi.adresa))
                        try {
                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                        } catch (e: Exception) {
                            Toast.makeText(context, "Nuk u gjet aplikacion për hartë", Toast.LENGTH_SHORT).show()
                        }
                    },
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ngjyra.primary,
                        contentColor = ngjyra.onPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Icon(painterResource(R.drawable.ic_harta), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Hap në hartë")
                }
                // "Telefono" e hap numrin në telefon (nuk e thirr vetë)
                OutlinedButton(
                    onClick = {
                        val uri = Uri.parse("tel:" + vendi.telefoni)
                        context.startActivity(Intent(Intent.ACTION_DIAL, uri))
                    },
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, ngjyra.onBackground),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ngjyra.onBackground),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Icon(painterResource(R.drawable.ic_telefoni), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Telefono")
                }
            }
            Spacer(Modifier.height(36.dp))
            Text(
                text = "MË SHUMË NË DRENAS",
                style = MaterialTheme.typography.labelMedium,
                color = ngjyra.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
        }

        // Vende të tjera, që të vazhdohet shëtitja pa u kthyer te lista
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(teTjera, key = { it.emri }) { tjetri ->
                Column(
                    modifier = Modifier
                        .width(160.dp)
                        .clickable { onVendiTjeter(tjetri) }
                ) {
                    Image(
                        painter = painterResource(tjetri.foto),
                        contentDescription = tjetri.emri,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .clip(RoundedCornerShape(6.dp))
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = tjetri.kategoria.uppercase(),
                        style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
                        color = ngjyra.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = tjetri.emri,
                        style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.sp, lineHeight = 21.sp),
                        color = ngjyra.onBackground,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 20.dp)) {
            TextButton(
                onClick = onKthehu,
                colors = ButtonDefaults.textButtonColors(contentColor = ngjyra.onBackground)
            ) {
                Icon(painterResource(R.drawable.ic_kthehu), contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Kthehu te lista")
            }
        }
    }
}

// Një rresht me informata: ikona, etiketa e vogël dhe vlera
@Composable
private fun RreshtInfo(ikona: Int, etiketa: String, vlera: String) {
    val ngjyra = MaterialTheme.colorScheme
    Column {
        Vije()
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 14.dp)
        ) {
            Icon(
                painter = painterResource(ikona),
                contentDescription = null,
                tint = ngjyra.tertiary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    text = etiketa.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = ngjyra.onSurfaceVariant
                )
                Text(
                    text = vlera,
                    style = MaterialTheme.typography.bodyLarge,
                    color = ngjyra.onBackground
                )
            }
        }
    }
}

// 080013050 -> 0800 13 050 (që të lexohet më lehtë)
fun formatoTelefonin(numri: String): String =
    if (numri.length == 9 && numri.startsWith("0800")) {
        "${numri.substring(0, 4)} ${numri.substring(4, 6)} ${numri.substring(6)}"
    } else {
        numri
    }
