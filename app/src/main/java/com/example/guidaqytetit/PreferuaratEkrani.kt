package com.example.guidaqytetit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

// Skeda "Të preferuarat": vendet që përdoruesi i ka shënuar me zemër
@Composable
fun PreferuaratEkrani(
    preferuarat: List<String>,
    onZemra: (Vendi) -> Unit,
    onVendiClick: (Vendi) -> Unit,
    onShfletoVendet: () -> Unit
) {
    val ngjyra = MaterialTheme.colorScheme
    val lista = vendet.filter { it.emri in preferuarat }

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, top = 20.dp, end = 20.dp, bottom = 32.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    text = "TË RUAJTURAT",
                    style = MaterialTheme.typography.labelMedium,
                    color = ngjyra.tertiary
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Të preferuarat",
                    style = MaterialTheme.typography.displaySmall,
                    color = ngjyra.onBackground
                )
                if (lista.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (lista.size == 1) "1 vend i ruajtur në këtë telefon."
                        else "${lista.size} vende të ruajtura në këtë telefon.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = ngjyra.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(12.dp))
                Vije()
            }
        }

        if (lista.isEmpty()) {
            item {
                Column(modifier = Modifier.padding(top = 36.dp)) {
                    Icon(
                        painter = painterResource(R.drawable.ic_zemra),
                        contentDescription = null,
                        tint = ngjyra.tertiary,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "Ende s'keni ruajtur asnjë vend.",
                        style = MaterialTheme.typography.titleLarge,
                        color = ngjyra.onBackground
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Shtypni zemrën te një vend dhe ai do të ruhet këtu, edhe kur e mbyllni aplikacionin.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = ngjyra.onSurfaceVariant
                    )
                    Spacer(Modifier.height(20.dp))
                    OutlinedButton(
                        onClick = onShfletoVendet,
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, ngjyra.onBackground),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ngjyra.onBackground)
                    ) {
                        Text("Shfleto vendet")
                    }
                }
            }
        } else {
            items(lista, key = { it.emri }) { vendi ->
                KartaVendit(
                    vendi = vendi,
                    eshtePreferuar = true,
                    onZemra = { onZemra(vendi) },
                    onClick = { onVendiClick(vendi) }
                )
            }
        }
    }
}
