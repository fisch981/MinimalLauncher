package de.fisch981.minimallauncher.ui.screens

import android.app.Activity
import android.os.SystemClock
import android.view.HapticFeedbackConstants
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import de.fisch981.minimallauncher.data.model.AppItem
import de.fisch981.minimallauncher.data.model.HomeGestureAction
import de.fisch981.minimallauncher.data.repository.LauncherUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.fisch981.minimallauncher.data.model.AppNotificationItem
import de.fisch981.minimallauncher.data.service.NotificationStateUtils
import de.fisch981.minimallauncher.ui.components.AppListItem
import de.fisch981.minimallauncher.ui.components.AppPopupSheet
import de.fisch981.minimallauncher.ui.components.DrawerLetterSection
import de.fisch981.minimallauncher.ui.components.DrawerScrollMath
import de.fisch981.minimallauncher.ui.components.FavoritesSelectionDialog
import de.fisch981.minimallauncher.ui.components.HeaderWidget
import de.fisch981.minimallauncher.ui.components.IconPickerDialog
import de.fisch981.minimallauncher.ui.components.RenameAppDialog
import de.fisch981.minimallauncher.ui.components.SearchOverlay
import de.fisch981.minimallauncher.ui.components.UpdateDialog
import de.fisch981.minimallauncher.ui.components.WaveScroller
import de.fisch981.minimallauncher.ui.theme.BorderDark
import de.fisch981.minimallauncher.ui.theme.EnglishStrings
import de.fisch981.minimallauncher.ui.theme.GermanStrings
import de.fisch981.minimallauncher.ui.theme.GrayLight
import de.fisch981.minimallauncher.ui.theme.GrayMedium
import de.fisch981.minimallauncher.ui.theme.LocalAppStrings
import de.fisch981.minimallauncher.ui.theme.PureBlack
import de.fisch981.minimallauncher.ui.viewmodel.LauncherViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.abs
import kotlin.math.hypot

