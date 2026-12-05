package ru.plumsoftware.focusstudio.ui.screen

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import ru.plumsoftware.focusstudio.R

private val SheetBackground = Color(0xFF211E30)
private val CardBackground = Color(0xFF2C283D)
private val RowBackground = Color(0xFF38334B)
private val ChannelBorder = Color(0xFF4B445E)
private val MutedText = Color(0xFFD0C9DE)
private val Accent = Color(0xFFB69AFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelsBottomSheet(onDismiss: () -> Unit, onNeverShow: () -> Unit) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = SheetBackground,
        contentColor = Color.White,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Временный ресурс: заменить изображением рупора, не меняя размеры блока.
            Box(
                modifier = Modifier.size(100.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_channels_announcement_1),
                    contentDescription = null,
                    modifier = Modifier.size(96.dp),
                    tint = Color.Unspecified
                )
            }
            Text(
                text = stringResource(R.string.channels_subscribe_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.channels_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MutedText,
                textAlign = TextAlign.Center
            )
            ChannelButtons()
            TextButton(onClick = onNeverShow, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.channels_never_show),
                    color = Accent,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
fun ChannelsSettingsCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = CardBackground,
        border = BorderStroke(1.dp, ChannelBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(R.string.channels_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = stringResource(R.string.channels_description),
                style = MaterialTheme.typography.bodySmall,
                color = MutedText
            )
            ChannelButtons()
        }
    }
}

@Composable
private fun ChannelButtons() {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ChannelButton(
            name = "MAX",
            subtitle = stringResource(R.string.channels_open_max),
            iconRes = R.drawable.ic_channel_max,
            colors = listOf(Color(0xFF7652FF), Color(0xFF297DFF)),
            onClick = {
                openChannel(context, context.getString(R.string.channel_max_url), listOf("ru.oneme.app"))
            }
        )
        ChannelButton(
            name = "Telegram",
            subtitle = stringResource(R.string.channels_open_telegram),
            iconRes = R.drawable.ic_channel_telegram,
            colors = listOf(Color(0xFF35B9F5), Color(0xFF168BD1)),
            onClick = {
                openChannel(context, context.getString(R.string.channel_telegram_url),
                    listOf("org.telegram.messenger", "org.telegram.messenger.web"))
            }
        )
    }
}

@Composable
private fun ChannelButton(
    name: String,
    subtitle: String,
    iconRes: Int,
    colors: List<Color>,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = RowBackground,
        border = BorderStroke(1.dp, ChannelBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier.size(44.dp).background(
                    Brush.linearGradient(colors), RoundedCornerShape(13.dp)
                ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(29.dp),
                    tint = Color.White
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(name, color = Color.White, style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = MutedText, style = MaterialTheme.typography.bodySmall)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MutedText)
        }
    }
}

/** Сначала пробуем установленный клиент, затем обычную HTTPS-ссылку. */
private fun openChannel(context: Context, url: String, packages: List<String>) {
    if (url.isBlank()) {
        Toast.makeText(context, R.string.channels_link_unavailable, Toast.LENGTH_SHORT).show()
        return
    }
    val uri = url.toUri()
    fun tryOpen(packageName: String?): Boolean = try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            if (packageName != null) setPackage(packageName)
        })
        true
    } catch (_: ActivityNotFoundException) {
        false
    } catch (_: SecurityException) {
        false
    }
    if (packages.any { tryOpen(it) }) return
    if (!tryOpen(null)) {
        Toast.makeText(context, R.string.channels_link_unavailable, Toast.LENGTH_SHORT).show()
    }
}
