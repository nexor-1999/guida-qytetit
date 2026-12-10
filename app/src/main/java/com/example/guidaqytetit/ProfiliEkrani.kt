package com.example.guidaqytetit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

// Skeda "Profili": kush është i kyçur, disa numra, tema dhe dalja nga llogaria
@Composable
fun ProfiliEkrani(
    emri: String,
    email: String,
    numriPreferuarave: Int,
    tema: String,
    onTema: (String) -> Unit,
    onDil: () -> Unit
) {
    val ngjyra = MaterialTheme.colorScheme
    val eshteMysafir = email == MYSAFIR

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Text(
            text = "PROFILI",
            style = MaterialTheme.typography.labelMedium,
            color = ngjyra.tertiary
        )
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Rrethi me shkronjën e parë të emrit
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(ngjyra.primary)
            ) {
                Text(
                    text = emri.take(1).uppercase(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = ngjyra.onPrimary
                )
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = emri,
                    style = MaterialTheme.typography.headlineMedium,
                    color = ngjyra.onBackground
                )
                Text(
                    text = if (eshteMysafir) "Po e përdorni guidën si mysafir" else email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ngjyra.onSurfaceVariant
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            KutiNumri(
                numri = "$numriPreferuarave",
                teksti = "të preferuara",
                modifier = Modifier.weight(1f)
            )
            KutiNumri(
                numri = "${vendet.size}",
                teksti = "vende në guidë",
                modifier = Modifier.weight(1f)
            )
            KutiNumri(
                numri = "${vendet.map { it.kategoria }.distinct().size}",
                teksti = "kategori",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(30.dp))
        Titull("TEMA")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Etiketa("Automatike", zgjedhur = tema == TEMA_AUTO) { onTema(TEMA_AUTO) }
            Etiketa("E çelët", zgjedhur = tema == TEMA_CELET) { onTema(TEMA_CELET) }
            Etiketa("E errët", zgjedhur = tema == TEMA_ERRET) { onTema(TEMA_ERRET) }
        }
        Text(
            text = "\"Automatike\" ndjek temën e telefonit.",
            style = MaterialTheme.typography.bodySmall,
            color = ngjyra.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(Modifier.height(30.dp))
        Titull("RRETH GUIDËS")
        Text(
            text = "Guida Drenas është projekt shkollor, i bërë me Kotlin dhe Jetpack Compose. " +
                    "Të gjitha të dhënat janë brenda aplikacionit, ndaj punon edhe pa internet.",
            style = MaterialTheme.typography.bodyLarge,
            color = ngjyra.onBackground
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Fotot: Wikimedia Commons, me licenca të lira. Fontet: Young Serif dhe Karla (Google Fonts).",
            style = MaterialTheme.typography.bodySmall,
            color = ngjyra.onSurfaceVariant
        )

        Spacer(Modifier.height(30.dp))
        Vije()
        Spacer(Modifier.height(20.dp))

        if (eshteMysafir) {
            // Mysafiri mund të krijojë llogari (kthehet te ekrani i hyrjes)
            Button(
                onClick = onDil,
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ngjyra.primary,
                    contentColor = ngjyra.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Krijo llogari ose hyr")
            }
        } else {
            OutlinedButton(
                onClick = onDil,
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.dp, ngjyra.onBackground),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = ngjyra.onBackground),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_dil),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Dil nga llogaria")
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = "Versioni 1.0",
            style = MaterialTheme.typography.bodySmall,
            color = ngjyra.onSurfaceVariant
        )
    }
}

@Composable
private fun Titull(teksti: String) {
    Text(
        text = teksti,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

// Kuti e vogël me një numër të madh dhe tekst poshtë
@Composable
private fun KutiNumri(numri: String, teksti: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(6.dp))
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {
        Text(
            text = numri,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.tertiary
        )
        Text(
            text = teksti,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