@Composable
fun HomeScreen(
    viewModel: LauncherViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current
    val configuration = LocalConfiguration.current
    val appLanguage by viewModel.appLanguage.collectAsState()
    val systemLocale = remember(configuration) {
        configuration.locales.get(0) ?: Locale.getDefault()
    }
    val strings = remember(appLanguage, systemLocale) {
        if (appLanguage.isGerman(systemLocale)) GermanStrings else EnglishStrings
    }

    val uiState by viewModel.launcherState.collectAsState()
    val mediaState by viewModel.mediaState.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val scrollerSide by viewModel.scrollerSide.collectAsState()
    val hasLeftWave = scrollerSide.hasLeft
    val hasRightWave = scrollerSide.hasRight
    val waveIdleAlphaPercent by viewModel.waveIdleAlphaPercent.collectAsState()
    val waveCustomHeightEnabled by viewModel.waveCustomHeightEnabled.collectAsState()
    val waveHeightPercent by viewModel.waveHeightPercent.collectAsState()
    val showClock by viewModel.showClock.collectAsState()
    val clockSizeSp by viewModel.clockSizeSp.collectAsState()
    val showDate by viewModel.showDate.collectAsState()
    val showBattery by viewModel.showBattery.collectAsState()
    val showNextAlarm by viewModel.showNextAlarm.collectAsState()
    val showMedia by viewModel.showMedia.collectAsState()
    val showRecentApps by viewModel.showRecentApps.collectAsState()
    val alwaysExpandRecentApps by viewModel.alwaysExpandRecentApps.collectAsState()
    val showRecentAppsIcon by viewModel.showRecentAppsIcon.collectAsState()
    val showAppIcons by viewModel.showAppIcons.collectAsState()
    val showBottomActions by viewModel.showBottomActions.collectAsState()
    val bottomSearchBar by viewModel.bottomSearchBar.collectAsState()
    val showNotificationApps by viewModel.showNotificationApps.collectAsState()
    val showNotificationPreview by viewModel.showNotificationPreview.collectAsState()
    val showNotificationCount by viewModel.showNotificationCount.collectAsState()
    val homeSwipeDownAction by viewModel.homeSwipeDownAction.collectAsState()
    val homeSwipeUpAction by viewModel.homeSwipeUpAction.collectAsState()
    val homeDoubleTapAction by viewModel.homeDoubleTapAction.collectAsState()
    val appFont by viewModel.appFont.collectAsState()
    val clockDateFont by viewModel.clockDateFont.collectAsState()
    val waveFont by viewModel.waveFont.collectAsState()
    val appFontSizeSp by viewModel.appFontSizeSp.collectAsState()
    val appRowSpacingDp by viewModel.appRowSpacingDp.collectAsState()
    val dateSizeSp by viewModel.dateSizeSp.collectAsState()
    val waveFontSizeSp by viewModel.waveFontSizeSp.collectAsState()
    val appLongPressDelayMs by viewModel.appLongPressDelayMs.collectAsState()
    val smoothWaveScroll by viewModel.smoothWaveScroll.collectAsState()
    val smoothWaveShift by viewModel.smoothWaveShift.collectAsState()
    val drawerAutoReturnSeconds by viewModel.drawerAutoReturnSeconds.collectAsState()
    val drawerAutoReturnFade by viewModel.drawerAutoReturnFade.collectAsState()
    val searchLimitEnabled by viewModel.searchLimitEnabled.collectAsState()
    val searchDailyLimit by viewModel.searchDailyLimit.collectAsState()
    val searchQueryTimestamps by viewModel.searchQueryTimestamps.collectAsState()

    val appFontFamily = remember(appFont) { appFont.toFontFamily() }
    val clockDateFontFamily = remember(clockDateFont) { clockDateFont.toFontFamily() }
    val waveFontFamily = remember(waveFont) { waveFont.toFontFamily() }

    val selectedAppForPopup by viewModel.selectedAppForPopup.collectAsState()
    val selectedShortcuts by viewModel.selectedAppShortcuts.collectAsState()
    val isSearchOpen by viewModel.isSearchOpen.collectAsState()
    val isSettingsOpen by viewModel.isSettingsOpen.collectAsState()
    val isManageFavoritesOpen by viewModel.isManageFavoritesOpen.collectAsState()
    val appForIconEditing by viewModel.appForIconEditing.collectAsState()
    val appForRenaming by viewModel.appForRenaming.collectAsState()
    val isUpdateDialogOpen by viewModel.isUpdateDialogOpen.collectAsState()
    val updateUiState by viewModel.updateUiState.collectAsState()
    val scrollToTopEvent by viewModel.scrollToTopEvent.collectAsState()

    // Mode: Home (Favorites only) vs App Drawer (All apps A-Z)
    var isAppDrawerMode by remember { mutableStateOf(false) }
    var isRecentExpanded by remember { mutableStateOf(false) }
    var isLeftWaveTouching by remember { mutableStateOf(false) }
    var isRightWaveTouching by remember { mutableStateOf(false) }
    var drawerInteractionTick by remember { mutableIntStateOf(0) }
    var autoReturnFadeAlpha by remember { mutableFloatStateOf(1f) }
    var waveClearanceOffsetDp by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(hasLeftWave, isLeftWaveTouching, smoothWaveShift) {
        val targetDp = if (hasLeftWave && isLeftWaveTouching) 76f else 0f
        val startDp = waveClearanceOffsetDp
        if (!smoothWaveShift || abs(targetDp - startDp) <= 0.1f) {
            waveClearanceOffsetDp = targetDp
            return@LaunchedEffect
        }
        val durationMs = 220L
        val startTimeMs = SystemClock.uptimeMillis()
        while (true) {
            withFrameNanos { }
            val elapsedMs = (SystemClock.uptimeMillis() - startTimeMs).coerceAtLeast(0L)
            val t = (elapsedMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
            val inv = 1f - t
            val eased = 1f - inv * inv * inv
            waveClearanceOffsetDp = startDp + (targetDp - startDp) * eased
            if (t >= 1f) break
        }
        waveClearanceOffsetDp = targetDp
    }

    val density = LocalDensity.current
    var drawerViewportHeightPx by remember { mutableIntStateOf(0) }
    var pendingDrawerScroll by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    val homeListState = rememberLazyListState()
    val drawerListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var drawerScrollJob by remember { mutableStateOf<Job?>(null) }

    // Back button / return to launcher returns from App Drawer to Favorites Home & collapses recent list
    LaunchedEffect(scrollToTopEvent) {
        if (scrollToTopEvent > 0) {
            drawerScrollJob?.cancel()
            drawerScrollJob = null
            pendingDrawerScroll = null
            if (isAppDrawerMode) {
                isAppDrawerMode = false
            }
            isRecentExpanded = false
            if (homeListState.firstVisibleItemIndex != 0 || homeListState.firstVisibleItemScrollOffset != 0) {
                homeListState.scrollToItem(0)
            }
        }
    }

    LaunchedEffect(isAppDrawerMode) {
        if (isAppDrawerMode) {
            val pending = pendingDrawerScroll
            if (pending != null) {
                pendingDrawerScroll = null
                drawerListState.scrollToItem(pending.first, pending.second)
            }
        } else {
            pendingDrawerScroll = null
        }
    }

    LaunchedEffect(isRecentExpanded) {
        if (!isRecentExpanded &&
            (homeListState.firstVisibleItemIndex != 0 || homeListState.firstVisibleItemScrollOffset != 0)
        ) {
            homeListState.scrollToItem(0)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.checkDefaultLauncher()
    }

    val hasBlockingOverlay = isSettingsOpen ||
        isManageFavoritesOpen ||
        isUpdateDialogOpen ||
        selectedAppForPopup != null ||
        appForIconEditing != null ||
        appForRenaming != null
    val isAnyWaveTouching = isLeftWaveTouching || isRightWaveTouching
    val isAutoReturnTargetActive = isAppDrawerMode || isSearchOpen

    LaunchedEffect(
        isAutoReturnTargetActive,
        drawerAutoReturnSeconds,
        drawerAutoReturnFade,
        hasBlockingOverlay,
        isAnyWaveTouching,
        drawerListState.isScrollInProgress,
        drawerInteractionTick
    ) {
        if (isAutoReturnTargetActive &&
            drawerAutoReturnSeconds > 0 &&
            !hasBlockingOverlay &&
            !isAnyWaveTouching &&
            !drawerListState.isScrollInProgress
        ) {
            delay(drawerAutoReturnSeconds * 1000L)
            if (drawerAutoReturnFade) {
                try {
                    val fadeOutDurationMs = 450L
                    val fadeOutStartMs = SystemClock.uptimeMillis()
                    while (true) {
                        val rawT = ((SystemClock.uptimeMillis() - fadeOutStartMs).toFloat() / fadeOutDurationMs)
                            .coerceIn(0f, 1f)
                        val eased = if (rawT < 0.5f) {
                            4f * rawT * rawT * rawT
                        } else {
                            val inv = -2f * rawT + 2f
                            1f - (inv * inv * inv) / 2f
                        }
                        autoReturnFadeAlpha = 1f - eased
                        if (rawT >= 1f) break
                        withFrameNanos { }
                    }
                    drawerScrollJob?.cancel()
                    drawerScrollJob = null
                    pendingDrawerScroll = null
                    if (isSearchOpen) {
                        viewModel.setSearchOpen(false)
                    }
                    isAppDrawerMode = false

                    val fadeInDurationMs = 450L
                    val fadeInStartMs = SystemClock.uptimeMillis()
                    while (true) {
                        val rawT = ((SystemClock.uptimeMillis() - fadeInStartMs).toFloat() / fadeInDurationMs)
                            .coerceIn(0f, 1f)
                        val eased = if (rawT < 0.5f) {
                            4f * rawT * rawT * rawT
                        } else {
                            val inv = -2f * rawT + 2f
                            1f - (inv * inv * inv) / 2f
                        }
                        autoReturnFadeAlpha = eased
                        if (rawT >= 1f) break
                        withFrameNanos { }
                    }
                } finally {
                    autoReturnFadeAlpha = 1f
                }
            } else {
                drawerScrollJob?.cancel()
                drawerScrollJob = null
                pendingDrawerScroll = null
                if (isSearchOpen) {
                    viewModel.setSearchOpen(false)
                }
                isAppDrawerMode = false
            }
        }
    }

    val isRecentVisibleOnHome = showRecentApps && (alwaysExpandRecentApps || isRecentExpanded)
    val notifyingApps = remember(
        uiState.allApps,
        uiState.hiddenApps,
        uiState.favoriteApps,
        uiState.recentApps,
        isRecentVisibleOnHome,
        notifications
    ) {
        if (notifications.isEmpty()) {
            emptyList()
        } else {
            val excludedPackages = NotificationStateUtils.excludedPackagesForTopNotifications(
                favoritePackages = uiState.favoriteApps.map { it.packageName },
                recentPackages = uiState.recentApps.map { it.packageName },
                isRecentSectionVisible = isRecentVisibleOnHome
            )
            val byPackage = LinkedHashMap<String, AppItem>()

            for (app in uiState.allApps) {
                if (!app.isFavorite &&
                    app.packageName !in excludedPackages &&
                    !notifications[app.packageName].isNullOrEmpty()
                ) {
                    byPackage.putIfAbsent(app.packageName, app)
                }
            }
            for (app in uiState.hiddenApps) {
                if (app.packageName !in excludedPackages &&
                    !notifications[app.packageName].isNullOrEmpty()
                ) {
                    byPackage.putIfAbsent(app.packageName, app)
                }
            }
            for (pkg in notifications.keys) {
                if (pkg !in excludedPackages &&
                    !byPackage.containsKey(pkg) &&
                    !notifications[pkg].isNullOrEmpty()
                ) {
                    viewModel.resolveNotifyingAppFallback(pkg)?.let { byPackage[pkg] = it }
                }
            }

            byPackage.values.sortedByDescending { app ->
                notifications[app.packageName]?.maxOfOrNull { it.postTime } ?: 0L
            }
        }
    }

    // Index & item-count map for all-apps LazyColumn (index 0 is top spacer)
    val letterSectionMap = remember(uiState.allApps) {
        val map = mutableMapOf<Char, DrawerLetterSection>()
        var currentIndex = 1 // top spacer
        var currentChar: Char? = null
        var sectionHeaderIndex = 1
        var sectionCount = 0

        for (app in uiState.allApps) {
            val char = app.initialChar
            if (char != currentChar) {
                currentChar?.let { prev ->
                    map[prev] = DrawerLetterSection(sectionHeaderIndex, sectionCount)
                }
                currentChar = char
                sectionHeaderIndex = currentIndex
                sectionCount = 0
                currentIndex++ // section letter header
            }
            sectionCount++
            currentIndex++ // app item
        }
        currentChar?.let { last ->
            map[last] = DrawerLetterSection(sectionHeaderIndex, sectionCount)
        }
        map
    }

    val alphabetOrder = remember { ('A'..'Z').toList() + listOf('#') }

    fun scrollDrawerToLetter(letter: Char) {
        if (letter == '★') {
            drawerScrollJob?.cancel()
            drawerScrollJob = null
            pendingDrawerScroll = null
            isAppDrawerMode = false
            return
        }
        val section = DrawerScrollMath.resolveLetterSection(letter, letterSectionMap, alphabetOrder)
        val (targetIndex, scrollOffset) = if (section != null) {
            val headerHeightPx = with(density) { (16.dp + 4.dp).toPx() + 13.sp.toPx() * 1.35f }
            val textLinePx = with(density) { appFontSizeSp.coerceIn(13, 24).sp.toPx() * 1.35f }
            val iconPx = if (showAppIcons) with(density) { 36.dp.toPx() } else 0f
            val verticalPaddingPx = with(density) { (appRowSpacingDp.coerceIn(2, 18) * 2).dp.toPx() }
            val estimatedRowHeightPx = maxOf(textLinePx, iconPx) + verticalPaddingPx
            val headerTopOffsetPx = DrawerScrollMath.calculateHeaderTopOffsetPx(
                viewportHeightPx = drawerViewportHeightPx,
                headerHeightPx = headerHeightPx,
                estimatedRowHeightPx = estimatedRowHeightPx,
                appCount = section.appCount
            )
            section.headerIndex to -headerTopOffsetPx
        } else {
            0 to 0
        }

        if (!isAppDrawerMode) {
            pendingDrawerScroll = targetIndex to scrollOffset
            isAppDrawerMode = true
        } else {
            pendingDrawerScroll = null
            drawerScrollJob?.cancel()
            drawerScrollJob = coroutineScope.launch {
                if (smoothWaveScroll) {
                    drawerListState.smoothScrollToSection(targetIndex, scrollOffset)
                } else {
                    drawerListState.scrollToItem(targetIndex, scrollOffset)
                }
            }
        }
    }

    fun executeHomeGesture(action: HomeGestureAction) {
        when (action) {
            HomeGestureAction.NONE -> Unit
            HomeGestureAction.EXPAND_NOTIFICATIONS -> LauncherUtils.expandNotificationShade(context)
            HomeGestureAction.SEARCH -> viewModel.setSearchOpen(true)
            HomeGestureAction.ALL_APPS -> {
                pendingDrawerScroll = 0 to 0
                isAppDrawerMode = true
            }
        }
    }

    var pendingInstallAfterPermission by remember { mutableStateOf(false) }
    val unknownSourcesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) {
        if (pendingInstallAfterPermission) {
            pendingInstallAfterPermission = false
            viewModel.downloadAndInstallUpdate(
                onNeedUnknownSourcesPermission = {
                    Toast.makeText(context, strings.updateInstallPermissionHint, Toast.LENGTH_SHORT).show()
                },
                onLaunchInstaller = { installIntent ->
                    try {
                        context.startActivity(installIntent)
                    } catch (_: Exception) {}
                }
            )
        }
    }

    var pendingIconEditApp by remember { mutableStateOf<AppItem?>(null) }
    val externalIconPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val targetApp = pendingIconEditApp
        pendingIconEditApp = null
        val data = result.data
        if (targetApp != null && data != null) {
            viewModel.applyPickedIconFromResult(targetApp, data) { saved ->
                if (!saved && result.resultCode == Activity.RESULT_OK) {
                    Toast.makeText(context, strings.selectedIconReadError, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val drawerActivityObserver = if (isAutoReturnTargetActive && drawerAutoReturnSeconds > 0) {
        Modifier.pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    awaitPointerEvent(PointerEventPass.Initial)
                    drawerInteractionTick++
                }
            }
        }
    } else {
        Modifier
    }

    CompositionLocalProvider(LocalAppStrings provides strings) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .then(drawerActivityObserver)
            .onSizeChanged { drawerViewportHeightPx = it.height }
            .background(PureBlack)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = autoReturnFadeAlpha }
        ) {
        // Main Content Area (Favorites Home OR App Drawer A-Z)
        if (!isAppDrawerMode) {
            // ==========================================
            // MODE A: HOMESCREEN (NUR FAVORITEN)
            // ==========================================
            val leftWaveGuardPx = with(density) { if (hasLeftWave) 62.dp.toPx() else 0f }
            val rightWaveGuardPx = with(density) { if (hasRightWave) 62.dp.toPx() else 0f }
            val swipeDownTriggerDistancePx = with(density) { 64.dp.toPx() }
            val swipeUpTriggerDistancePx = maxOf(
                with(density) { 180.dp.toPx() },
                drawerViewportHeightPx * 0.22f
            )
            val verticalSwipeEnabled =
                homeSwipeDownAction != HomeGestureAction.NONE || homeSwipeUpAction != HomeGestureAction.NONE

            val doubleTapModifier = if (homeDoubleTapAction != HomeGestureAction.NONE) {
                Modifier.pointerInput(homeDoubleTapAction, hasLeftWave, hasRightWave) {
                    val doubleTapTimeout = viewConfiguration.doubleTapTimeoutMillis
                    val doubleTapMinTime = viewConfiguration.doubleTapMinTimeMillis
                    val touchSlop = viewConfiguration.touchSlop
                    val doubleTapSlop = touchSlop * 5f
                    var lastTapTime = 0L
                    var lastTapPos = Offset.Zero

                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Final)
                        val startX = down.position.x
                        if (down.isConsumed ||
                            (hasLeftWave && startX < leftWaveGuardPx) ||
                            (hasRightWave && startX > size.width - rightWaveGuardPx)
                        ) {
                            lastTapTime = 0L
                            return@awaitEachGesture
                        }

                        var tapValid = true
                        var upPos = down.position
                        var upTime = down.uptimeMillis

                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Final)
                            if (event.changes.size > 1) {
                                tapValid = false
                                break
                            }
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (change.isConsumed || (change.position - down.position).getDistance() > touchSlop) {
                                tapValid = false
                                break
                            }
                            if (change.changedToUpIgnoreConsumed()) {
                                upPos = change.position
                                upTime = change.uptimeMillis
                                break
                            }
                        }

                        if (!tapValid) {
                            lastTapTime = 0L
                            return@awaitEachGesture
                        }

                        val dt = upTime - lastTapTime
                        if (lastTapTime > 0L &&
                            dt in doubleTapMinTime..doubleTapTimeout &&
                            (upPos - lastTapPos).getDistance() <= doubleTapSlop
                        ) {
                            lastTapTime = 0L
                            view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                            executeHomeGesture(homeDoubleTapAction)
                        } else {
                            lastTapTime = upTime
                            lastTapPos = upPos
                        }
                    }
                }
            } else {
                Modifier
            }

            val verticalSwipeModifier = if (verticalSwipeEnabled) {
                Modifier.pointerInput(
                    homeSwipeDownAction,
                    homeSwipeUpAction,
                    hasLeftWave,
                    hasRightWave,
                    drawerViewportHeightPx
                ) {
                    val touchSlop = viewConfiguration.touchSlop
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                        val startX = down.position.x
                        if ((hasLeftWave && startX < leftWaveGuardPx) ||
                            (hasRightWave && startX > size.width - rightWaveGuardPx)
                        ) {
                            return@awaitEachGesture
                        }

                        val canTriggerDown =
                            homeSwipeDownAction != HomeGestureAction.NONE && !homeListState.canScrollBackward
                        val canTriggerUp =
                            homeSwipeUpAction != HomeGestureAction.NONE && !homeListState.canScrollForward
                        if (!canTriggerDown && !canTriggerUp) {
                            return@awaitEachGesture
                        }

                        var lockedVertical = false
                        var triggered = false

                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            if (event.changes.size > 1) break
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (!change.pressed) {
                                if (lockedVertical) {
                                    change.consume()
                                }
                                break
                            }

                            val dx = change.position.x - down.position.x
                            val dy = change.position.y - down.position.y

                            if (!lockedVertical) {
                                if (hypot(dx, dy) > touchSlop * 1.15f) {
                                    val isVerticalDown =
                                        dy > 0f && canTriggerDown && abs(dy) > abs(dx) * 1.35f
                                    val isVerticalUp =
                                        dy < 0f && canTriggerUp && abs(dy) > abs(dx) * 1.5f
                                    if (isVerticalDown || isVerticalUp) {
                                        lockedVertical = true
                                        change.consume()
                                    } else {
                                        break
                                    }
                                }
                            } else {
                                change.consume()
                                val requiredDistancePx =
                                    if (dy > 0f) swipeDownTriggerDistancePx else swipeUpTriggerDistancePx
                                if (!triggered && abs(dy) >= requiredDistancePx) {
                                    triggered = true
                                    view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                                    val action = if (dy > 0f) homeSwipeDownAction else homeSwipeUpAction
                                    executeHomeGesture(action)
                                }
                            }
                        }
                    }
                }
            } else {
                Modifier
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(doubleTapModifier)
            ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { translationX = waveClearanceOffsetDp * density.density }
                    .then(verticalSwipeModifier)
            ) {
                LazyColumn(
                    state = homeListState,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    userScrollEnabled = homeListState.canScrollForward || homeListState.canScrollBackward
                ) {
                    item(key = "home_header") {
                        HeaderWidget(
                            mediaState = mediaState,
                            onMediaPlayPause = { viewModel.mediaPlayPause() },
                            onMediaNext = { viewModel.mediaNext() },
                            onMediaPrevious = { viewModel.mediaPrevious() },
                            onMediaOpenApp = { viewModel.openActiveMediaApp() },
                            showClock = showClock,
                            clockSizeSp = clockSizeSp,
                            showDate = showDate,
                            dateSizeSp = dateSizeSp,
                            fontFamily = clockDateFontFamily,
                            showBattery = showBattery,
                            showNextAlarm = showNextAlarm,
                            showMedia = showMedia,
                            hasLeftWave = hasLeftWave,
                            hasRightWave = hasRightWave
                        )
                    }

                    val homeUpdateRelease = updateUiState.availableRelease
                    if (homeUpdateRelease != null && !updateUiState.isDismissedOnHome) {
                        item(key = "home_update_hint") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.openUpdateDialog() }
                                    .padding(
                                        start = if (hasLeftWave) 72.dp else 28.dp,
                                        end = if (hasRightWave) 56.dp else 24.dp,
                                        top = 2.dp,
                                        bottom = 6.dp
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SystemUpdate,
                                    contentDescription = null,
                                    tint = GrayLight,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (updateUiState.isApkDownloaded) {
                                        strings.updateHomeHintReady(homeUpdateRelease.versionName)
                                    } else {
                                        strings.updateHomeHintAvailable(homeUpdateRelease.versionName)
                                    },
                                    fontSize = 12.sp,
                                    fontFamily = appFontFamily,
                                    color = GrayLight,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = strings.close,
                                    tint = GrayMedium,
                                    modifier = Modifier
                                        .clickable { viewModel.dismissUpdateHint() }
                                        .padding(4.dp)
                                        .size(14.dp)
                                )
                            }
                        }
                    }

                    if (showNotificationApps && notifyingApps.isNotEmpty()) {
                        items(
                            items = notifyingApps,
                            key = { "home_notif_${it.key}" }
                        ) { app ->
                            AppListItem(
                                app = app,
                                notifications = notifications[app.packageName] ?: emptyList(),
                                onClick = { viewModel.launchApp(app) },
                                onLongClick = { viewModel.openPopup(app) },
                                showIcon = showAppIcons,
                                showNotificationPreview = showNotificationPreview,
                                showNotificationCount = showNotificationCount,
                                fontFamily = appFontFamily,
                                fontSizeSp = appFontSizeSp,
                                verticalPaddingDp = appRowSpacingDp,
                                hasLeftWave = hasLeftWave,
                                hasRightWave = hasRightWave,
                                onDismissNotifications = { viewModel.dismissNotificationsForApp(app.packageName) },
                                slideOutOnDismiss = true,
                                onNotificationActionClick = { key, idx -> viewModel.triggerNotificationAction(key, idx) },
                                longPressDelayMs = appLongPressDelayMs,
                                modifier = Modifier.animateItem()
                            )
                        }

                        if (uiState.favoriteApps.isNotEmpty()) {
                            item(key = "home_notif_divider") {
                                HorizontalDivider(
                                    color = BorderDark,
                                    modifier = Modifier.padding(
                                        start = if (hasLeftWave) 72.dp else 28.dp,
                                        end = if (hasRightWave) 56.dp else 24.dp,
                                        top = 4.dp,
                                        bottom = 4.dp
                                    )
                                )
                            }
                        }
                    }

                    items(
                        items = uiState.favoriteApps,
                        key = { "home_fav_${it.key}" }
                    ) { app ->
                        AppListItem(
                            app = app,
                            notifications = notifications[app.packageName] ?: emptyList(),
                            onClick = { viewModel.launchApp(app) },
                            onLongClick = { viewModel.openPopup(app) },
                            showIcon = showAppIcons,
                            showNotificationPreview = showNotificationPreview,
                            showNotificationCount = showNotificationCount,
                            fontFamily = appFontFamily,
                            fontSizeSp = appFontSizeSp,
                            verticalPaddingDp = appRowSpacingDp,
                            hasLeftWave = hasLeftWave,
                            hasRightWave = hasRightWave,
                            onDismissNotifications = { viewModel.dismissNotificationsForApp(app.packageName) },
                            onNotificationActionClick = { key, idx -> viewModel.triggerNotificationAction(key, idx) },
                            longPressDelayMs = appLongPressDelayMs,
                            indentWithoutIcon = true
                        )
                    }

                    if (showRecentApps && uiState.recentApps.isNotEmpty()) {
                        item(key = "home_recent_apps") {
                            RecentAppsEntry(
                                recentApps = uiState.recentApps,
                                notifications = notifications,
                                isExpanded = alwaysExpandRecentApps || isRecentExpanded,
                                isCollapsible = !alwaysExpandRecentApps,
                                showHeaderIcon = showRecentAppsIcon,
                                onToggleExpand = { if (!alwaysExpandRecentApps) isRecentExpanded = !isRecentExpanded },
                                onLaunchApp = {
                                    isRecentExpanded = false
                                    viewModel.launchApp(it)
                                },
                                onLongClickApp = { viewModel.openPopup(it) },
                                onDismissNotifications = { viewModel.dismissNotificationsForApp(it.packageName) },
                                onNotificationActionClick = { key, idx -> viewModel.triggerNotificationAction(key, idx) },
                                showIcon = showAppIcons,
                                showNotificationPreview = showNotificationPreview,
                                showNotificationCount = showNotificationCount,
                                appFontFamily = appFontFamily,
                                appFontSizeSp = appFontSizeSp,
                                appRowSpacingDp = appRowSpacingDp,
                                appLongPressDelayMs = appLongPressDelayMs,
                                hasLeftWave = hasLeftWave,
                                hasRightWave = hasRightWave
                            )
                        }
                    }
                }

                // Dezente Schnellaktionen unten links (fester Fußbereich ohne Überlagerung)
                if (showBottomActions) {
                    Row(
                        modifier = Modifier
                            .padding(
                                start = if (hasLeftWave) 72.dp else 28.dp,
                                top = 0.dp,
                                bottom = 8.dp
                            )
                            .alpha(0.65f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier
                                .clickable { viewModel.setSearchOpen(true) }
                                .padding(end = 18.dp, top = 4.dp, bottom = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = strings.searchAppsButton,
                                tint = GrayMedium,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = strings.searchAppsButton,
                                fontSize = 12.sp,
                                fontFamily = appFontFamily,
                                color = GrayMedium
                            )
                        }

                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = strings.settingsContentDesc,
                            tint = GrayMedium,
                            modifier = Modifier
                                .clickable { viewModel.setSettingsOpen(true) }
                                .padding(4.dp)
                                .size(16.dp)
                        )
                    }
                }
            }
            }
        } else {
            // ==========================================
            // MODE B: APP DRAWER (ALLE APPS A-Z)
            // ==========================================
            val drawerTopSpacerDp = with(density) { (drawerViewportHeightPx * 0.50f).toDp() }.coerceAtLeast(24.dp)
            val drawerBottomSpacerDp = with(density) { (drawerViewportHeightPx * 0.45f).toDp() }.coerceAtLeast(24.dp)

            LazyColumn(
                state = drawerListState,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { translationX = waveClearanceOffsetDp * density.density }
            ) {
                item(key = "drawer_top_spacer") {
                    Spacer(modifier = Modifier.height(drawerTopSpacerDp))
                }

                var currentSectionChar: Char? = null
                for (app in uiState.allApps) {
                    val char = app.initialChar
                    if (char != currentSectionChar) {
                        currentSectionChar = char
                        item(key = "drawer_header_$char") {
                            Text(
                                text = char.toString(),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = appFontFamily,
                                color = GrayMedium,
                                modifier = Modifier.padding(
                                    start = if (hasLeftWave) 72.dp else 28.dp,
                                    top = 16.dp,
                                    bottom = 4.dp
                                )
                            )
                        }
                    }

                    item(key = "drawer_app_${app.key}") {
                        AppListItem(
                            app = app,
                            notifications = notifications[app.packageName] ?: emptyList(),
                            onClick = { viewModel.launchApp(app) },
                            onLongClick = { viewModel.openPopup(app) },
                            showIcon = showAppIcons,
                            showNotificationPreview = showNotificationPreview,
                            showNotificationCount = showNotificationCount,
                            fontFamily = appFontFamily,
                            fontSizeSp = appFontSizeSp,
                            verticalPaddingDp = appRowSpacingDp,
                            hasLeftWave = hasLeftWave,
                            hasRightWave = hasRightWave,
                            onDismissNotifications = { viewModel.dismissNotificationsForApp(app.packageName) },
                            onNotificationActionClick = { key, idx -> viewModel.triggerNotificationAction(key, idx) },
                            longPressDelayMs = appLongPressDelayMs,
                            indentWithoutIcon = true
                        )
                    }
                }

                // Footer am Ende der App-Liste
                item(key = "drawer_footer") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = if (hasLeftWave) 72.dp else 28.dp,
                                end = if (hasRightWave) 56.dp else 24.dp,
                                top = 24.dp,
                                bottom = 64.dp
                            )
                    ) {
                        HorizontalDivider(color = BorderDark, modifier = Modifier.padding(bottom = 16.dp))

                        ActionRowButton(
                            icon = Icons.Default.Search,
                            label = strings.searchAppsButton,
                            fontFamily = appFontFamily,
                            showIcon = showAppIcons,
                            onClick = { viewModel.setSearchOpen(true) }
                        )
                        ActionRowButton(
                            icon = Icons.Default.Star,
                            label = strings.editFavorites,
                            fontFamily = appFontFamily,
                            showIcon = showAppIcons,
                            onClick = { viewModel.setManageFavoritesOpen(true) }
                        )
                        ActionRowButton(
                            icon = Icons.Default.Settings,
                            label = strings.launcherSettings,
                            fontFamily = appFontFamily,
                            showIcon = showAppIcons,
                            onClick = { viewModel.setSettingsOpen(true) }
                        )
                    }
                }

                item(key = "drawer_bottom_spacer") {
                    Spacer(modifier = Modifier.height(drawerBottomSpacerDp))
                }
            }
        }

        // WaveScroller links (bei LINKS oder BEIDSEITIG)
        if (hasLeftWave) {
            WaveScroller(
                isRightHanded = false,
                availableLetters = uiState.availableLetters,
                onLetterSelected = { letter -> scrollDrawerToLetter(letter) },
                onTouchStateChanged = { touching ->
                    isLeftWaveTouching = touching
                    if (touching) viewModel.recordWaveUsage(isRightSide = false)
                },
                idleAlphaPercent = waveIdleAlphaPercent,
                customHeightEnabled = waveCustomHeightEnabled,
                heightPercent = waveHeightPercent,
                fontFamily = waveFontFamily,
                letterFontSizeSp = waveFontSizeSp,
                modifier = Modifier
                    .align(if (waveCustomHeightEnabled) Alignment.BottomStart else Alignment.CenterStart)
                    .graphicsLayer { clip = false }
            )
        }

        // WaveScroller rechts (bei RECHTS oder BEIDSEITIG)
        if (hasRightWave) {
            WaveScroller(
                isRightHanded = true,
                availableLetters = uiState.availableLetters,
                onLetterSelected = { letter -> scrollDrawerToLetter(letter) },
                onTouchStateChanged = { touching ->
                    isRightWaveTouching = touching
                    if (touching) viewModel.recordWaveUsage(isRightSide = true)
                },
                idleAlphaPercent = waveIdleAlphaPercent,
                customHeightEnabled = waveCustomHeightEnabled,
                heightPercent = waveHeightPercent,
                fontFamily = waveFontFamily,
                letterFontSizeSp = waveFontSizeSp,
                modifier = Modifier
                    .align(if (waveCustomHeightEnabled) Alignment.BottomEnd else Alignment.CenterEnd)
                    .graphicsLayer { clip = false }
            )
        }

        // Search Overlay (placed before AppPopupSheet & dialogs so popups always render above search)
        if (isSearchOpen) {
            SearchOverlay(
                allApps = uiState.allApps,
                hiddenApps = uiState.hiddenApps,
                onAppClick = { app ->
                    viewModel.setSearchOpen(false)
                    viewModel.launchApp(app)
                },
                onAppLongClick = { app ->
                    viewModel.openPopup(app)
                },
                onOpenSettings = {
                    viewModel.setSearchOpen(false)
                    viewModel.setSettingsOpen(true)
                },
                onUserActivity = { drawerInteractionTick++ },
                onClose = { viewModel.setSearchOpen(false) },
                showAppIcons = showAppIcons,
                appFontFamily = appFontFamily,
                appFontSizeSp = appFontSizeSp,
                appRowSpacingDp = appRowSpacingDp,
                longPressDelayMs = appLongPressDelayMs,
                bottomSearchBar = bottomSearchBar,
                searchLimitEnabled = searchLimitEnabled,
                searchDailyLimit = searchDailyLimit,
                searchQueryTimestamps = searchQueryTimestamps,
                onSearchConsumed = { viewModel.recordSearchUsage() }
            )
        }
        }

        // App Popup Sheet
        val currentApp = selectedAppForPopup
        if (currentApp != null) {
            AppPopupSheet(
                app = currentApp,
                shortcuts = selectedShortcuts,
                notifications = notifications[currentApp.packageName] ?: emptyList(),
                isFavorite = currentApp.isFavorite,
                onDismiss = { viewModel.closePopup() },
                onToggleFavorite = { viewModel.toggleFavorite(currentApp) },
                onRenameAppClick = { viewModel.openRenameDialog(currentApp) },
                onEditIconClick = {
                    val pickerIntent = viewModel.iconPackManager.createExternalIconPickerIntent()
                    if (pickerIntent != null) {
                        pendingIconEditApp = currentApp
                        try {
                            externalIconPickerLauncher.launch(pickerIntent)
                        } catch (_: Exception) {
                            pendingIconEditApp = null
                            viewModel.openIconEditor(currentApp)
                        }
                    } else {
                        viewModel.openIconEditor(currentApp)
                    }
                },
                onResetIconClick = { viewModel.resetAppIcon(currentApp) },
                onHideApp = { viewModel.hideApp(currentApp) },
                onUnhideApp = { viewModel.unhideApp(currentApp) },
                onRemoveShortcut = { viewModel.removePinnedShortcut(currentApp) },
                onLaunchShortcut = { viewModel.launchShortcut(it) },
                onNotificationActionClick = { key, idx -> viewModel.triggerNotificationAction(key, idx) },
                fontFamily = appFontFamily
            )
        }

        // Icon Picker Dialog
        val editingApp = appForIconEditing
        if (editingApp != null) {
            IconPickerDialog(
                app = editingApp,
                iconPackManager = viewModel.iconPackManager,
                onSelectIcon = { drawableName ->
                    viewModel.setCustomAppIcon(editingApp, drawableName)
                },
                onResetDefault = {
                    viewModel.resetAppIcon(editingApp)
                },
                onDismiss = { viewModel.closeIconEditor() }
            )
        }

        // Rename App Dialog
        val renamingApp = appForRenaming
        if (renamingApp != null) {
            RenameAppDialog(
                app = renamingApp,
                onSave = { newName -> viewModel.renameApp(renamingApp, newName) },
                onDismiss = { viewModel.closeRenameDialog() }
            )
        }

        // Manage Favorites Dialog
        if (isManageFavoritesOpen) {
            FavoritesSelectionDialog(
                allApps = uiState.allApps,
                favoriteKeys = uiState.favoriteApps.map { it.key }.toSet(),
                onToggleFavorite = { viewModel.toggleFavorite(it) },
                onDismiss = { viewModel.setManageFavoritesOpen(false) },
                fontFamily = appFontFamily
            )
        }

        // Update Dialog
        if (isUpdateDialogOpen) {
            UpdateDialog(
                updateState = updateUiState,
                onInstallClick = {
                    viewModel.downloadAndInstallUpdate(
                        onNeedUnknownSourcesPermission = { permIntent ->
                            pendingInstallAfterPermission = true
                            Toast.makeText(context, strings.updateInstallPermissionHint, Toast.LENGTH_SHORT).show()
                            try {
                                unknownSourcesLauncher.launch(permIntent)
                            } catch (_: Exception) {
                                pendingInstallAfterPermission = false
                            }
                        },
                        onLaunchInstaller = { installIntent ->
                            try {
                                context.startActivity(installIntent)
                            } catch (_: Exception) {}
                        }
                    )
                },
                onDismiss = { viewModel.closeUpdateDialog() }
            )
        }

        // Settings Screen
        if (isSettingsOpen) {
            SettingsScreen(
                viewModel = viewModel,
                onClose = { viewModel.setSettingsOpen(false) }
            )
        }
    }
    }
}

