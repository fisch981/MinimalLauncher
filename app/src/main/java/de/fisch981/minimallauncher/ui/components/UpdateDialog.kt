package de.fisch981.minimallauncher.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import de.fisch981.minimallauncher.data.update.AppUpdateUiState
import de.fisch981.minimallauncher.ui.theme.BorderDark
import de.fisch981.minimallauncher.ui.theme.DarkSurface
import de.fisch981.minimallauncher.ui.theme.DarkSurfaceVariant
import de.fisch981.minimallauncher.ui.theme.GrayLight
import de.fisch981.minimallauncher.ui.theme.GrayMedium
import de.fisch981.minimallauncher.ui.theme.LocalAppStrings
import de.fisch981.minimallauncher.ui.theme.PureBlack
import de.fisch981.minimallauncher.ui.theme.PureWhite
import kotlin.math.roundToInt

@Composable
fun UpdateDialog(
    updateState: AppUpdateUiState,
    onInstallClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val release = updateState.availableRelease ?: return
    val strings = LocalAppStrings.current

    Dialog(
        onDismissRequest = { if (!updateState.isDownloading) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(DarkSurface)
                .border(1.dp, BorderDark, RoundedCornerShape(14.dp))
                .padding(20.dp)
        ) {
            Text(
                text = strings.updateDialogTitle(release.versionName),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PureWhite
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = strings.updateDialogCurrent(updateState.currentVersionName),
                fontSize = 12.sp,
                color = GrayMedium
            )

            if (updateState.isApkDownloaded && !updateState.isDownloading) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = strings.updateDialogReadyHint,
                    fontSize = 12.sp,
                    color = GrayLight
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurfaceVariant)
                    .padding(12.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = release.releaseNotes.ifBlank { strings.updateDialogNoNotes },
                    fontSize = 13.sp,
                    color = GrayLight,
                    lineHeight = 18.sp
                )
            }

            if (updateState.isDownloading) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = strings.updateDialogDownloadingLabel,
                    fontSize = 12.sp,
                    color = GrayLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                val progress = updateState.downloadProgress
                if (progress != null) {
                    LinearProgressIndicator(
                        progress = { progress.coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth(),
                        color = PureWhite,
                        trackColor = DarkSurfaceVariant
                    )
                } else {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = PureWhite,
                        trackColor = DarkSurfaceVariant
                    )
                }
            }

            if (!updateState.lastError.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.updateErrorLabel(updateState.lastError),
                    fontSize = 12.sp,
                    color = GrayLight
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onDismiss,
                    enabled = !updateState.isDownloading,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = strings.updateDialogLaterAction,
                        color = GrayMedium,
                        fontSize = 13.sp,
                        maxLines = 1,
                        softWrap = false
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = onInstallClick,
                    enabled = !updateState.isDownloading,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PureWhite,
                        contentColor = PureBlack,
                        disabledContainerColor = DarkSurfaceVariant,
                        disabledContentColor = GrayMedium
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    ProgressButtonContent(
                        isLoading = updateState.isDownloading,
                        label = if (updateState.isApkDownloaded) {
                            strings.updateDialogInstallAction
                        } else {
                            strings.updateDialogDownloadInstallAction
                        },
                        progress = updateState.downloadProgress,
                        loadingLabel = updateState.downloadProgress?.let { "${(it * 100).roundToInt()}%" },
                        spinnerColor = PureWhite,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
