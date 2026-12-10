package com.example.guidaqytetit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Pjesë të vogla që përdoren në disa ekrane

// Logoja me emrin DRENAS
@Composable
fun KokaDrenas(nentitulli: String = "UDHËRRËFYES I QYTETIT") {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(R.drawable.logo_drenas),
            contentDescription = "Logoja e guidës",
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(10.dp))
        )
        Spacer(Modifier.width(14.dp))
        Column {
            Text(
                text = "DRENAS",
                style = MaterialTheme.typography.titleLarge.copy(letterSpacing = 3.sp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = nentitulli,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Vija e hollë ndarëse
@Composable
fun Vije(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.colorScheme.outlineVariant)
    )
}

// Buton i vogël në formë kapsule (filtrat, tema)
@Composable
fun Etiketa(teksti: String, zgjedhur: Boolean, onClick: () -> Unit) {
    val ngjyra = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(50)
    Text(
        text = teksti,
        style = MaterialTheme.typography.labelLarge,
        color = if (zgjedhur) ngjyra.background else ngjyra.onBackground,
        modifier = Modifier
            .clip(forma)
            .background(if (zgjedhur) ngjyra.onBackground else Color.Transparent)
            .border(1.dp, ngjyra.onBackground, forma)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    )
}

// Butoni i rrumbullakët mbi foto (kthehu / zemra / shpërndaje)
@Composable
fun ButoniRrumbullak(
    ikona: Int,
    pershkrimi: String,
    onClick: () -> Unit,
    ngjyraIkones: Color = MaterialTheme.colorScheme.onBackground
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.92f))
            .clickable(onClick = onClick)
    ) {
        Icon(
            painter = painterResource(ikona),
            contentDescription = pershkrimi,
            tint = ngjyraIkones,
            modifier = Modifier.size(22.dp)
        )
    }
}

// Fushë teksti me stilin e guidës (përdoret te hyrja dhe te kërkimi)
@Composable
fun FushaTeksti(
    vlera: String,
    onVlera: (String) -> Unit,
    etiketa: String,
    ikona: Int,
    modifier: Modifier = Modifier,
    tastiera: KeyboardType = KeyboardType.Text,
    veprimi: ImeAction = ImeAction.Next,
    onVeprimi: () -> Unit = {},
    fshehur: Boolean = false,
    ikonaDjathtas: (@Composable () -> Unit)? = null
) {
    val ngjyra = MaterialTheme.colorScheme
    OutlinedTextField(
        value = vlera,
        onValueChange = onVlera,
        label = { Text(etiketa) },
        leadingIcon = {
            Icon(painter = painterResource(ikona), contentDescription = null, modifier = Modifier.size(20.dp))
        },
        trailingIcon = ikonaDjathtas,
        singleLine = true,
        visualTransformation = if (fshehur) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = tastiera, imeAction = veprimi),
        keyboardActions = KeyboardActions(
            onDone = { onVeprimi() },
            onSearch = { onVeprimi() }
        ),
        shape = RoundedCornerShape(6.dp),
        textStyle = MaterialTheme.typography.bodyLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = ngjyra.onBackground,
            unfocusedTextColor = ngjyra.onBackground,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            cursorColor = ngjyra.tertiary,
            focusedBorderColor = ngjyra.onBackground,
            unfocusedBorderColor = ngjyra.outlineVariant,
            focusedLabelColor = ngjyra.onBackground,
            unfocusedLabelColor = ngjyra.onSurfaceVariant,
            focusedLeadingIconColor = ngjyra.tertiary,
            unfocusedLeadingIconColor = ngjyra.onSurfaceVariant,
            focusedTrailingIconColor = ngjyra.onBackground,
            unfocusedTrailingIconColor = ngjyra.onSurfaceVariant
        ),
        modifier = modifier.fillMaxWidth()
    )
}

// Një vend në listë: foto, numri, kategoria, emri dhe fjalia e parë e përshkrimit
@Composable
fun KartaVendit(
    vendi: Vendi,
    eshtePreferuar: Boolean,
    onZemra: () -> Unit,
    onClick: () -> Unit
) {
    val ngjyra = MaterialTheme.colorScheme
    val numri = vendet.indexOf(vendi) + 1

    Column {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(vertical = 20.dp)
        ) {
            Image(
                painter = painterResource(vendi.foto),
                contentDescription = vendi.emri,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(6.dp))
            )
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = "%02d".format(numri),
                    style = MaterialTheme.typography.titleLarge,
                    color = ngjyra.tertiary,
                    modifier = Modifier.width(44.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = vendi.kategoria.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = ngjyra.onSurfaceVariant
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = vendi.emri,
                        style = MaterialTheme.typography.titleLarge,
                        color = ngjyra.onBackground
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = vendi.pershkrimi.substringBefore(". ") + ".",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ngjyra.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(onClick = onZemra) {
                    Icon(
                        painter = painterResource(
                            if (eshtePreferuar) R.drawable.ic_zemra_plot else R.drawable.ic_zemra
                        ),
                        contentDescription = if (eshtePreferuar) "Hiqe nga të preferuarat" else "Shtoje te të preferuarat",
                        tint = if (eshtePreferuar) ngjyra.tertiary else ngjyra.onBackground
                    )
                }
            }
        }
        Vije()
    }
}