@Composable
private fun ActionRowButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    fontFamily: FontFamily = FontFamily.SansSerif,
    showIcon: Boolean = true,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                start = if (!showIcon) 16.dp else 0.dp,
                top = 11.dp,
                bottom = 11.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showIcon) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = GrayLight,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
        }
        Text(
            text = label,
            fontSize = 15.sp,
            fontFamily = fontFamily,
            color = GrayLight
        )
    }
}

@Composable
private fun RecentAppsEntry(
    recentApps: List<AppItem>,
    notifications: Map<String, List<AppNotificationItem>>,
    isExpanded: Boolean,
    isCollapsible: Boolean = true,
    showHeaderIcon: Boolean = true,
    onToggleExpand: () -> Unit,
    onLaunchApp: (AppItem) -> Unit,
    onLongClickApp: (AppItem) -> Unit,
    onDismissNotifications: (AppItem) -> Unit = {},
    onNotificationActionClick: (String, Int) -> Unit = { _, _ -> },
    showIcon: Boolean,
    showNotificationPreview: Boolean,
    showNotificationCount: Boolean = true,
    appFontFamily: FontFamily,
    appFontSizeSp: Int,
    appRowSpacingDp: Int,
    appLongPressDelayMs: Int = 500,
    hasLeftWave: Boolean,
    hasRightWave: Boolean,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val startPadding = if (hasLeftWave) 72.dp else 28.dp
    val endPadding = if (hasRightWave) 56.dp else 24.dp

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (isCollapsible) Modifier.clickable(onClick = onToggleExpand) else Modifier)
                .padding(start = startPadding, end = endPadding, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showHeaderIcon) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = strings.recentlyUsed,
                    tint = GrayLight,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(
                text = strings.recentlyUsed,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = appFontFamily,
                color = GrayLight
            )
            if (isCollapsible) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (isExpanded) strings.collapse else strings.expand,
                    tint = GrayMedium,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        if (isExpanded) {
            recentApps.take(5).forEach { recentApp ->
                AppListItem(
                    app = recentApp,
                    notifications = notifications[recentApp.packageName] ?: emptyList(),
                    onClick = { onLaunchApp(recentApp) },
                    onLongClick = { onLongClickApp(recentApp) },
                    showIcon = showIcon,
                    showNotificationPreview = showNotificationPreview,
                    showNotificationCount = showNotificationCount,
                    fontFamily = appFontFamily,
                    fontSizeSp = appFontSizeSp,
                    verticalPaddingDp = appRowSpacingDp,
                    hasLeftWave = hasLeftWave,
                    hasRightWave = hasRightWave,
                    onDismissNotifications = { onDismissNotifications(recentApp) },
                    onNotificationActionClick = onNotificationActionClick,
                    longPressDelayMs = appLongPressDelayMs,
                    indentWithoutIcon = true
                )
            }
        }
    }
}

