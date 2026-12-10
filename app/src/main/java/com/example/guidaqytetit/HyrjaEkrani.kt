package com.example.guidaqytetit

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ekrani i hyrjes: "Hyr" për ata që kanë llogari, "Regjistrohu" për të rinjtë.
@Composable
fun HyrjaEkrani(llogaria: Llogaria, onHyri: () -> Unit) {
    var regjistrim by rememberSaveable { mutableStateOf(false) }
    var emri by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var fjalekalimi by rememberSaveable { mutableStateOf("") }
    var perserit by rememberSaveable { mutableStateOf("") }
    var shfaqFjalekalimin by remember { mutableStateOf(false) }
    var gabimi by remember { mutableStateOf<String?>(null) }
    val ngjyra = MaterialTheme.colorScheme
    val focusManager = LocalFocusManager.current

    // Kontrollon fushat dhe, nëse janë në rregull, e hyn ose e regjistron përdoruesin
    fun dergo() {
        focusManager.clearFocus()
        val e = email.trim()
        gabimi = when {
            regjistrim && emri.trim().length < 2 -> "Shkruani emrin tuaj."
            !Patterns.EMAIL_ADDRESS.matcher(e).matches() -> "Email-i nuk duket i saktë."
            fjalekalimi.length < 6 -> "Fjalëkalimi duhet të ketë së paku 6 shenja."
            regjistrim && fjalekalimi != perserit -> "Fjalëkalimet nuk përputhen."
            regjistrim -> llogaria.regjistro(emri, e, fjalekalimi)
            !llogaria.hyr(e, fjalekalimi) -> "Email-i ose fjalëkalimi është gabim."
            else -> null
        }
        if (gabimi == null) onHyri()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ngjyra.background)
            .systemBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(20.dp))
        KokaDrenas()
        Spacer(Modifier.height(24.dp))

        Image(
            painter = painterResource(R.drawable.guri_plakes),
            contentDescription = "Guri i Plakës",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(6.dp))
        )
        Spacer(Modifier.height(24.dp))

        Text(
            text = if (regjistrim) "Krijo një llogari" else "Mirë se vini",
            style = MaterialTheme.typography.displaySmall,
            color = ngjyra.onBackground
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = if (regjistrim) {
                "Ruani vendet që ju pëlqejnë dhe i gjeni shpejt sa herë e hapni guidën."
            } else {
                "Hyni për të parë guidën dhe vendet që keni ruajtur."
            },
            style = MaterialTheme.typography.bodyLarge,
            color = ngjyra.onSurfaceVariant
        )
        Spacer(Modifier.height(22.dp))

        // "Hyr" / "Regjistrohu"
        Row {
            SkedaHyrjes("Hyr", aktive = !regjistrim) {
                regjistrim = false
                gabimi = null
            }
            Spacer(Modifier.width(28.dp))
            SkedaHyrjes("Regjistrohu", aktive = regjistrim) {
                regjistrim = true
                gabimi = null
            }
        }
        Vije()
        Spacer(Modifier.height(20.dp))

        if (regjistrim) {
            FushaTeksti(
                vlera = emri,
                onVlera = { emri = it },
                etiketa = "Emri",
                ikona = R.drawable.ic_profili
            )
            Spacer(Modifier.height(12.dp))
        }

        FushaTeksti(
            vlera = email,
            onVlera = { email = it },
            etiketa = "Email",
            ikona = R.drawable.ic_email,
            tastiera = KeyboardType.Email
        )
        Spacer(Modifier.height(12.dp))

        FushaTeksti(
            vlera = fjalekalimi,
            onVlera = { fjalekalimi = it },
            etiketa = "Fjalëkalimi",
            ikona = R.drawable.ic_dryni,
            tastiera = KeyboardType.Password,
            veprimi = if (regjistrim) ImeAction.Next else ImeAction.Done,
            onVeprimi = { dergo() },
            fshehur = !shfaqFjalekalimin,
            ikonaDjathtas = {
                IconButton(onClick = { shfaqFjalekalimin = !shfaqFjalekalimin }) {
                    Icon(
                        painter = painterResource(
                            if (shfaqFjalekalimin) R.drawable.ic_syri_mbyllur else R.drawable.ic_syri
                        ),
                        contentDescription = if (shfaqFjalekalimin) "Fshihe fjalëkalimin" else "Shfaqe fjalëkalimin"
                    )
                }
            }
        )

        if (regjistrim) {
            Spacer(Modifier.height(12.dp))
            FushaTeksti(
                vlera = perserit,
                onVlera = { perserit = it },
                etiketa = "Përsërite fjalëkalimin",
                ikona = R.drawable.ic_dryni,
                tastiera = KeyboardType.Password,
                veprimi = ImeAction.Done,
                onVeprimi = { dergo() },
                fshehur = !shfaqFjalekalimin
            )
        }

        // Mesazhi i gabimit
        gabimi?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                color = ngjyra.tertiary,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(Modifier.height(22.dp))
        Button(
            onClick = { dergo() },
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ngjyra.primary,
                contentColor = ngjyra.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(if (regjistrim) "Krijo llogarinë" else "Hyr")
        }

        Spacer(Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            TextButton(
                onClick = {
                    llogaria.hyrSiMysafir()
                    onHyri()
                },
                colors = ButtonDefaults.textButtonColors(contentColor = ngjyra.onBackground)
            ) {
                Text("Vazhdo si mysafir")
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = "Llogaria ruhet vetëm në këtë telefon. Aplikacioni nuk dërgon asnjë të dhënë në internet.",
            style = MaterialTheme.typography.bodySmall,
            color = ngjyra.onSurfaceVariant
        )
        Spacer(Modifier.height(28.dp))
    }
}

// Titulli "Hyr" ose "Regjistrohu" me vijë poshtë kur është aktiv
@Composable
private fun SkedaHyrjes(teksti: String, aktive: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = teksti,
            style = MaterialTheme.typography.titleMedium,
            color = if (aktive) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .width(28.dp)
                .height(2.dp)
                .background(if (aktive) MaterialTheme.colorScheme.tertiary else Color.Transparent)
        )
    }
}
