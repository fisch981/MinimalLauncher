package de.fisch981.minimallauncher.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.fisch981.minimallauncher.data.model.AppItem
import de.fisch981.minimallauncher.ui.theme.DarkSurfaceVariant
import de.fisch981.minimallauncher.ui.theme.GrayMedium
import de.fisch981.minimallauncher.ui.theme.LocalAppStrings
import de.fisch981.minimallauncher.ui.theme.PureBlack
import de.fisch981.minimallauncher.ui.theme.PureWhite
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SearchOverlay(
    allApps: List<AppItem>,
    hiddenApps: List<AppItem> = emptyList(),
    onAppClick: (AppItem) -> Unit,
    onAppLongClick: (AppItem) -> Unit = {},
    onOpenSettings: () -> Unit = {},
    onUserActivity: () -> Unit = {},
    onClose: () -> Unit,
    showAppIcons: Boolean = true,
    appFontFamily: FontFamily = FontFamily.SansSerif,
    appFontSizeSp: Int = 17,
    appRowSpacingDp: Int = 8,
    longPressDelayMs: Int = 500,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    var query by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val coroutineScope = rememberCoroutineScope()
    val searchListState = rememberLazyListState()

    fun dismissKeyboardAndFocus() {
        focusManager.clearFocus(force = true)
        keyboardController?.hide()
    }

    LaunchedEffect(Unit) {
        runCatching { focusRequester.requestFocus() }
    }

    LaunchedEffect(query) {
        onUserActivity()
    }

    LaunchedEffect(searchListState.isScrollInProgress) {
        if (searchListState.isScrollInProgress) {
            onUserActivity()
        }
    }

    val isSettingsMatch = remember(query) {
        query.isNotBlank() && ("einstellungen".contains(query.lowercase()) || "settings".contains(query.lowercase()) || "minimal".contains(query.lowercase()))
    }

    val filteredApps = remember(query, allApps, hiddenApps) {
        if (query.isBlank()) {
            emptyList()
        } else {
            (allApps + hiddenApps)
                .filter {
                    it.label.contains(query, ignoreCase = true) ||
                        it.originalLabel.contains(query, ignoreCase = true)
                }
                .distinctBy { it.key }
                .sortedWith(
                    compareBy<AppItem> { it.isHidden }
                        .thenBy { it.label.lowercase() }
                )
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PureBlack)
            .padding(top = 16.dp)
    ) {
        // Search Input Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    dismissKeyboardAndFocus()
                    onClose()
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = strings.back,
                    tint = PureWhite
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = strings.searchAppsPlaceholder,
                        color = GrayMedium,
                        fontSize = 18.sp,
                        fontFamily = appFontFamily
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    singleLine = true,
                    textStyle = TextStyle(
                        color = PureWhite,
                        fontSize = 18.sp,
                        fontFamily = appFontFamily
                    ),
                    cursorBrush = SolidColor(PureWhite),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
            }

            if (query.isNotEmpty()) {
                IconButton(onClick = { query = "" }) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = strings.delete,
                        tint = GrayMedium
                    )
                }
            }
        }

        // Search Results List
        LazyColumn(
            state = searchListState,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp)
        ) {
            if (isSettingsMatch) {
                item(key = "launcher_settings_search_item") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                dismissKeyboardAndFocus()
                                onClose()
                                onOpenSettings()
                            }
                            .padding(horizontal = 24.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = strings.settingsTitle,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                fontFamily = appFontFamily,
                                color = PureWhite
                            )
                            Text(
                                text = strings.settingsSearchSubtitle,
                                fontSize = 12.sp,
                                fontFamily = appFontFamily,
                                color = GrayMedium
                            )
                        }
                    }
                }
            }

            items(filteredApps, key = { it.key }) { app ->
                AppListItem(
                    app = app,
                    notifications = emptyList(),
                    onClick = {
                        dismissKeyboardAndFocus()
                        onAppClick(app)
                    },
                    onLongClick = {
                        dismissKeyboardAndFocus()
                        coroutineScope.launch {
                            delay(80L)
                            onAppLongClick(app)
                        }
                    },
                    showIcon = showAppIcons,
                    fontFamily = appFontFamily,
                    fontSizeSp = appFontSizeSp,
                    verticalPaddingDp = appRowSpacingDp,
                    longPressDelayMs = longPressDelayMs
                )
            }
        }
    }
}
