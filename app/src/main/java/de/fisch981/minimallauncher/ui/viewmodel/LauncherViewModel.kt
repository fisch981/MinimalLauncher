package de.fisch981.minimallauncher.ui.viewmodel

import android.app.Application
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Process
import java.util.Locale
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.fisch981.minimallauncher.BuildConfig
import de.fisch981.minimallauncher.data.backup.LauncherBackupCodec
import de.fisch981.minimallauncher.data.model.AppItem
import de.fisch981.minimallauncher.data.model.AppNotificationItem
import de.fisch981.minimallauncher.data.model.HomeGestureAction
import de.fisch981.minimallauncher.data.model.MediaState
import de.fisch981.minimallauncher.data.model.ScrollerSide
import de.fisch981.minimallauncher.data.model.SearchLimitPolicy
import de.fisch981.minimallauncher.data.model.ShortcutItem
import de.fisch981.minimallauncher.data.nova.ImportedIconStore
import de.fisch981.minimallauncher.data.nova.NovaBackupImporter
import de.fisch981.minimallauncher.data.repository.AppRepository
import de.fisch981.minimallauncher.data.repository.FavoritesRepository
import de.fisch981.minimallauncher.data.repository.IconPackManager
import de.fisch981.minimallauncher.data.repository.LauncherUtils
import de.fisch981.minimallauncher.data.repository.StartupCache
import de.fisch981.minimallauncher.data.repository.WaveUsageStats
import de.fisch981.minimallauncher.data.service.LauncherNotificationService
import de.fisch981.minimallauncher.data.service.MediaSessionHelper
import de.fisch981.minimallauncher.data.update.AppUpdateChecker
import de.fisch981.minimallauncher.data.update.AppUpdateInstaller
import de.fisch981.minimallauncher.data.update.AppUpdateNotifier
import de.fisch981.minimallauncher.data.update.AppUpdateRelease
import de.fisch981.minimallauncher.data.update.AppUpdateScheduler
import de.fisch981.minimallauncher.data.update.AppUpdateUiState
import de.fisch981.minimallauncher.data.update.UpdateCheckResult
import de.fisch981.minimallauncher.ui.theme.AppLanguage
import de.fisch981.minimallauncher.ui.theme.LauncherFont
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

class LauncherViewModel(application: Application) : AndroidViewModel(application) {

    val importedIcons = ImportedIconStore(application)
    val iconPackManager = IconPackManager(application, importedIcons)
    val appRepository = AppRepository(application, iconPackManager)
    val favoritesRepository = FavoritesRepository(application)
    val mediaHelper = MediaSessionHelper(application)
    val novaBackupImporter = NovaBackupImporter(application, importedIcons)
    private val startupCache = StartupCache(application)
    private val initialCachedState = startupCache.loadInitialUiState()

    private val _selectedAppForPopup = MutableStateFlow<AppItem?>(null)
    val selectedAppForPopup: StateFlow<AppItem?> = _selectedAppForPopup.asStateFlow()

    private val _selectedAppShortcuts = MutableStateFlow<List<ShortcutItem>>(emptyList())
    val selectedAppShortcuts: StateFlow<List<ShortcutItem>> = _selectedAppShortcuts.asStateFlow()

    private val _isSearchOpen = MutableStateFlow(false)
    val isSearchOpen: StateFlow<Boolean> = _isSearchOpen.asStateFlow()

    private val _isSettingsOpen = MutableStateFlow(false)
    val isSettingsOpen: StateFlow<Boolean> = _isSettingsOpen.asStateFlow()

    private val _isHiddenAppsOpen = MutableStateFlow(false)
    val isHiddenAppsOpen: StateFlow<Boolean> = _isHiddenAppsOpen.asStateFlow()

    private val _activeSettingsCategory = MutableStateFlow<SettingsCategory?>(null)
    val activeSettingsCategory: StateFlow<SettingsCategory?> = _activeSettingsCategory.asStateFlow()

    private val _isManageFavoritesOpen = MutableStateFlow(false)
    val isManageFavoritesOpen: StateFlow<Boolean> = _isManageFavoritesOpen.asStateFlow()

    private val _appForIconEditing = MutableStateFlow<AppItem?>(null)
    val appForIconEditing: StateFlow<AppItem?> = _appForIconEditing.asStateFlow()

    private val _appForRenaming = MutableStateFlow<AppItem?>(null)
    val appForRenaming: StateFlow<AppItem?> = _appForRenaming.asStateFlow()

