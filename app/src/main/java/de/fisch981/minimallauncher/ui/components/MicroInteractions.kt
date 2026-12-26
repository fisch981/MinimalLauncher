package de.fisch981.minimallauncher.ui.components

import android.view.HapticFeedbackConstants
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.onLongClick
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.fisch981.minimallauncher.ui.theme.BorderDark
import de.fisch981.minimallauncher.ui.theme.DarkSurfaceVariant
import de.fisch981.minimallauncher.ui.theme.GrayLight
import de.fisch981.minimallauncher.ui.theme.PureBlack
import de.fisch981.minimallauncher.ui.theme.PureWhite
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.abs

/**
 * Keeps app-specific micro-interactions running even when system animations
 * are disabled via Developer Options (ANIMATOR_DURATION_SCALE == 0f).
 */
object ForceMotionDurationScale : MotionDurationScale {
    override val scaleFactor: Float = 1f
}

/**
 * Material 3 Switch wrapper with a subtle GPU-accelerated squash-and-stretch
 * bounce and haptic tick on toggle. Preserves the standard Material 3 ripple.
 */
@Composable
fun SquashSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    colors: SwitchColors = SwitchDefaults.colors(
        checkedThumbColor = PureBlack,
        checkedTrackColor = PureWhite,
        uncheckedThumbColor = GrayLight,
        uncheckedTrackColor = DarkSurfaceVariant
    )
) {
    val view = LocalView.current
    val squash = remember { Animatable(0f) }
    var toggleTick by remember { mutableIntStateOf(0) }

    LaunchedEffect(toggleTick) {
        if (toggleTick > 0) {
            withContext(ForceMotionDurationScale) {
                squash.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 65)
                )
                squash.animateTo(
                    targetValue = 0f,
                    animationSpec = spring(dampingRatio = 0.52f, stiffness = 700f)
                )
            }
        }
    }

    Switch(
        checked = checked,
        onCheckedChange = { newChecked ->
            toggleTick++
            view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
            onCheckedChange(newChecked)
        },
        colors = colors,
        modifier = modifier.graphicsLayer {
            val s = squash.value
            scaleX = 1f + 0.12f * s
            scaleY = 1f - 0.14f * s
        }
    )
}

/**
 * Single-row segmented control with a GPU-accelerated gliding active pill
 * and smooth text-contrast interpolation.
 */