private suspend fun LazyListState.smoothScrollByPx(
    totalDeltaPx: Float,
    durationMs: Long
) {
    if (abs(totalDeltaPx) <= 1f || durationMs <= 0L) return
    scroll {
        var scrolledSoFar = 0f
        val startTimeMs = SystemClock.uptimeMillis()
        while (true) {
            withFrameNanos { }
            val elapsedMs = (SystemClock.uptimeMillis() - startTimeMs).coerceAtLeast(0L)
            val t = (elapsedMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
            val inv = 1f - t
            val eased = 1f - inv * inv * inv
            val targetScrolled = totalDeltaPx * eased
            val step = targetScrolled - scrolledSoFar
            if (step != 0f) {
                val consumed = scrollBy(step)
                scrolledSoFar += consumed
                if (abs(step) > 1f && abs(consumed) < 0.01f) break
            }
            if (t >= 1f) break
        }
    }
}

private suspend fun LazyListState.smoothScrollToSection(
    targetIndex: Int,
    scrollOffset: Int
) {
    val visibleItems = layoutInfo.visibleItemsInfo
    val visibleTarget = visibleItems.firstOrNull { it.index == targetIndex }
    if (visibleTarget != null) {
        val deltaPx = (visibleTarget.offset + scrollOffset).toFloat()
        smoothScrollByPx(deltaPx, 240L)
        return
    }

    val anchor = visibleItems.firstOrNull()
    if (anchor == null) {
        scrollToItem(targetIndex, scrollOffset)
        return
    }

    val itemDistance = targetIndex - anchor.index
    if (abs(itemDistance) > 20) {
        val preIndex = if (itemDistance > 0) {
            (targetIndex - 10).coerceAtLeast(0)
        } else {
            (targetIndex + 10).coerceAtMost((layoutInfo.totalItemsCount - 1).coerceAtLeast(0))
        }
        scrollToItem(preIndex, 0)
    }

    val updatedItems = layoutInfo.visibleItemsInfo
    val updatedTarget = updatedItems.firstOrNull { it.index == targetIndex }
    if (updatedTarget != null) {
        val deltaPx = (updatedTarget.offset + scrollOffset).toFloat()
        smoothScrollByPx(deltaPx, 260L)
        return
    }

    val updatedAnchor = updatedItems.firstOrNull()
    if (updatedAnchor != null) {
        val avgItemSizePx = (updatedItems.sumOf { it.size }.toFloat() / updatedItems.size).coerceAtLeast(1f)
        val estimatedDeltaPx =
            updatedAnchor.offset + (targetIndex - updatedAnchor.index) * avgItemSizePx + scrollOffset
        smoothScrollByPx(estimatedDeltaPx, 260L)
        val settledTarget = layoutInfo.visibleItemsInfo.firstOrNull { it.index == targetIndex }
        if (settledTarget != null) {
            val remainderPx = (settledTarget.offset + scrollOffset).toFloat()
            if (abs(remainderPx) > 2f) {
                smoothScrollByPx(remainderPx, 110L)
            }
        } else {
            scrollToItem(targetIndex, scrollOffset)
        }
    } else {
        scrollToItem(targetIndex, scrollOffset)
    }
}
