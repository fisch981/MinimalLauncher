package de.fisch981.minimallauncher

import androidx.compose.runtime.CompositionLocalProvider
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import de.fisch981.minimallauncher.data.model.HomeGestureAction
import de.fisch981.minimallauncher.data.model.ScrollerSide
import de.fisch981.minimallauncher.data.update.AppUpdateUiState
import de.fisch981.minimallauncher.ui.screens.HomeAppsSubScreenContent
import de.fisch981.minimallauncher.ui.screens.IconsWaveSubScreenContent
import de.fisch981.minimallauncher.ui.screens.SettingsOverviewContent
import de.fisch981.minimallauncher.ui.screens.SystemBackupSubScreenContent
import de.fisch981.minimallauncher.ui.theme.AppLanguage
import de.fisch981.minimallauncher.ui.theme.GermanStrings
import de.fisch981.minimallauncher.ui.theme.LocalAppStrings
import de.fisch981.minimallauncher.ui.theme.MinimalLauncherTheme
import org.junit.Assume
import org.junit.Rule
import org.junit.Test

class SettingsScreenshotsTest {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_6,
        theme = "android:Theme.Material.NoActionBar"
    )

    private fun assumeRecordOrExistingSnapshots() {
        val isRecording = System.getProperty("paparazzi.test.record") == "true"
        Assume.assumeTrue("Run via recordPaparazziDebug to regenerate screenshots", isRecording)
    }

    @Test
    fun settings_overview() {
        assumeRecordOrExistingSnapshots()
        paparazzi.snapshot {
            MinimalLauncherTheme {
                CompositionLocalProvider(LocalAppStrings provides GermanStrings) {
                    SettingsOverviewContent(
                        versionName = BuildConfig.VERSION_NAME,
                        onClose = {},
                        onSelectCategory = {}
                    )
                }
            }
        }
    }

    @Test
    fun settings_home_gestures() {
        assumeRecordOrExistingSnapshots()
        paparazzi.snapshot {
            MinimalLauncherTheme {
                CompositionLocalProvider(LocalAppStrings provides GermanStrings) {
                    HomeAppsSubScreenContent(
                        favoriteCount = 6,
                        showRecentApps = true,
                        hiddenCount = 11,
                        showBottomActions = false,
                        appLongPressDelayMs = 1000,
                        drawerAutoReturnSeconds = 15,
                        homeSwipeDownAction = HomeGestureAction.EXPAND_NOTIFICATIONS,
                        homeSwipeUpAction = HomeGestureAction.SEARCH,
                        homeDoubleTapAction = HomeGestureAction.NONE,
                        onBack = {}
                    )
                }
            }
        }
    }

    @Test
    fun settings_icons_wave() {
        assumeRecordOrExistingSnapshots()
        paparazzi.snapshot {
            MinimalLauncherTheme {
                CompositionLocalProvider(LocalAppStrings provides GermanStrings) {
                    IconsWaveSubScreenContent(
                        showAppIcons = true,
                        isLinesInstalled = true,
                        smoothWaveScroll = true,
                        smoothWaveShift = true,
                        scrollerSide = ScrollerSide.LEFT,
                        waveIdleAlphaPercent = 40,
                        waveCustomHeightEnabled = true,
                        waveHeightPercent = 70,
                        onBack = {}
                    )
                }
            }
        }
    }

    @Test
    fun settings_system_updates() {
        assumeRecordOrExistingSnapshots()
        paparazzi.snapshot {
            MinimalLauncherTheme {
                CompositionLocalProvider(LocalAppStrings provides GermanStrings) {
                    SystemBackupSubScreenContent(
                        isDefaultLauncher = true,
                        appLanguage = AppLanguage.SYSTEM,
                        updateUiState = AppUpdateUiState(
                            currentVersionName = BuildConfig.VERSION_NAME,
                            lastCheckedAtMs = 0L
                        ),
                        autoUpdateCheck = true,
                        autoDownloadOnWifi = true,
                        updateNotifications = true,
                        customIconsCount = 42,
                        onBack = {}
                    )
                }
            }
        }
    }
}
