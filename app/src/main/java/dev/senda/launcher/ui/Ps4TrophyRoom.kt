package dev.senda.launcher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.senda.launcher.data.Ps4Activity

/**
 * Counters Aura itself recorded on this device. They are not PSN trophies and never leave the phone.
 */
@Composable
internal fun Ps4TrophyRoom(activity: Ps4Activity, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Sala de trofeos", fontWeight = FontWeight.Light) },
        text = {
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Ps4ChromeIcon("trophy", Modifier.size(34.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Nivel ${
                            activity.tier.toString().padStart(2, '0')
                        }", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Light)
                        Text(
                            if (activity.launches == 0) "Aún sin aperturas registradas"
                            else "Faltan ${activity.toNextTier} aperturas para el siguiente nivel",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                LinearProgressIndicator(
                    progress = { activity.progress },
                    modifier = Modifier.fillMaxWidth().height(6.dp),
                )
                Ps4TrophyCounter("Aperturas", activity.launches)
                Ps4TrophyCounter("Apps distintas", activity.distinctApps)
                Ps4TrophyCounter("Días con actividad", activity.activeDays)
                Ps4TrophyCounter("Favoritas", activity.favorites)
                Ps4TrophyCounter("Centro rápido abierto", activity.quickCenterOpens)
                Text(
                    "Aura cuenta aquí lo que ocurre en este teléfono. No son trofeos de PSN ni datos de una cuenta de PlayStation.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = { TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = 48.dp)) { Text("Cerrar") } },
    )
}

@Composable
private fun Ps4TrophyCounter(label: String, value: Int) {
    Row(Modifier.fillMaxWidth().heightIn(min = 40.dp)
        .clip(RoundedCornerShape(3.dp))
        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = .45f))
        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = .35f), RoundedCornerShape(3.dp))
        .padding(horizontal = 12.dp, vertical = 8.dp)
        .semantics { contentDescription = "$label: $value" },
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text("$value", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Light)
    }
}