    val isRightHanded: StateFlow<Boolean> = favoritesRepository.rightHandedFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val scrollerSide: StateFlow<ScrollerSide> = favoritesRepository.scrollerSideFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, ScrollerSide.RIGHT)

    val showBattery: StateFlow<Boolean> = favoritesRepository.showBatteryFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showNextAlarm: StateFlow<Boolean> = favoritesRepository.showNextAlarmFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showClock: StateFlow<Boolean> = favoritesRepository.showClockFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val clockSizeSp: StateFlow<Int> = favoritesRepository.clockSizeSpFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 52)

    val showDate: StateFlow<Boolean> = favoritesRepository.showDateFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showMedia: StateFlow<Boolean> = favoritesRepository.showMediaFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showRecentApps: StateFlow<Boolean> = favoritesRepository.showRecentAppsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val alwaysExpandRecentApps: StateFlow<Boolean> = favoritesRepository.alwaysExpandRecentAppsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val showRecentAppsIcon: StateFlow<Boolean> = favoritesRepository.showRecentAppsIconFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showAppIcons: StateFlow<Boolean> = favoritesRepository.showAppIconsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val hideStatusBar: StateFlow<Boolean> = favoritesRepository.hideStatusBarFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val showBottomActions: StateFlow<Boolean> = favoritesRepository.showBottomActionsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val bottomSearchBar: StateFlow<Boolean> = favoritesRepository.bottomSearchBarFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val showNotificationApps: StateFlow<Boolean> = favoritesRepository.showNotificationAppsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showNotificationPreview: StateFlow<Boolean> = favoritesRepository.showNotificationPreviewFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showNotificationCount: StateFlow<Boolean> = favoritesRepository.showNotificationCountFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val homeSwipeDownAction: StateFlow<HomeGestureAction> = favoritesRepository.homeSwipeDownActionFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, HomeGestureAction.EXPAND_NOTIFICATIONS)

    val homeSwipeUpAction: StateFlow<HomeGestureAction> = favoritesRepository.homeSwipeUpActionFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, HomeGestureAction.SEARCH)

    val homeDoubleTapAction: StateFlow<HomeGestureAction> = favoritesRepository.homeDoubleTapActionFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, HomeGestureAction.NONE)

    val waveUsageStats: StateFlow<WaveUsageStats> = favoritesRepository.waveUsageStatsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, WaveUsageStats())

    val waveIdleAlphaPercent: StateFlow<Int> = favoritesRepository.waveIdleAlphaPercentFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 40)

    val waveCustomHeightEnabled: StateFlow<Boolean> = favoritesRepository.waveCustomHeightEnabledFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val waveHeightPercent: StateFlow<Int> = favoritesRepository.waveHeightPercentFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 70)

    val appLanguage: StateFlow<AppLanguage> = favoritesRepository.appLanguageFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppLanguage.SYSTEM)

    val appFont: StateFlow<LauncherFont> = favoritesRepository.appFontFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, LauncherFont.SYSTEM)

    val clockDateFont: StateFlow<LauncherFont> = favoritesRepository.clockDateFontFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, LauncherFont.SYSTEM)

    val waveFont: StateFlow<LauncherFont> = favoritesRepository.waveFontFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, LauncherFont.SYSTEM)

    val appFontSizeSp: StateFlow<Int> = favoritesRepository.appFontSizeSpFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 17)

    val appRowSpacingDp: StateFlow<Int> = favoritesRepository.appRowSpacingDpFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 8)

    val dateSizeSp: StateFlow<Int> = favoritesRepository.dateSizeSpFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 15)

    val waveFontSizeSp: StateFlow<Int> = favoritesRepository.waveFontSizeSpFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 11)

    val appLongPressDelayMs: StateFlow<Int> = favoritesRepository.appLongPressDelayMsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 500)

    val smoothWaveScroll: StateFlow<Boolean> = favoritesRepository.smoothWaveScrollFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val smoothWaveShift: StateFlow<Boolean> = favoritesRepository.smoothWaveShiftFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val drawerAutoReturnSeconds: StateFlow<Int> = favoritesRepository.drawerAutoReturnSecondsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 15)

    val drawerAutoReturnFade: StateFlow<Boolean> = favoritesRepository.drawerAutoReturnFadeFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val searchLimitEnabled: StateFlow<Boolean> = favoritesRepository.searchLimitEnabledFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val searchDailyLimit: StateFlow<Int> = favoritesRepository.searchDailyLimitFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, SearchLimitPolicy.DEFAULT_LIMIT)

    val searchLimitLockedUntilMs: StateFlow<Long> = favoritesRepository.searchLimitLockedUntilMsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0L)

    val searchQueryTimestamps: StateFlow<List<Long>> = favoritesRepository.searchQueryTimestampsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val autoUpdateCheck: StateFlow<Boolean> = favoritesRepository.autoUpdateCheckFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val autoDownloadOnWifi: StateFlow<Boolean> = favoritesRepository.autoDownloadWifiFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val updateNotifications: StateFlow<Boolean> = favoritesRepository.updateNotificationsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val updateNotificationPermissionPrompted: StateFlow<Boolean> =
        favoritesRepository.updateNotificationPermissionPromptedFlow
            .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    private val _hasNotificationPermission = MutableStateFlow(
        AppUpdateNotifier.hasNotificationPermission(application)
    )
    val hasNotificationPermission: StateFlow<Boolean> = _hasNotificationPermission.asStateFlow()

    private var lastForegroundCheckAttemptMs: Long = 0L
    private var isForegroundCheckRunning: Boolean = false

    private val _isUpdateDialogOpen = MutableStateFlow(false)
    val isUpdateDialogOpen: StateFlow<Boolean> = _isUpdateDialogOpen.asStateFlow()

    private val _updateUiState = MutableStateFlow(
        AppUpdateUiState(currentVersionName = BuildConfig.VERSION_NAME)
    )
    val updateUiState: StateFlow<AppUpdateUiState> = _updateUiState.asStateFlow()

    private val _scrollToTopEvent = MutableStateFlow(0)
    val scrollToTopEvent: StateFlow<Int> = _scrollToTopEvent.asStateFlow()

    private val _isDefaultLauncher = MutableStateFlow(false)
    val isDefaultLauncher: StateFlow<Boolean> = _isDefaultLauncher.asStateFlow()

    fun requestScrollToTop() {
        _scrollToTopEvent.value = _scrollToTopEvent.value + 1
    }

    fun onReturnToLauncher(closeSettings: Boolean = false) {
        closePopup()
        _isSearchOpen.value = false
        if (closeSettings) {
            _isSettingsOpen.value = false
            _isHiddenAppsOpen.value = false
            _activeSettingsCategory.value = null
            _isManageFavoritesOpen.value = false
            _appForIconEditing.value = null
            _appForRenaming.value = null
        }
        requestScrollToTop()
    }

    fun checkDefaultLauncher() {
        _isDefaultLauncher.value = LauncherUtils.isDefaultLauncher(getApplication())
    }

    val notifications: StateFlow<Map<String, List<AppNotificationItem>>> =
        LauncherNotificationService.notifications

    val mediaState: StateFlow<MediaState> = mediaHelper.mediaState

    // Combined state for favorites and all apps
    val launcherState = combine(
        appRepository.installedApps,
        combine(
            favoritesRepository.favoritesFlow,
            favoritesRepository.recentAppsFlow,
            favoritesRepository.appLaunchCountsFlow,
            ::Triple
        ),
        favoritesRepository.hiddenAppsFlow,
        favoritesRepository.customNamesFlow
    ) { allApps, (favoriteKeys, recentKeys, launchCounts), hiddenKeys, customNames ->

        fun isHiddenApp(app: AppItem): Boolean {
            val componentKey = "${app.packageName}/${app.activityName}"
            return hiddenKeys.contains(app.key) ||
                hiddenKeys.contains(componentKey) ||
                hiddenKeys.any { it.substringBefore('#') == componentKey }
        }

        val renamedByKey = allApps.associate { app ->
            val componentKey = "${app.packageName}/${app.activityName}"
            val customName = if (app.isPinnedShortcut) {
                customNames[app.key] ?: customNames[componentKey]
            } else {
                customNames[app.key] ?: customNames[componentKey] ?: customNames[app.packageName]
            }
            val effectiveLabel = if (!customName.isNullOrBlank()) customName else app.label
            app.key to app.copy(label = effectiveLabel, originalLabel = app.label)
        }

        val processedApps = allApps
            .filter { !isHiddenApp(it) }
            .mapNotNull { rawApp ->
                val app = renamedByKey[rawApp.key] ?: return@mapNotNull null
                val isFav = favoriteKeys.contains(app.key)
                app.copy(
                    isFavorite = isFav,
                    isHidden = false
                )
            }

        val matchedFavorites = favoriteKeys.mapNotNull { key ->
            processedApps.firstOrNull { app ->
                app.key == key ||
                    "${app.packageName}/${app.activityName}" == key ||
                    (!app.isPinnedShortcut && app.packageName == key)
            }
        }
            .distinctBy { it.key }
            .sortedWith(AppItem.ALPHABETICAL_COMPARATOR)

        val favoriteApps = matchedFavorites

        val favoriteKeySet = favoriteApps.map { it.key }.toSet()
        val finalProcessedApps = processedApps.map { app ->
            if (app.isFavorite != favoriteKeySet.contains(app.key)) {
                app.copy(isFavorite = favoriteKeySet.contains(app.key))
            } else {
                app
            }
        }

        val recentApps = recentKeys.mapNotNull { key ->
            finalProcessedApps.firstOrNull { app ->
                app.key == key ||
                    "${app.packageName}/${app.activityName}" == key ||
                    (!app.isPinnedShortcut && app.packageName == key)
            }
        }
            .filter { !it.isFavorite }
            .distinctBy { it.key }
            .take(5)

        val mostUsedApps = finalProcessedApps.mapNotNull { app ->
            val count = launchCounts[app.key]
                ?: launchCounts["${app.packageName}/${app.activityName}"]
                ?: (if (!app.isPinnedShortcut) launchCounts[app.packageName] else null)
                ?: 0
            if (count > 0) AppLaunchStat(app = app, launchCount = count) else null
        }.sortedWith(
            compareByDescending<AppLaunchStat> { it.launchCount }
                .thenBy { it.app.label.lowercase() }
        ).take(10)

        val alphabeticalApps = finalProcessedApps.sortedWith(AppItem.ALPHABETICAL_COMPARATOR)
        val availableLetters = if (allApps === initialCachedState.favoriteApps && initialCachedState.availableLetters.isNotEmpty()) {
            initialCachedState.availableLetters
        } else {
            alphabeticalApps.map { it.initialChar }.toSet()
        }
        val effectiveFavorites = if (favoriteApps.isEmpty() && allApps.isEmpty() && initialCachedState.favoriteApps.isNotEmpty()) {
            initialCachedState.favoriteApps
        } else {
            favoriteApps
        }

        LauncherUiState(
            favoriteApps = effectiveFavorites,
            recentApps = recentApps,
            mostUsedApps = mostUsedApps,
            allApps = alphabeticalApps,
            availableLetters = availableLetters,
            hiddenApps = allApps
                .filter { isHiddenApp(it) }
                .mapNotNull { renamedByKey[it.key]?.copy(isHidden = true) }
                .sortedWith(AppItem.ALPHABETICAL_COMPARATOR)
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        initialCachedState
    )

    private val _customIconsCount = MutableStateFlow(0)
    val customIconsCountState: StateFlow<Int> = _customIconsCount.asStateFlow()

    init {
        _customIconsCount.value = importedIcons.count()
        appRepository.seedInitialApps(initialCachedState.favoriteApps)
        appRepository.registerCallbackOnly()

        viewModelScope.launch {
            showMedia.collectLatest { enabled ->
                syncMediaListener(enabled)
            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            val initialOverrides = favoritesRepository.customIconsFlow.first()
            iconPackManager.setCustomOverrides(initialOverrides)
            iconPackManager.ensureInitialized()

            val favKeys = initialCachedState.favoriteApps.map { it.key }.toSet()
                .ifEmpty { favoritesRepository.favoritesFlow.first().toSet() }
            appRepository.refreshApps(priorityKeys = favKeys)

            // Manuell im Icon-Picker gewählte Lines-Icons bei Änderungen nachladen
            favoritesRepository.customIconsFlow.drop(1).collectLatest { overrides ->
                iconPackManager.setCustomOverrides(overrides)
                appRepository.refreshApps()
            }
        }

        // Aktuelle Favoriten samt kleinen Monochrom-Icons nur bei echter Änderung als Startup-Snapshot sichern
        viewModelScope.launch {
            var lastSavedSnapshotSignature: String? = null
            launcherState.collectLatest { state ->
                if (state.allApps.isNotEmpty()) {
                    val signature = StartupCache.buildSnapshotSignature(state)
                    if (signature != lastSavedSnapshotSignature) {
                        withContext(Dispatchers.IO) {
                            startupCache.saveSnapshot(state)
                        }
                        lastSavedSnapshotSignature = signature
                    }
                }
            }
        }

        viewModelScope.launch {
            combine(
                favoritesRepository.cachedUpdateReleaseJsonFlow,
                favoritesRepository.updateLastCheckedMsFlow,
                favoritesRepository.updateDismissedVersionFlow,
                favoritesRepository.updateDismissedAtMsFlow
            ) { releaseJson, lastCheckedMs, dismissedVersion, dismissedAtMs ->
                listOf(releaseJson, lastCheckedMs, dismissedVersion, dismissedAtMs)
            }.collectLatest { values ->
                val releaseJson = values[0] as String?
                val lastCheckedMs = values[1] as Long
                val dismissedVersion = values[2] as String?
                val dismissedAtMs = values[3] as Long
                val appContext = getApplication<Application>()
                val parsed = AppUpdateRelease.fromJson(releaseJson)
                val validRelease = parsed?.takeIf {
                    AppUpdateChecker.isRemoteNewer(BuildConfig.VERSION_NAME, it.versionName)
                }
                if (parsed != null && validRelease == null) {
                    favoritesRepository.clearCachedUpdateRelease()
                }
                val isCached = if (validRelease != null) {
                    withContext(Dispatchers.IO) {
                        AppUpdateChecker.isApkCached(appContext, validRelease)
                    }
                } else {
                    false
                }
                val dismissedOnHome = validRelease != null && AppUpdateChecker.isHomeHintDismissed(
                    remoteVersion = validRelease.versionName,
                    dismissedVersion = dismissedVersion,
                    dismissedAtMs = dismissedAtMs,
                    nowMs = System.currentTimeMillis()
                )
                _updateUiState.update { state ->
                    state.copy(
                        availableRelease = validRelease,
                        isApkDownloaded = isCached,
                        lastCheckedAtMs = lastCheckedMs,
                        isDismissedOnHome = dismissedOnHome
                    )
                }
            }
        }

        checkDefaultLauncher()
    }

    /** Importiert die Icon-Zuordnung (und Dock-/Home-Favoriten) aus einer .novabackup-Datei. */
    fun importNovaBackup(uri: Uri, onComplete: (count: Int, error: String?) -> Unit) {
        val isGerman = appLanguage.value.isGerman()
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                novaBackupImporter.importFromUri(uri, isGerman = isGerman)
            }
            if (result.importedCount > 0) {
                if (!result.iconPackPackage.isNullOrBlank()) {
                    iconPackManager.loadIconPack(result.iconPackPackage)
                }
                if (result.favoriteComponents.isNotEmpty()) {
                    val installed = appRepository.installedApps.value
                    val matchedFavKeys = result.favoriteComponents.mapNotNull { comp ->
                        val pkg = comp.substringBefore('/')
                        installed.firstOrNull { app ->
                            "${app.packageName}/${app.activityName}" == comp ||
                                app.packageName == pkg
                        }?.key
                    }.distinct().take(10)
                    if (matchedFavKeys.isNotEmpty()) {
                        favoritesRepository.setFavoritesOrder(matchedFavKeys)
                    }
                }
                if (result.customLabels.isNotEmpty()) {
                    favoritesRepository.saveImportedCustomNames(result.customLabels)
                }
                _customIconsCount.value = importedIcons.count()
                iconPackManager.clearIconCache()
                appRepository.refreshApps()
            }
            onComplete(result.importedCount, result.errorMessage)
        }
    }

    fun clearCustomIcons() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) { importedIcons.clear() }
            favoritesRepository.clearCustomIcons()
            _customIconsCount.value = 0
            iconPackManager.clearIconCache()
            appRepository.refreshApps()
        }
    }

    /** Exportiert sämtliche Einstellungen, Favoriten, Ordner, Statistik und Custom-Icons als JSON. */
    fun exportLauncherBackup(uri: Uri, onComplete: (success: Boolean, error: String?) -> Unit) {
        viewModelScope.launch {
            try {
                val json = withContext(Dispatchers.IO) {
                    val iconFiles = importedIcons.exportAllAsBase64()
                    val data = favoritesRepository.exportBackupData(iconFiles)
                    val encoded = LauncherBackupCodec.encodeToJson(data)
                    val out = getApplication<Application>().contentResolver.openOutputStream(uri, "wt")
                        ?: error("Output stream unavailable")
                    out.bufferedWriter(Charsets.UTF_8).use { writer ->
                        writer.write(encoded)
                    }
                    encoded
                }
                if (json.isNotEmpty()) {
                    onComplete(true, null)
                } else {
                    onComplete(false, "Empty backup")
                }
            } catch (e: Exception) {
                onComplete(false, e.localizedMessage ?: e.javaClass.simpleName)
            }
        }
    }

    /** Stellt Einstellungen, Favoriten, Ordner, Statistik und Custom-Icons aus einer JSON-Sicherung wieder her. */
    fun importLauncherBackup(uri: Uri, onComplete: (success: Boolean, error: String?) -> Unit) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    val input = getApplication<Application>().contentResolver.openInputStream(uri)
                        ?: error("Input stream unavailable")
                    val json = input.bufferedReader(Charsets.UTF_8).use { it.readText() }
                    val data = LauncherBackupCodec.decodeFromJson(json)
                    importedIcons.importAllFromBase64(data.importedIconFiles)
                    favoritesRepository.restoreBackupData(data)
                    iconPackManager.setCustomOverrides(data.customIcons)
                }
                _customIconsCount.value = importedIcons.count()
                iconPackManager.clearIconCache()
                appRepository.refreshApps()
                onComplete(true, null)
            } catch (e: Exception) {
                onComplete(false, e.localizedMessage ?: e.javaClass.simpleName)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        appRepository.stopListening()
        mediaHelper.stopListening()
    }

    private val fallbackNotifyingAppCache = ConcurrentHashMap<String, AppItem>()
    private val missingFallbackPackages = ConcurrentHashMap.newKeySet<String>()

    fun resolveNotifyingAppFallback(packageName: String): AppItem? {
        if (packageName in missingFallbackPackages) return null
        fallbackNotifyingAppCache[packageName]?.let { return it }

        val appContext = getApplication<Application>()
        val pm = appContext.packageManager
        return try {
            val appInfo = pm.getApplicationInfo(packageName, 0)
            val label = pm.getApplicationLabel(appInfo)?.toString()?.takeIf { it.isNotBlank() } ?: packageName
            val icon = iconPackManager.getAppIcon(packageName, "") {
                try {
                    pm.getApplicationIcon(appInfo)
                } catch (_: Exception) {
                    null
                }
            }
            val item = AppItem(
                packageName = packageName,
                activityName = "",
                label = label,
                userHandle = Process.myUserHandle(),
                icon = icon,
                isFavorite = false,
                isHidden = false
            )
            fallbackNotifyingAppCache[packageName] = item
            item
        } catch (_: Exception) {
            missingFallbackPackages.add(packageName)
            null
        }
    }

    fun launchApp(app: AppItem) {
        if (app.activityName.isNotBlank()) {
            val isFav = app.isFavorite || launcherState.value.favoriteApps.any { it.key == app.key }
            viewModelScope.launch {
                favoritesRepository.recordAppLaunch(app.key, isFavorite = isFav)
            }
        }
        onReturnToLauncher()
        if (app.activityName.isBlank()) {
            if (!LauncherNotificationService.openNotificationForPackage(app.packageName)) {
                appRepository.launchApp(app)
            }
        } else {
            appRepository.launchApp(app)
        }
    }

    fun launchShortcut(shortcut: ShortcutItem) {
        onReturnToLauncher()
        appRepository.launchShortcut(shortcut)
    }

    fun openRenameDialog(app: AppItem) {
        _appForRenaming.value = app
    }

    fun closeRenameDialog() {
        _appForRenaming.value = null
    }

    fun renameApp(app: AppItem, newName: String) {
        viewModelScope.launch {
            favoritesRepository.setCustomAppName(
                appKey = app.key,
                componentKey = "${app.packageName}/${app.activityName}",
                packageName = if (app.isPinnedShortcut) null else app.packageName,
                customName = newName
            )
            closeRenameDialog()
        }
    }

    fun openPopup(app: AppItem) {
        _selectedAppForPopup.value = app
        _selectedAppShortcuts.value = emptyList()
        if (app.isPinnedShortcut) return
        viewModelScope.launch {
            val shortcuts = try {
                withContext(Dispatchers.IO) {
                    appRepository.getAppShortcuts(app)
                }
            } catch (_: Throwable) {
                emptyList()
            }
            if (_selectedAppForPopup.value?.key == app.key) {
                _selectedAppShortcuts.value = shortcuts
            }
        }
    }

    fun closePopup() {
        _selectedAppForPopup.value = null
        _selectedAppShortcuts.value = emptyList()
    }

    fun toggleFavorite(app: AppItem) {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(app.key)
        }
    }

    fun hideApp(app: AppItem) {
        viewModelScope.launch {
            favoritesRepository.hideApp(app.key)
        }
    }

    fun unhideApp(app: AppItem) {
        viewModelScope.launch {
            favoritesRepository.unhideApp(app.key)
        }
    }

    fun removePinnedShortcut(app: AppItem) {
        if (!app.isPinnedShortcut) return
        viewModelScope.launch {
            val componentKey = "${app.packageName}/${app.activityName}"
            withContext(Dispatchers.IO) {
                appRepository.removePinnedShortcut(app)
                importedIcons.removeForApp(componentKey, null)
            }
            favoritesRepository.removeFavorite(app.key)
            favoritesRepository.removeCustomIconForApp(app.key, componentKey)
            favoritesRepository.setCustomAppName(
                appKey = app.key,
                componentKey = componentKey,
                packageName = null,
                customName = ""
            )
            _customIconsCount.value = importedIcons.count()
            iconPackManager.clearIconCache()
        }
    }

    fun openIconEditor(app: AppItem) {
        _appForIconEditing.value = app
    }

    fun closeIconEditor() {
        _appForIconEditing.value = null
    }

    fun setCustomAppIcon(app: AppItem, drawableName: String) {
        viewModelScope.launch {
            val overrides = if (app.isPinnedShortcut) {
                mapOf(
                    app.key to drawableName,
                    "${app.packageName}/${app.activityName}" to drawableName
                )
            } else {
                mapOf(
                    app.key to drawableName,
                    app.packageName to drawableName,
                    "${app.packageName}/${app.activityName}" to drawableName
                )
            }
            favoritesRepository.saveCustomIcons(overrides)
            iconPackManager.clearIconCache()
            closeIconEditor()
        }
    }

    fun applyPickedIconFromResult(app: AppItem, data: Intent?, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val pkgForIcon = if (app.isPinnedShortcut) null else app.packageName
            val componentKey = "${app.packageName}/${app.activityName}"
            val saved = withContext(Dispatchers.IO) {
                val bitmap = iconPackManager.extractBitmapFromPickerResult(data)
                if (bitmap != null) {
                    importedIcons.saveBitmapForApp(componentKey, pkgForIcon, bitmap)
                } else {
                    false
                }
            }
            if (saved) {
                if (app.isPinnedShortcut) {
                    favoritesRepository.removeCustomIconForApp(app.key, componentKey)
                } else {
                    favoritesRepository.removeCustomIconForApp(app.key, app.packageName, componentKey)
                }
                _customIconsCount.value = importedIcons.count()
                iconPackManager.clearIconCache()
                appRepository.refreshApps()
            }
            onResult(saved)
        }
    }

    fun resetAppIcon(app: AppItem) {
        viewModelScope.launch {
            val componentKey = "${app.packageName}/${app.activityName}"
            val pkgForIcon = if (app.isPinnedShortcut) null else app.packageName
            if (app.isPinnedShortcut) {
                favoritesRepository.removeCustomIconForApp(app.key, componentKey)
            } else {
                favoritesRepository.removeCustomIconForApp(app.key, app.packageName, componentKey)
            }
            withContext(Dispatchers.IO) {
                importedIcons.removeForApp(componentKey, pkgForIcon)
            }
            _customIconsCount.value = importedIcons.count()
            iconPackManager.clearIconCache()
            appRepository.refreshApps()
            closeIconEditor()
        }
    }

    fun setSearchOpen(open: Boolean) {
        _isSearchOpen.value = open
    }

    fun setSettingsOpen(open: Boolean) {
        _isSettingsOpen.value = open
        if (!open) {
            _isHiddenAppsOpen.value = false
            _activeSettingsCategory.value = null
        }
    }

    fun setHiddenAppsOpen(open: Boolean) {
        _isHiddenAppsOpen.value = open
    }

    fun openSettingsCategory(category: SettingsCategory?) {
        _activeSettingsCategory.value = category
        if (category != SettingsCategory.HOME_APPS) {
            _isHiddenAppsOpen.value = false
        }
    }

    fun setManageFavoritesOpen(open: Boolean) {
        _isManageFavoritesOpen.value = open
    }

    fun toggleShowBattery(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowBattery(show)
        }
    }

    fun toggleShowNextAlarm(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowNextAlarm(show)
        }
    }

    fun toggleShowClock(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowClock(show)
        }
    }

    fun setClockSizeSp(sizeSp: Int) {
        viewModelScope.launch {
            favoritesRepository.setClockSizeSp(sizeSp)
        }
    }

    fun toggleShowDate(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowDate(show)
        }
    }

    fun toggleShowRecentApps(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowRecentApps(show)
        }
    }

    fun toggleAlwaysExpandRecentApps(alwaysExpand: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setAlwaysExpandRecentApps(alwaysExpand)
        }
    }

    fun toggleShowRecentAppsIcon(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowRecentAppsIcon(show)
        }
    }

    fun toggleShowAppIcons(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowAppIcons(show)
        }
    }

    fun toggleHideStatusBar(hide: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setHideStatusBar(hide)
        }
    }

    fun toggleShowBottomActions(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowBottomActions(show)
        }
    }

    fun setBottomSearchBar(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setBottomSearchBar(enabled)
        }
    }

    fun toggleShowNotificationApps(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowNotificationApps(show)
        }
    }

    fun toggleShowNotificationPreview(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowNotificationPreview(show)
        }
    }

    fun toggleShowNotificationCount(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowNotificationCount(show)
        }
    }

    fun setHomeSwipeDownAction(action: HomeGestureAction) {
        viewModelScope.launch {
            favoritesRepository.setHomeSwipeDownAction(action)
        }
    }

    fun setHomeSwipeUpAction(action: HomeGestureAction) {
        viewModelScope.launch {
            favoritesRepository.setHomeSwipeUpAction(action)
        }
    }

    fun setHomeDoubleTapAction(action: HomeGestureAction) {
        viewModelScope.launch {
            favoritesRepository.setHomeDoubleTapAction(action)
        }
    }

    fun recordWaveUsage(isRightSide: Boolean) {
        viewModelScope.launch {
            favoritesRepository.recordWaveUsage(isRightSide)
        }
    }

    fun resetUsageStats() {
        viewModelScope.launch {
            favoritesRepository.resetUsageStats()
        }
    }

    fun toggleShowMedia(show: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setShowMedia(show)
        }
    }

    fun toggleRightHanded(rightHanded: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setRightHanded(rightHanded)
        }
    }

    fun setScrollerSide(side: ScrollerSide) {
        viewModelScope.launch {
            favoritesRepository.setScrollerSide(side)
        }
    }

    fun setWaveIdleAlphaPercent(percent: Int) {
        viewModelScope.launch {
            favoritesRepository.setWaveIdleAlphaPercent(percent)
        }
    }

    fun toggleWaveCustomHeight(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setWaveCustomHeightEnabled(enabled)
        }
    }

    fun setWaveHeightPercent(percent: Int) {
        viewModelScope.launch {
            favoritesRepository.setWaveHeightPercent(percent)
        }
    }

    fun setAppLanguage(language: AppLanguage) {
        viewModelScope.launch {
            favoritesRepository.setAppLanguage(language)
        }
    }

    fun setAppFont(font: LauncherFont) {
        viewModelScope.launch {
            favoritesRepository.setAppFont(font)
        }
    }

    fun setClockDateFont(font: LauncherFont) {
        viewModelScope.launch {
            favoritesRepository.setClockDateFont(font)
        }
    }

    fun setWaveFont(font: LauncherFont) {
        viewModelScope.launch {
            favoritesRepository.setWaveFont(font)
        }
    }

    fun setAppFontSizeSp(sizeSp: Int) {
        viewModelScope.launch {
            favoritesRepository.setAppFontSizeSp(sizeSp)
        }
    }

    fun setAppRowSpacingDp(spacingDp: Int) {
        viewModelScope.launch {
            favoritesRepository.setAppRowSpacingDp(spacingDp)
        }
    }

    fun setDateSizeSp(sizeSp: Int) {
        viewModelScope.launch {
            favoritesRepository.setDateSizeSp(sizeSp)
        }
    }

    fun setWaveFontSizeSp(sizeSp: Int) {
        viewModelScope.launch {
            favoritesRepository.setWaveFontSizeSp(sizeSp)
        }
    }

    fun setAppLongPressDelayMs(delayMs: Int) {
        viewModelScope.launch {
            favoritesRepository.setAppLongPressDelayMs(delayMs)
        }
    }

    fun toggleSmoothWaveScroll(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setSmoothWaveScroll(enabled)
        }
    }

    fun toggleSmoothWaveShift(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setSmoothWaveShift(enabled)
        }
    }

    fun setDrawerAutoReturnSeconds(seconds: Int) {
        viewModelScope.launch {
            favoritesRepository.setDrawerAutoReturnSeconds(seconds)
        }
    }

    fun setDrawerAutoReturnFade(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setDrawerAutoReturnFade(enabled)
        }
    }

    fun setSearchLimitEnabled(enabled: Boolean): Boolean {
        val nowMs = System.currentTimeMillis()
        val currentlyEnabled = searchLimitEnabled.value
        val lockedUntil = searchLimitLockedUntilMs.value
        if (!enabled && !SearchLimitPolicy.canDisable(currentlyEnabled, lockedUntil, nowMs)) {
            return false
        }
        val newLock = SearchLimitPolicy.nextLockAfterToggle(enabled, nowMs)
        viewModelScope.launch {
            favoritesRepository.setSearchLimitConfig(
                enabled = enabled,
                limit = searchDailyLimit.value,
                lockedUntilMs = newLock
            )
        }
        return true
    }

    fun setSearchDailyLimit(newLimit: Int): Boolean {
        val nowMs = System.currentTimeMillis()
        val clamped = SearchLimitPolicy.clampLimit(newLimit)
        val enabled = searchLimitEnabled.value
        val currentLimit = searchDailyLimit.value
        val lockedUntil = searchLimitLockedUntilMs.value
        if (!SearchLimitPolicy.canChangeLimit(enabled, currentLimit, clamped, lockedUntil, nowMs)) {
            return false
        }
        val nextLock = SearchLimitPolicy.nextLockAfterLimitChange(
            enabled = enabled,
            currentLimit = currentLimit,
            newLimit = clamped,
            currentLockedUntilMs = lockedUntil,
            nowMs = nowMs
        )
        viewModelScope.launch {
            favoritesRepository.setSearchLimitConfig(
                enabled = enabled,
                limit = clamped,
                lockedUntilMs = nextLock
            )
        }
        return true
    }

    fun recordSearchUsage() {
        viewModelScope.launch {
            favoritesRepository.recordSearchTimestamp(System.currentTimeMillis())
        }
    }

    fun pruneExpiredSearchTimestamps() {
        viewModelScope.launch {
            favoritesRepository.pruneSearchTimestamps(System.currentTimeMillis())
        }
    }

    fun resetSearchLimitLock() {
        viewModelScope.launch {
            favoritesRepository.setSearchLimitConfig(
                enabled = searchLimitEnabled.value,
                limit = searchDailyLimit.value,
                lockedUntilMs = 0L
            )
        }
    }

    fun commitSearchLimitSession(
        initialEnabled: Boolean,
        initialLimit: Int,
        initialLockedUntilMs: Long,
        draftEnabled: Boolean,
        draftLimit: Int
    ) {
        val nowMs = System.currentTimeMillis()
        val result = SearchLimitPolicy.commitSession(
            initialEnabled = initialEnabled,
            initialLimit = initialLimit,
            initialLockedUntilMs = initialLockedUntilMs,
            draftEnabled = draftEnabled,
            draftLimit = draftLimit,
            nowMs = nowMs
        )
        if (result.enabled != initialEnabled ||
            result.limit != SearchLimitPolicy.clampLimit(initialLimit) ||
            result.lockedUntilMs != initialLockedUntilMs
        ) {
            viewModelScope.launch {
                favoritesRepository.setSearchLimitConfig(
                    enabled = result.enabled,
                    limit = result.limit,
                    lockedUntilMs = result.lockedUntilMs
                )
            }
        }
    }

    fun setAutoUpdateCheck(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setAutoUpdateCheck(enabled)
            AppUpdateScheduler.sync(getApplication(), enabled)
        }
    }

    fun setAutoDownloadOnWifi(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setAutoDownloadWifi(enabled)
        }
    }

    fun setUpdateNotifications(enabled: Boolean) {
        viewModelScope.launch {
            favoritesRepository.setUpdateNotifications(enabled)
            if (!enabled) {
                AppUpdateNotifier.cancelUpdateNotification(getApplication())
            }
        }
    }

    fun refreshNotificationPermissionStatus() {
        val granted = AppUpdateNotifier.hasNotificationPermission(getApplication())
        _hasNotificationPermission.value = granted
        if (!granted) {
            viewModelScope.launch {
                if (favoritesRepository.updateNotificationsFlow.first()) {
                    favoritesRepository.setUpdateNotifications(false)
                }
            }
        }
    }

    suspend fun shouldPromptUpdateNotificationPermission(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return false
        if (AppUpdateNotifier.hasNotificationPermission(getApplication())) return false
        return !favoritesRepository.updateNotificationPermissionPromptedFlow.first()
    }

    fun onNotificationPermissionResult(granted: Boolean) {
        _hasNotificationPermission.value = granted
        viewModelScope.launch {
            favoritesRepository.setUpdateNotificationPermissionPrompted(true)
            favoritesRepository.setUpdateNotifications(granted)
            if (!granted) {
                AppUpdateNotifier.cancelUpdateNotification(getApplication())
            }
        }
    }

    fun openUpdateDialog() {
        _isUpdateDialogOpen.value = true
        refreshAvailableUpdateSilently()
    }

    private fun refreshAvailableUpdateSilently() {
        if (_updateUiState.value.isChecking || _updateUiState.value.isDownloading) return
        viewModelScope.launch {
            if (_updateUiState.value.isChecking || _updateUiState.value.isDownloading) return@launch
            val appContext = getApplication<Application>()
            if (!AppUpdateChecker.isNetworkConnected(appContext)) return@launch
            val etag = favoritesRepository.updateEtagFlow.first()
            val nowMs = System.currentTimeMillis()
            when (val result = withContext(Dispatchers.IO) {
                AppUpdateChecker.checkLatestRelease(BuildConfig.VERSION_NAME, etag)
            }) {
                is UpdateCheckResult.NotModified -> {
                    favoritesRepository.saveUpdateCheckTimestamp(nowMs)
                }
                is UpdateCheckResult.UpToDate -> {
                    favoritesRepository.saveUpdateCheckMetadata(
                        checkedAtMs = nowMs,
                        etag = result.etag,
                        releaseJson = null
                    )
                    AppUpdateNotifier.cancelUpdateNotification(appContext)
                    _isUpdateDialogOpen.value = false
                }
                is UpdateCheckResult.UpdateAvailable -> {
                    favoritesRepository.saveUpdateCheckMetadata(
                        checkedAtMs = nowMs,
                        etag = result.etag,
                        releaseJson = result.release.toJson()
                    )
                    val isCached = withContext(Dispatchers.IO) {
                        AppUpdateChecker.isApkCached(appContext, result.release)
                    }
                    _updateUiState.update {
                        it.copy(
                            availableRelease = result.release,
                            isApkDownloaded = isCached,
                            lastCheckedAtMs = nowMs,
                            lastError = null
                        )
                    }
                }
                is UpdateCheckResult.Error -> Unit
            }
        }
    }

    fun closeUpdateDialog() {
        _isUpdateDialogOpen.value = false
    }

    fun dismissUpdateHint() {
        val version = _updateUiState.value.availableRelease?.versionName ?: return
        viewModelScope.launch {
            favoritesRepository.setUpdateDismissedVersion(version, System.currentTimeMillis())
        }
    }

    fun refreshUpdateDismissalState() {
        val currentState = _updateUiState.value
        val release = currentState.availableRelease ?: return
        if (!currentState.isDismissedOnHome) return
        viewModelScope.launch {
            val dismissedVersion = favoritesRepository.updateDismissedVersionFlow.first()
            val dismissedAtMs = favoritesRepository.updateDismissedAtMsFlow.first()
            val stillDismissed = AppUpdateChecker.isHomeHintDismissed(
                remoteVersion = release.versionName,
                dismissedVersion = dismissedVersion,
                dismissedAtMs = dismissedAtMs,
                nowMs = System.currentTimeMillis()
            )
            if (!stillDismissed) {
                _updateUiState.update { it.copy(isDismissedOnHome = false) }
            }
        }
    }

    fun checkForUpdatesIfDue() {
        if (isForegroundCheckRunning || _updateUiState.value.isChecking) return
        viewModelScope.launch {
            if (isForegroundCheckRunning || _updateUiState.value.isChecking) return@launch
            if (!favoritesRepository.autoUpdateCheckFlow.first()) return@launch
            val nowMs = System.currentTimeMillis()
            val lastCheckedMs = favoritesRepository.updateLastCheckedMsFlow.first()
            if (lastCheckedMs > 0L && nowMs - lastCheckedMs < AppUpdateChecker.AUTO_CHECK_INTERVAL_MS) {
                return@launch
            }
            if (nowMs - lastForegroundCheckAttemptMs < AppUpdateChecker.FOREGROUND_ERROR_COOLDOWN_MS) {
                return@launch
            }
            val appContext = getApplication<Application>()
            if (!AppUpdateChecker.isNetworkConnected(appContext)) return@launch

            isForegroundCheckRunning = true
            lastForegroundCheckAttemptMs = nowMs
            try {
                val etag = favoritesRepository.updateEtagFlow.first()
                when (val result = withContext(Dispatchers.IO) {
                    AppUpdateChecker.checkLatestRelease(BuildConfig.VERSION_NAME, etag)
                }) {
                    is UpdateCheckResult.NotModified -> {
                        favoritesRepository.saveUpdateCheckTimestamp(nowMs)
                        val cached = AppUpdateRelease.fromJson(
                            favoritesRepository.cachedUpdateReleaseJsonFlow.first()
                        )
                        if (cached != null && AppUpdateChecker.isRemoteNewer(BuildConfig.VERSION_NAME, cached.versionName)) {
                            handleForegroundUpdateFound(appContext, cached)
                        } else if (cached != null) {
                            favoritesRepository.clearCachedUpdateRelease()
                        }
                    }
                    is UpdateCheckResult.UpToDate -> {
                        favoritesRepository.saveUpdateCheckMetadata(
                            checkedAtMs = nowMs,
                            etag = result.etag,
                            releaseJson = null
                        )
                        AppUpdateNotifier.cancelUpdateNotification(appContext)
                    }
                    is UpdateCheckResult.UpdateAvailable -> {
                        favoritesRepository.saveUpdateCheckMetadata(
                            checkedAtMs = nowMs,
                            etag = result.etag,
                            releaseJson = result.release.toJson()
                        )
                        handleForegroundUpdateFound(appContext, result.release)
                    }
                    is UpdateCheckResult.Error -> Unit
                }
            } finally {
                isForegroundCheckRunning = false
            }
        }
    }

    private suspend fun handleForegroundUpdateFound(
        appContext: Application,
        release: AppUpdateRelease
    ) {
        val autoDownloadWifi = favoritesRepository.autoDownloadWifiFlow.first()
        var isReadyToInstall = withContext(Dispatchers.IO) {
            AppUpdateChecker.isApkCached(appContext, release)
        }
        if (!isReadyToInstall && autoDownloadWifi && AppUpdateChecker.isUnmeteredWifiConnected(appContext)) {
            isReadyToInstall = withContext(Dispatchers.IO) {
                try {
                    AppUpdateChecker.downloadApk(appContext, release)
                    true
                } catch (_: Exception) {
                    false
                }
            }
        }

        val notifyEnabled = favoritesRepository.updateNotificationsFlow.first()
        val lastNotified = favoritesRepository.updateNotifiedVersionFlow.first()
        val lastNotifiedAtMs = favoritesRepository.updateNotifiedAtMsFlow.first()
        val nowMs = System.currentTimeMillis()
        if (notifyEnabled && AppUpdateChecker.shouldNotifyForVersion(
                remoteVersion = release.versionName,
                lastNotifiedVersion = lastNotified,
                lastNotifiedAtMs = lastNotifiedAtMs,
                nowMs = nowMs
            )
        ) {
            val isGerman = favoritesRepository.appLanguageFlow.first().isGerman(Locale.getDefault())
            val shown = AppUpdateNotifier.showUpdateAvailableNotification(
                context = appContext,
                release = release,
                isReadyToInstall = isReadyToInstall,
                isGerman = isGerman
            )
            if (shown) {
                favoritesRepository.setUpdateNotifiedVersion(release.versionName, nowMs)
            }
        }
    }

    fun checkForUpdatesNow() {
        if (_updateUiState.value.isChecking) return
        viewModelScope.launch {
            _updateUiState.update { it.copy(isChecking = true, lastError = null) }
            val appContext = getApplication<Application>()
            val nowMs = System.currentTimeMillis()
            when (val result = withContext(Dispatchers.IO) {
                AppUpdateChecker.checkLatestRelease(BuildConfig.VERSION_NAME, null)
            }) {
                is UpdateCheckResult.NotModified -> {
                    favoritesRepository.saveUpdateCheckTimestamp(nowMs)
                    _updateUiState.update { it.copy(isChecking = false, lastCheckedAtMs = nowMs) }
                }
                is UpdateCheckResult.UpToDate -> {
                    favoritesRepository.saveUpdateCheckMetadata(
                        checkedAtMs = nowMs,
                        etag = result.etag,
                        releaseJson = null
                    )
                    AppUpdateNotifier.cancelUpdateNotification(appContext)
                    _updateUiState.update {
                        it.copy(
                            isChecking = false,
                            availableRelease = null,
                            isApkDownloaded = false,
                            lastCheckedAtMs = nowMs
                        )
                    }
                }
                is UpdateCheckResult.UpdateAvailable -> {
                    favoritesRepository.saveUpdateCheckMetadata(
                        checkedAtMs = nowMs,
                        etag = result.etag,
                        releaseJson = result.release.toJson()
                    )
                    val isCached = withContext(Dispatchers.IO) {
                        AppUpdateChecker.isApkCached(appContext, result.release)
                    }
                    _updateUiState.update {
                        it.copy(
                            isChecking = false,
                            availableRelease = result.release,
                            isApkDownloaded = isCached,
                            lastCheckedAtMs = nowMs
                        )
                    }
                }
                is UpdateCheckResult.Error -> {
                    _updateUiState.update {
                        it.copy(isChecking = false, lastError = result.message)
                    }
                }
            }
        }
    }

    fun downloadAndInstallUpdate(
        onNeedUnknownSourcesPermission: (Intent) -> Unit,
        onLaunchInstaller: (Intent) -> Unit
    ) {
        val release = _updateUiState.value.availableRelease ?: return
        if (_updateUiState.value.isDownloading) return

        val appContext = getApplication<Application>()
        if (!AppUpdateInstaller.canRequestPackageInstalls(appContext)) {
            onNeedUnknownSourcesPermission(AppUpdateInstaller.createUnknownSourcesSettingsIntent(appContext))
            return
        }

        viewModelScope.launch {
            _updateUiState.update {
                it.copy(isDownloading = true, downloadProgress = 0f, lastError = null)
            }
            try {
                val apkFile = withContext(Dispatchers.IO) {
                    AppUpdateChecker.downloadApk(appContext, release) { progress ->
                        _updateUiState.update { state ->
                            state.copy(downloadProgress = progress)
                        }
                    }
                }
                _updateUiState.update {
                    it.copy(isDownloading = false, downloadProgress = 1f, isApkDownloaded = true)
                }
                onLaunchInstaller(AppUpdateInstaller.createInstallApkIntent(appContext, apkFile))
            } catch (e: Exception) {
                _updateUiState.update {
                    it.copy(
                        isDownloading = false,
                        downloadProgress = null,
                        lastError = e.localizedMessage ?: e.javaClass.simpleName
                    )
                }
            }
        }
    }

    fun reloadIcons() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                iconPackManager.clearIconCache()
                iconPackManager.initialize()
            }
            appRepository.refreshApps()
        }
    }

    private fun syncMediaListener(enabled: Boolean) {
        if (enabled) {
            mediaHelper.startListening()
        } else {
            mediaHelper.stopListening(clearState = true)
        }
    }

    fun mediaPlayPause() = mediaHelper.togglePlayPause()
    fun mediaNext() = mediaHelper.skipToNext()
    fun mediaPrevious() = mediaHelper.skipToPrevious()
    fun refreshMediaListener() = syncMediaListener(showMedia.value)
    fun refreshNotifications() = LauncherNotificationService.syncOrRebind(getApplication())

    fun dismissNotificationsForApp(packageName: String) {
        LauncherNotificationService.dismissNotificationsForPackage(packageName)
    }

    fun triggerNotificationAction(notificationKey: String, actionIndex: Int) {
        LauncherNotificationService.triggerNotificationAction(notificationKey, actionIndex)
    }

    fun openActiveMediaApp() {
        val pkg = mediaState.value.packageName ?: return
        val matchedApp = launcherState.value.allApps.firstOrNull { it.packageName == pkg }
        if (matchedApp != null) {
            launchApp(matchedApp)
            return
        }
        try {
            val intent = getApplication<Application>().packageManager.getLaunchIntentForPackage(pkg)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                onReturnToLauncher()
                getApplication<Application>().startActivity(intent)
            }
        } catch (_: Exception) {}
    }
}

data class AppLaunchStat(
    val app: AppItem,
    val launchCount: Int
)

data class LauncherUiState(
    val favoriteApps: List<AppItem> = emptyList(),
    val recentApps: List<AppItem> = emptyList(),
    val mostUsedApps: List<AppLaunchStat> = emptyList(),
    val allApps: List<AppItem> = emptyList(),
    val availableLetters: Set<Char> = emptySet(),
    val hiddenApps: List<AppItem> = emptyList()
)

enum class SettingsCategory {
    HOME_APPS,
    HEADER_WIDGETS,
    NOTIFICATIONS,
    TYPOGRAPHY,
    ICONS_WAVE,
    USAGE_STATS,
    SYSTEM_BACKUP
}
