package de.fisch981.minimallauncher.ui

import android.content.Context
import android.content.pm.LauncherApps
import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import de.fisch981.minimallauncher.data.model.AppItem
import de.fisch981.minimallauncher.data.nova.ImportedIconStore
import de.fisch981.minimallauncher.data.repository.FavoritesRepository
import de.fisch981.minimallauncher.data.repository.IconPackManager
import de.fisch981.minimallauncher.ui.theme.AppLanguage
import de.fisch981.minimallauncher.ui.theme.BorderDark
import de.fisch981.minimallauncher.ui.theme.DarkSurface
import de.fisch981.minimallauncher.ui.theme.EnglishStrings
import de.fisch981.minimallauncher.ui.theme.GermanStrings
import de.fisch981.minimallauncher.ui.theme.GrayLight
import de.fisch981.minimallauncher.ui.theme.GrayMedium
import de.fisch981.minimallauncher.ui.theme.LocalAppStrings
import de.fisch981.minimallauncher.ui.theme.MinimalLauncherTheme
import de.fisch981.minimallauncher.ui.theme.PureBlack
import de.fisch981.minimallauncher.ui.theme.PureWhite
import kotlinx.coroutines.launch
import java.util.Locale

class PinShortcutActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            finish()
            return
        }

        val launcherApps = getSystemService(Context.LAUNCHER_APPS_SERVICE) as? LauncherApps
        if (launcherApps == null) {
            Toast.makeText(this, "LauncherApps unavailable", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val request = try {
            launcherApps.getPinItemRequest(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Pin request error: ${e.javaClass.simpleName}", Toast.LENGTH_SHORT).show()
            null
        }

        if (request == null ||
            !request.isValid ||
            request.requestType != LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT
        ) {
            Toast.makeText(
                this,
                "Invalid shortcut pin request (null=${request == null})",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        val shortcutInfo = request.shortcutInfo
        if (shortcutInfo == null) {
            Toast.makeText(this, "ShortcutInfo missing", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val originalLabel = shortcutInfo.shortLabel?.toString()?.takeIf { it.isNotBlank() }
            ?: shortcutInfo.longLabel?.toString()?.takeIf { it.isNotBlank() }
            ?: shortcutInfo.id

        val sourceAppLabel = try {
            val appInfo = packageManager.getApplicationInfo(shortcutInfo.`package`, 0)
            packageManager.getApplicationLabel(appInfo).toString()
        } catch (_: Exception) {
            shortcutInfo.`package`
        }

        val previewIcon: Bitmap? = try {
            val iconPackManager = IconPackManager(applicationContext, ImportedIconStore(applicationContext))
            val drawable = try {
                launcherApps.getShortcutIconDrawable(shortcutInfo, 0)
            } catch (_: Exception) {
                null
            }
            if (drawable != null) {
                iconPackManager.drawableToMonochromeBitmap(drawable, isAlreadyLines = false)
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }

        val favoritesRepository = FavoritesRepository(applicationContext)
        val systemDefaultStrings = if (Locale.getDefault().language.equals("de", ignoreCase = true)) {
            GermanStrings
        } else {
            EnglishStrings
        }

        val activityName = AppItem.shortcutActivityName(shortcutInfo.id)
        val componentKey = "${shortcutInfo.`package`}/$activityName"
        val shortcutKey = "$componentKey#${shortcutInfo.userHandle.hashCode()}"

        setContent {
            val appLanguage by favoritesRepository.appLanguageFlow.collectAsState(initial = AppLanguage.SYSTEM)
            val strings = when (appLanguage) {
                AppLanguage.DE -> GermanStrings
                AppLanguage.EN -> EnglishStrings
                AppLanguage.SYSTEM -> systemDefaultStrings
            }
            MinimalLauncherTheme {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    PinShortcutDialogContent(
                        initialName = originalLabel,
                        sourceAppLabel = sourceAppLabel,
                        icon = previewIcon,
                        onCancel = { finish() },
                        onConfirm = { chosenName, addToFavorites ->
                            val accepted = try {
                                request.accept()
                            } catch (e: Exception) {
                                Toast.makeText(
                                    applicationContext,
                                    "Accept failed: ${e.javaClass.simpleName}",
                                    Toast.LENGTH_SHORT
                                ).show()
                                false
                            }
                            if (accepted) {
                                val trimmedName = chosenName.trim()
                                lifecycleScope.launch {
                                    if (trimmedName.isNotEmpty() && trimmedName != originalLabel) {
                                        favoritesRepository.setCustomAppName(
                                            appKey = shortcutKey,
                                            componentKey = componentKey,
                                            packageName = null,
                                            customName = trimmedName
                                        )
                                    }
                                    if (addToFavorites) {
                                        favoritesRepository.addFavorite(shortcutKey)
                                    }
                                    Toast.makeText(
                                        applicationContext,
                                        strings.pinShortcutAddedToast,
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    finish()
                                }
                            } else {
                                finish()
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PinShortcutDialogContent(
    initialName: String,
    sourceAppLabel: String,
    icon: Bitmap?,
    onCancel: () -> Unit,
    onConfirm: (name: String, addToFavorites: Boolean) -> Unit
) {
    val strings = LocalAppStrings.current
    var name by remember { mutableStateOf(initialName) }
    var addToFavorites by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .clickable(onClick = onCancel)
            .imePadding()
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkSurface, RoundedCornerShape(16.dp))
                .border(1.dp, BorderDark, RoundedCornerShape(16.dp))
                .clickable(enabled = false, onClick = {})
                .padding(24.dp)
        ) {
            Text(
                text = strings.pinShortcutTitle,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PureWhite
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                val bitmap = remember(icon) { icon?.takeIf { !it.isRecycled }?.asImageBitmap() }
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap,
                        contentDescription = name,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                }
                Column {
                    Text(
                        text = name.ifBlank { initialName },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = PureWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = sourceAppLabel,
                        fontSize = 12.sp,
                        color = GrayMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                singleLine = true,
                label = { Text(text = strings.pinShortcutNameLabel, color = GrayMedium) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = PureWhite,
                    unfocusedTextColor = PureWhite,
                    focusedBorderColor = PureWhite,
                    unfocusedBorderColor = BorderDark,
                    cursorColor = PureWhite,
                    focusedContainerColor = PureBlack,
                    unfocusedContainerColor = PureBlack
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { addToFavorites = !addToFavorites }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = addToFavorites,
                    onCheckedChange = { addToFavorites = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = PureWhite,
                        uncheckedColor = GrayMedium,
                        checkmarkColor = PureBlack
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.pinShortcutAddToFavorites,
                    fontSize = 14.sp,
                    color = GrayLight
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onCancel) {
                    Text(text = strings.cancel, color = GrayLight)
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = { onConfirm(name, addToFavorites) }) {
                    Text(
                        text = strings.pinShortcutAddAction,
                        color = PureWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