@Composable
fun <T> SegmentedPillSelector(
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    if (options.isEmpty()) return
    val view = LocalView.current
    val density = LocalDensity.current
    val selectedIndex = options.indexOfFirst { it.first == selected }.coerceAtLeast(0)
    val animatedIndex = remember { Animatable(selectedIndex.toFloat()) }

    LaunchedEffect(selectedIndex) {
        if (animatedIndex.value != selectedIndex.toFloat()) {
            withContext(ForceMotionDurationScale) {
                animatedIndex.animateTo(
                    targetValue = selectedIndex.toFloat(),
                    animationSpec = spring(dampingRatio = 0.78f, stiffness = 520f)
                )
            }
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(DarkSurfaceVariant)
            .border(1.dp, BorderDark, RoundedCornerShape(8.dp))
            .padding(3.dp)
    ) {
        val segmentWidthDp = maxWidth / options.size
        val segmentWidthPx = with(density) { segmentWidthDp.toPx() }
        val pillHeight = 38.dp

        Box(
            modifier = Modifier
                .width(segmentWidthDp)
                .height(pillHeight)
                .graphicsLayer {
                    translationX = animatedIndex.value * segmentWidthPx
                }
                .clip(RoundedCornerShape(6.dp))
                .background(PureWhite)
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            options.forEachIndexed { index, (option, label) ->
                val activeFraction = (1f - abs(animatedIndex.value - index)).coerceIn(0f, 1f)
                val textColor = lerp(GrayLight, PureBlack, activeFraction)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(pillHeight)
                        .clip(RoundedCornerShape(6.dp))
                        .clickable {
                            if (option != selected) {
                                view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                                onSelect(option)
                            }
                        }
                        .padding(horizontal = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = textColor,
                        fontSize = 13.sp,
                        fontWeight = if (option == selected) FontWeight.Bold else FontWeight.Normal,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Smoothly cross-fades and scales button label content into a compact
 * monochrome CircularProgressIndicator (determinate or indeterminate).
 */
@Composable
fun ProgressButtonContent(
    isLoading: Boolean,
    label: String,
    progress: Float? = null,
    loadingLabel: String? = null,
    spinnerColor: Color = PureWhite,
    fontSize: TextUnit = 12.sp
) {
    val loadingAlpha = remember { Animatable(if (isLoading) 1f else 0f) }

    LaunchedEffect(isLoading) {
        withContext(ForceMotionDurationScale) {
            loadingAlpha.animateTo(
                targetValue = if (isLoading) 1f else 0f,
                animationSpec = tween(durationMillis = 160)
            )
        }
    }

    Box(contentAlignment = Alignment.Center) {
        val alphaVal = loadingAlpha.value
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            fontSize = fontSize,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.graphicsLayer {
                alpha = 1f - alphaVal
                val s = 1f - 0.08f * alphaVal
                scaleX = s
                scaleY = s
            }
        )

        if (alphaVal > 0.01f) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.graphicsLayer {
                    alpha = alphaVal
                    val s = 0.92f + 0.08f * alphaVal
                    scaleX = s
                    scaleY = s
                }
            ) {
                if (progress != null) {
                    CircularProgressIndicator(
                        progress = { progress.coerceIn(0f, 1f) },
                        modifier = Modifier.size(14.dp),
                        color = spinnerColor,
                        trackColor = spinnerColor.copy(alpha = 0.25f),
                        strokeWidth = 2.dp
                    )
                } else {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        color = spinnerColor,
                        strokeWidth = 2.dp
                    )
                }
                if (!loadingLabel.isNullOrBlank()) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = loadingLabel,
                        fontWeight = FontWeight.Bold,
                        fontSize = fontSize,
                        color = spinnerColor,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

/**
 * Destructive-action container that fills monotonically while held down
 * and triggers [onConfirmed] with haptic confirmation after [holdDurationMs].
 * Also exposes an accessibility long-click action.
 */
@Composable
fun HoldToConfirmBox(
    onConfirmed: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(8.dp),
    holdDurationMs: Long = 700L,
    fillColor: Color = PureWhite.copy(alpha = 0.22f),
    content: @Composable BoxScope.(progress: Float) -> Unit
) {
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    val progress = remember { Animatable(0f) }
    val currentOnConfirmed by rememberUpdatedState(onConfirmed)

    Box(
        modifier = modifier
            .clip(shape)
            .semantics(mergeDescendants = true) {
                onLongClick {
                    currentOnConfirmed()
                    true
                }
            }
            .pointerInput(holdDurationMs) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                    var confirmed = false
                    val fillJob = scope.launch {
                        withContext(ForceMotionDurationScale) {
                            progress.animateTo(
                                targetValue = 1f,
                                animationSpec = tween(
                                    durationMillis = holdDurationMs.toInt(),
                                    easing = LinearEasing
                                )
                            )
                        }
                        confirmed = true
                        view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                        currentOnConfirmed()
                        withContext(ForceMotionDurationScale) {
                            progress.animateTo(
                                targetValue = 0f,
                                animationSpec = spring(stiffness = 600f)
                            )
                        }
                    }

                    waitForUpOrCancellation()
                    if (!confirmed) {
                        fillJob.cancel()
                        scope.launch {
                            withContext(ForceMotionDurationScale) {
                                progress.animateTo(
                                    targetValue = 0f,
                                    animationSpec = spring(stiffness = 600f)
                                )
                            }
                        }
                    }
                }
            }
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    scaleX = progress.value
                    transformOrigin = TransformOrigin(0f, 0.5f)
                }
                .background(fillColor)
        )
        content(progress.value)
    }
}
