/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class
)

package com.zex.zexbrowse.ui

import android.util.LruCache
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.WavyProgressIndicatorDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.suqi8.coui.kmp.basic.Card as CouiCard
import io.github.suqi8.coui.kmp.basic.CardListGroup as CouiCardListGroup
import io.github.suqi8.coui.kmp.blur.Backdrop
import io.github.suqi8.coui.kmp.blur.MaterialBlendMode
import io.github.suqi8.coui.kmp.blur.MaterialBlurStyle
import io.github.suqi8.coui.kmp.blur.TopBarMaterialTier
import io.github.suqi8.coui.kmp.blur.ViewBlurDefaults
import io.github.suqi8.coui.kmp.blur.couiMaterialBlur
import io.github.suqi8.coui.kmp.blur.couiViewBlur
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.blur.rememberLayerBackdrop
import io.github.suqi8.coui.kmp.basic.Scaffold as CouiScaffold
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar as CouiSmallTopAppBar
import io.github.suqi8.coui.kmp.basic.Switch as CouiSwitch
import io.github.suqi8.coui.kmp.overlay.OverlayBottomSheet as CouiOverlayBottomSheet
import io.github.suqi8.coui.kmp.preference.ArrowPreference as CouiArrowPreference
import io.github.suqi8.coui.kmp.theme.ColorSchemeMode as CouiColorSchemeMode
import io.github.suqi8.coui.kmp.theme.COUITheme as CouiTheme
import io.github.suqi8.coui.kmp.theme.COUIThemeColor as CouiThemeColor
import io.github.suqi8.coui.kmp.theme.TextStyles as CouiTextStyles
import io.github.suqi8.coui.kmp.theme.ThemeController as CouiThemeController
import io.github.suqi8.coui.kmp.effect.LocalPanelMaterialBlur
import io.github.suqi8.coui.kmp.effect.LocalPopupMaterialBlur
import io.github.suqi8.coui.kmp.effect.MaterialBlurBlendMode
import io.github.suqi8.coui.kmp.effect.MaterialBlurProvider
import io.github.suqi8.coui.kmp.effect.MaterialBlurSpec
import io.github.suqi8.coui.kmp.shader.isRuntimeShaderSupported
import io.github.suqi8.coui.kmp.utils.SinkFeedback
import io.github.suqi8.coui.kmp.utils.pressable
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/** 当前是否使用 COUI（ColorOS 17）主题风格 */
internal val LocalCouiStyle = staticCompositionLocalOf { false }

/** 当前实际深浅模式（COUI 颜色与卡片需要按模式取官方预设值） */
internal val LocalAppDark = staticCompositionLocalOf { false }

/** COUI 页面录制层：供顶栏材质模糊、弹窗与底部面板共享背景源。 */
internal val LocalCouiBackdrop = staticCompositionLocalOf<Backdrop?> { null }

private class CouiBlurProvider(private val backdrop: Backdrop) : MaterialBlurProvider {
    override fun materialBlur(spec: MaterialBlurSpec, shape: Shape): Modifier? {
        if (!isRuntimeShaderSupported()) return null
        val mode = when (spec.blendMode) {
            MaterialBlurBlendMode.Overlay -> MaterialBlendMode.Overlay
            MaterialBlurBlendMode.ColorDodge -> MaterialBlendMode.ColorDodge
            MaterialBlurBlendMode.GlowOverlay -> MaterialBlendMode.GlowOverlay
            MaterialBlurBlendMode.GlowColorDodge -> MaterialBlendMode.GlowColorDodge
        }
        val style = MaterialBlurStyle(
            blurRadiusPx = spec.blurRadiusPx,
            mixColor = spec.mixColor,
            blendColor = spec.blendColor,
            blendMode = mode
        )
        return Modifier.couiMaterialBlur(backdrop = backdrop, style = style, shape = shape)
    }
}

private const val CouiCornerWeight = 2.5f

/** COUI 官方 G2 超椭圆圆角形状（算法与 COUI-Kit 的 CouiShape 一致） */
@Immutable
class CouiShape(
    val radius: Dp,
    val cornerWeight: Float = CouiCornerWeight,
    topStart: CornerSize = CornerSize(radius),
    topEnd: CornerSize = CornerSize(radius),
    bottomEnd: CornerSize = CornerSize(radius),
    bottomStart: CornerSize = CornerSize(radius)
) : CornerBasedShape(topStart, topEnd, bottomEnd, bottomStart) {
    init {
        require(radius.value.isFinite() && radius.value >= 0f) { "圆角半径必须为有限非负值" }
        require(cornerWeight.isFinite() && cornerWeight >= 2f) { "圆角权重必须为有限值且不小于 2" }
    }

    override fun createOutline(
        size: Size,
        topStart: Float,
        topEnd: Float,
        bottomEnd: Float,
        bottomStart: Float,
        layoutDirection: LayoutDirection
    ): Outline {
        val maxRadius = size.minDimension.coerceAtLeast(0f) / 2f
        val isLtr = layoutDirection == LayoutDirection.Ltr
        val topLeft = (if (isLtr) topStart else topEnd).coerceIn(0f, maxRadius)
        val topRight = (if (isLtr) topEnd else topStart).coerceIn(0f, maxRadius)
        val bottomRight = (if (isLtr) bottomEnd else bottomStart).coerceIn(0f, maxRadius)
        val bottomLeft = (if (isLtr) bottomStart else bottomEnd).coerceIn(0f, maxRadius)
        if (topLeft == 0f && topRight == 0f && bottomRight == 0f && bottomLeft == 0f) {
            return Outline.Rectangle(Rect(0f, 0f, size.width, size.height))
        }

        val weight = cornerWeight.toDouble()
        val topLeftSample = sampleHalfCorner(topLeft, weight)
        val clockwiseRadii = floatArrayOf(topRight, bottomRight, bottomLeft, topLeft)
        val path = Path()
        path.moveTo(topLeft, 0f)
        clockwiseRadii.forEachIndexed { corner, r ->
            val sample = if (r == topLeft) topLeftSample else sampleHalfCorner(r, weight)
            appendCorner(path, size, r, corner, sample)
        }
        path.close()
        return Outline.Generic(path)
    }

    override fun copy(
        topStart: CornerSize,
        topEnd: CornerSize,
        bottomEnd: CornerSize,
        bottomStart: CornerSize
    ): CornerBasedShape = CouiShape(radius, cornerWeight, topStart, topEnd, bottomEnd, bottomStart)
}

private class HalfCornerSample(val segments: Int, val diagonal: Double, val halfCorner: DoubleArray)

private fun sampleHalfCorner(r: Float, weight: Double): HalfCornerSample {
    val diagonal = 0.5.pow(1.0 / weight)
    val segments = ceil(sqrt(r * (weight - 1.0) * diagonal / (4.0 * 0.05))).toInt().coerceAtLeast(1)
    val halfCorner = DoubleArray(segments + 1) { index ->
        (1.0 - (diagonal * index / segments).pow(weight)).pow(1.0 / weight)
    }
    return HalfCornerSample(segments, diagonal, halfCorner)
}

private fun appendCorner(path: Path, size: Size, r: Float, corner: Int, sample: HalfCornerSample) {
    val segments = sample.segments
    val diagonal = sample.diagonal
    val halfCorner = sample.halfCorner
    for (index in 0..segments * 2) {
        val firstHalf = index <= segments
        val halfIndex = if (firstHalf) index else segments * 2 - index
        val a = diagonal * halfIndex / segments
        val b = halfCorner[halfIndex]
        val x = (r * if (firstHalf) a else b).toFloat()
        val y = (r * if (firstHalf) b else a).toFloat()
        when (corner) {
            0 -> path.lineTo(size.width - r + x, r - y)
            1 -> path.lineTo(size.width - r + y, size.height - r + x)
            2 -> path.lineTo(r - x, size.height - r + y)
            else -> path.lineTo(r - y, r - x)
        }
    }
}

/** 底部面板顶部两角使用 COUI 超椭圆圆角，底边保持直角 */
@Immutable
data class CouiTopRoundedShape(val radius: Dp, val cornerWeight: Float = CouiCornerWeight) : Shape {
    init {
        require(radius.value.isFinite() && radius.value >= 0f) { "圆角半径必须为有限非负值" }
        require(cornerWeight.isFinite() && cornerWeight >= 2f) { "圆角权重必须为有限值且不小于 2" }
    }

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val r = (radius.value * density.density).coerceIn(0f, size.minDimension.coerceAtLeast(0f) / 2f)
        if (r == 0f || size.width <= 0f || size.height <= 0f) return Outline.Rectangle(Rect(0f, 0f, size.width, size.height))
        val sample = sampleHalfCorner(r, cornerWeight.toDouble())
        val path = Path()
        path.moveTo(r, 0f)
        appendCorner(path, size, r, 0, sample)
        path.lineTo(size.width, size.height)
        path.lineTo(0f, size.height)
        path.lineTo(0f, r)
        appendCorner(path, size, r, 3, sample)
        path.close()
        return Outline.Generic(path)
    }
}

/** COUI 官方平滑胶囊形状（算法与 COUI-Kit 的 CouiCapsuleShape 一致） */
object CouiCapsuleShape : Shape {
    private val quarterContours = LruCache<Size, List<Offset>>(16)

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val path = Path()
        if (size.width <= 0f || size.height <= 0f) return Outline.Generic(path)
        val quarter = quarterContours[size] ?: buildQuarterContour(size).also {
            quarterContours.put(size, it)
        }
        if (quarter.isEmpty()) return Outline.Generic(path)
        val halfX = size.width * 0.5f
        val halfY = size.height * 0.5f
        path.moveTo(halfX + quarter.first().x, halfY)
        repeat(4) { quadrant ->
            quarter.indices.forEach { i ->
                val p = quarter[if (quadrant % 2 == 0) i else quarter.lastIndex - i]
                val x = if (quadrant == 1 || quadrant == 2) -p.x else p.x
                val y = if (quadrant >= 2) -p.y else p.y
                path.lineTo(halfX + x, halfY + y)
            }
        }
        path.close()
        return Outline.Generic(path)
    }

    private fun buildQuarterContour(size: Size): List<Offset> {
        val halfX = size.width * 0.5
        val halfY = size.height * 0.5
        if (capsuleSdf(0.0, 0.0, halfX, halfY) >= 0.0) return emptyList()
        fun point(angle: Double): Offset {
            val x = cos(angle)
            val y = sin(angle)
            var inner = 0.0
            var outer = hypot(halfX, halfY)
            repeat(32) {
                val radius = (inner + outer) * 0.5
                if (capsuleSdf(radius * x, radius * y, halfX, halfY) < 0.0) inner = radius else outer = radius
            }
            val radius = (inner + outer) * 0.5
            return Offset((radius * x).toFloat(), (radius * y).toFloat())
        }
        val quarter = mutableListOf(point(0.0))
        fun append(start: Double, a: Offset, end: Double, b: Offset, depth: Int) {
            val middle = (start + end) * 0.5
            val p = point(middle)
            val error = hypot((p.x - (a.x + b.x) * 0.5f).toDouble(), (p.y - (a.y + b.y) * 0.5f).toDouble())
            if (error > 0.025 && depth < 16) {
                append(start, a, middle, p, depth + 1)
                append(middle, p, end, b, depth + 1)
            } else {
                quarter.add(b)
            }
        }
        append(0.0, quarter.first(), PI * 0.5, point(PI * 0.5), 0)
        return quarter
    }

    private fun capsuleSdf(x: Double, y: Double, halfX: Double, halfY: Double): Double {
        val vertical = halfX < halfY
        val qx = hypot(if (vertical) y else x, 1.0)
        val qy = hypot(if (vertical) x else y, 1.0)
        val radius = if (vertical) halfX else halfY
        val a = abs(halfX - halfY)
        val s = qx - a
        val hard = max(s, 0.0)
        val k = radius / 80.0 * 26.6
        val soft = 0.5 * (s + sqrt(s * s + k * k))
        val wx = 1.0 - smoothStep(0.0, max(radius / 80.0 * 70.0, 0.001), abs(s))
        val wy = smoothStep(radius - max(radius / 80.0 * 60.0, 0.001), radius, qy)
        return hypot(hard + (soft - hard) * wx * wy, qy) - radius
    }

    private fun smoothStep(start: Double, end: Double, value: Double): Double {
        val t = ((value - start) / (end - start)).coerceIn(0.0, 1.0)
        return t * t * (3.0 - 2.0 * t)
    }
}

/**
 * COUI 官方浅/深色语义映射到 Material3 ColorScheme。
 *
 * 表面、文字、背景与错误色取 COUI 官方预设（CouiPresets / CouiDialogDefaults）；
 * 强调色沿用当前颜色主题的 primary，对应官方文档 CouiMaterial3Style(useHctColors = false) 的映射。
 */
fun couiColorScheme(dark: Boolean, baseColorScheme: ColorScheme): ColorScheme {
    val accent = baseColorScheme.primary
    return if (dark) {
        darkColorScheme(
            primary = accent,
            onPrimary = baseColorScheme.onPrimary,
            primaryContainer = lerp(Color.Black, accent, 0.35f),
            onPrimaryContainer = lerp(Color.White, accent, 0.72f),
            secondary = Color(0xFFB3B3B3),
            onSecondary = Color(0xFF191919),
            secondaryContainer = Color(0xFF333333),
            onSecondaryContainer = Color(0xE6FFFFFF),
            tertiary = Color(0xFF00A1FF),
            onTertiary = Color(0xFF001A26),
            tertiaryContainer = Color(0xFF003A4D),
            onTertiaryContainer = Color(0xFFB3E5FF),
            background = Color.Black,
            onBackground = Color(0xE6FFFFFF),
            surface = Color(0xFF1E1E1E),
            onSurface = Color(0xE6FFFFFF),
            surfaceVariant = Color(0xFF333333),
            onSurfaceVariant = Color(0x8AFFFFFF),
            surfaceTint = accent,
            inverseSurface = Color(0xE6FFFFFF),
            inverseOnSurface = Color(0xFF191919),
            inversePrimary = accent,
            error = Color(0xFFFF6C61),
            onError = Color(0xFF3A0906),
            errorContainer = Color(0xFF5C110C),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0x66FFFFFF),
            outlineVariant = Color(0x33FFFFFF),
            scrim = Color.Black,
            surfaceBright = Color(0xFF333333),
            surfaceDim = Color(0xFF0D0D0D),
            surfaceContainerLowest = Color.Black,
            surfaceContainerLow = Color(0xFF1A1A1A),
            surfaceContainer = Color(0xFF1E1E1E),
            surfaceContainerHigh = Color(0xFF333333),
            surfaceContainerHighest = Color(0xFF3D3D3D)
        )
    } else {
        lightColorScheme(
            primary = accent,
            onPrimary = Color.White,
            primaryContainer = lerp(Color.White, accent, 0.16f),
            onPrimaryContainer = lerp(Color.Black, accent, 0.78f),
            secondary = Color(0xFF474747),
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFF0F1F2),
            onSecondaryContainer = Color(0xFF191919),
            tertiary = Color(0xFF00A1FF),
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFE1F4FF),
            onTertiaryContainer = Color(0xFF003A4D),
            background = Color(0xFFF0F1F2),
            onBackground = Color(0xE6000000),
            surface = Color.White,
            onSurface = Color(0xE6000000),
            surfaceVariant = Color(0xFFF0F1F2),
            onSurfaceVariant = Color(0x8A000000),
            surfaceTint = accent,
            inverseSurface = Color(0xFF191919),
            inverseOnSurface = Color.White,
            inversePrimary = lerp(Color.White, accent, 0.6f),
            error = Color(0xFFDB382C),
            onError = Color.White,
            errorContainer = Color(0xFFFDE7E5),
            onErrorContainer = Color(0xFF5C110C),
            outline = Color(0x33000000),
            outlineVariant = Color(0x1F000000),
            scrim = Color.Black,
            surfaceBright = Color.White,
            surfaceDim = Color(0xFFE8E9EB),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = Color.White,
            surfaceContainer = Color.White,
            surfaceContainerHigh = Color.White,
            surfaceContainerHighest = Color(0xFFF0F1F2)
        )
    }
}

/** COUI 页面卡片圆角 24dp、弹窗 45dp，权重 3（官方 CouiPageDefaults / CouiDialogDefaults） */
fun couiShapes(): Shapes = Shapes(
    extraSmall = CouiShape(8.dp, 3f),
    small = CouiShape(12.dp, 3f),
    medium = CouiShape(16.dp, 3f),
    large = CouiShape(24.dp, 3f),
    extraLarge = CouiShape(28.dp, 3f)
)

/** 将 COUI 官方字阶映射到 Material Typography，保留 COUITheme.fontFamily 与官方行高。 */
private fun couiMaterialTypography(styles: CouiTextStyles): Typography = Typography().copy(
    displayLarge = styles.displayL,
    displayMedium = styles.display,
    displaySmall = styles.displayM,
    headlineLarge = styles.displayS,
    headlineMedium = styles.displayS,
    headlineSmall = styles.headlineM,
    titleLarge = styles.headlineS,
    titleMedium = styles.headlineXS,
    titleSmall = styles.headlineXS,
    bodyLarge = styles.bodyXL,
    bodyMedium = styles.bodyM,
    bodySmall = styles.bodyS,
    labelLarge = styles.buttonM,
    labelMedium = styles.bodyXS,
    labelSmall = styles.bodyXS
)

/** 页面底色：COUI 使用官方 backgroundWithCard，MD3 保持原 background。 */
@Composable
fun appPageBackground(): Color =
    if (LocalCouiStyle.current) CouiTheme.colorScheme.backgroundWithCard else MaterialTheme.colorScheme.background

/** 底部面板形状：COUI 官方圆角 45dp，MD3 保持原 28dp 圆角 */
@Composable
fun appSheetShape(): Shape =
    if (LocalCouiStyle.current) CouiTopRoundedShape(45.dp, 3f) else RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)

/** COUI 底部面板表面色：官方 surface（面板白 / 深色 #1E1E1E） */
@Composable
fun appSheetContainerColor(): Color =
    if (LocalCouiStyle.current) CouiTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerLow

/** COUI 底部面板遮罩：官方 mask 色槽 */
@Composable
fun appSheetScrimColor(): Color =
    if (LocalCouiStyle.current) CouiTheme.colorScheme.mask else BottomSheetDefaults.ScrimColor

/** COUI 底部面板拖动条：36×4dp 胶囊，距顶 12dp，浅/深色半透明黑/白 */
@Composable
fun AppSheetDragHandle() {
    if (!LocalCouiStyle.current) {
        BottomSheetDefaults.DragHandle()
        return
    }
    val handleColor = CouiTheme.colorScheme.dragHandle
    Canvas(Modifier.fillMaxWidth().height(16.dp)) {
        val w = 36.dp.toPx()
        val h = 4.dp.toPx()
        drawRoundRect(
            color = handleColor,
            topLeft = Offset((size.width - w) / 2f, 12.dp.toPx()),
            size = Size(w, h),
            cornerRadius = CornerRadius(h / 2f)
        )
    }
}

/** COUI 不确定态加载条：4dp 细轨 + 胶囊滑块；MD3 保持原波浪指示器 */
@Composable
fun AppLoadingBar(
    modifier: Modifier = Modifier,
    color: Color? = null,
    trackColor: Color? = null
) {
    if (!LocalCouiStyle.current) {
        LinearWavyProgressIndicator(
            modifier = modifier,
            amplitude = 0.5f,
            wavelength = 24.dp,
            color = color ?: WavyProgressIndicatorDefaults.indicatorColor,
            trackColor = trackColor ?: WavyProgressIndicatorDefaults.trackColor
        )
        return
    }
    val scheme = MaterialTheme.colorScheme
    val fill = color ?: scheme.primary
    val track = trackColor ?: if (color != null) color.copy(alpha = 0.2f) else scheme.onSurface.copy(alpha = 0.12f)
    val transition = rememberInfiniteTransition(label = "couiLoadingBar")
    val shift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100, easing = LinearEasing)),
        label = "couiLoadingShift"
    )
    Canvas(modifier.progressSemantics().height(4.dp).clip(CouiCapsuleShape)) {
        val h = size.height
        val r = CornerRadius(h / 2f)
        drawRoundRect(color = track, cornerRadius = r)
        val seg = size.width * 0.35f
        val x = (size.width + seg) * shift - seg
        drawRoundRect(color = fill, topLeft = Offset(x, 0f), size = Size(seg, h), cornerRadius = r)
    }
}

/** COUI 确定态进度条：4dp 细轨 + 胶囊填充；MD3 由调用方继续使用波浪条 */
@Composable
fun AppProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color? = null
) {
    val clampedProgress = progress.coerceIn(0f, 1f)
    val animated by animateFloatAsState(
        targetValue = clampedProgress,
        animationSpec = tween(180),
        label = "couiProgress"
    )
    val fill = color ?: MaterialTheme.colorScheme.primary
    val track = if (color != null) color.copy(alpha = 0.24f) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
    Canvas(
        modifier.progressSemantics(if (clampedProgress.isNaN()) 0f else clampedProgress)
            .height(4.dp).clip(CouiCapsuleShape)
    ) {
        val r = CornerRadius(size.height / 2f)
        drawRoundRect(color = track, cornerRadius = r)
        val w = size.width * animated
        if (w > 0f) drawRoundRect(color = fill, size = Size(w, size.height), cornerRadius = r)
    }
}

/**
 * 按当前主题风格切换开关：MD3 使用 Material Switch；COUI 使用官方 44×24 胶囊、18dp 滑块规格。
 */
@Composable
internal fun AppSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    if (LocalCouiStyle.current) {
        CouiSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            enabled = enabled
        )
    } else {
        androidx.compose.material3.Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            enabled = enabled
        )
    }
}

/**
 * 图标按钮：MD3 直接使用 Material IconButton；COUI 使用圆形按钮 + 弹簧缩放回弹。
 */
@Composable
fun AppIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable () -> Unit
) {
    if (!LocalCouiStyle.current) {
        IconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
        return
    }
    val interaction = remember { MutableInteractionSource() }
    Box(
        modifier = modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .pressable(interactionSource = interaction, indication = SinkFeedback())
            .clip(CircleShape)
            .clickable(
                interactionSource = interaction,
                indication = LocalIndication.current,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(LocalContentColor provides CouiTheme.colorScheme.labelPrimary, content = content)
    }
}

/** COUI 主题包装：仅在 COUI 风格下提供官方 COUITheme，并把官方色板/字阶桥接给 MaterialTheme。 */
@Composable
fun CouiThemeScope(enabled: Boolean, dark: Boolean, seedColor: Color? = null, content: @Composable () -> Unit) {
    if (!enabled) {
        content()
        return
    }
    val controller = remember(dark, seedColor) {
        CouiThemeController(
            colorSchemeMode = if (dark) CouiColorSchemeMode.Dark else CouiColorSchemeMode.Light,
            themeColor = seedColor?.let { CouiThemeColor.fromColor(it) }
        )
    }
    CouiTheme(controller = controller) {
        val c = CouiTheme.colorScheme
        val base = if (c.isDark) darkColorScheme() else lightColorScheme()
        val bridged = base.copy(
            primary = c.primary,
            onPrimary = c.onPrimary,
            primaryContainer = c.containerTheme,
            onPrimaryContainer = c.labelOnColor,
            inversePrimary = c.primary,
            secondary = c.primaryText,
            onSecondary = c.labelOnColor,
            secondaryContainer = c.secondary,
            onSecondaryContainer = c.primaryText,
            tertiary = c.assist,
            onTertiary = c.labelOnColor,
            tertiaryContainer = c.container12,
            onTertiaryContainer = c.labelPrimary,
            background = c.backgroundWithCard,
            onBackground = c.labelPrimary,
            surface = c.backgroundElevated,
            onSurface = c.labelPrimary,
            surfaceVariant = c.card,
            onSurfaceVariant = c.labelSecondary,
            inverseSurface = c.surfaceTop,
            inverseOnSurface = c.labelPrimary,
            error = c.error,
            onError = c.onError,
            errorContainer = c.errorTextBg,
            onErrorContainer = c.labelOnColor,
            outline = c.outline,
            outlineVariant = c.divider,
            scrim = c.mask,
            surfaceContainerLowest = c.background,
            surfaceContainerLow = c.backgroundElevated,
            surfaceContainer = c.card,
            surfaceContainerHigh = c.cardPressed,
            surfaceContainerHighest = c.surfaceContainerHighest
        )
        MaterialTheme(
            colorScheme = bridged,
            typography = couiMaterialTypography(CouiTheme.textStyles),
            content = content
        )
    }
}

/**
 * 底部面板：MD3 使用 Material ModalBottomSheet，COUI 使用官方 OverlayBottomSheet。
 * 参数签名与 ModalBottomSheet 对齐，便于现有调用点无痛切换。
 */
@Composable
fun AppBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: androidx.compose.material3.SheetState? = null,
    shape: Shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    scrimColor: Color = Color.Black.copy(alpha = 0.32f),
    dragHandle: (@Composable () -> Unit)? = null,
    sheetGesturesEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    val resolvedState = sheetState ?: androidx.compose.material3.rememberModalBottomSheetState(skipPartiallyExpanded = true)
    if (LocalCouiStyle.current) {
        CouiOverlayBottomSheet(
            show = true,
            modifier = modifier,
            onDismissRequest = onDismissRequest,
            backgroundColor = containerColor,
            showDragHandle = dragHandle != null,
            allowDismiss = sheetGesturesEnabled,
            content = {
                Column(Modifier.fillMaxWidth(), content = content)
            }
        )
    } else {
        androidx.compose.material3.ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            sheetState = resolvedState,
            shape = shape,
            containerColor = containerColor,
            scrimColor = scrimColor,
            dragHandle = dragHandle,
            sheetGesturesEnabled = sheetGesturesEnabled,
            content = content
        )
    }
}

/** 页面脚手架：MD3 使用 Material Scaffold，COUI 使用官方 COUI Scaffold。 */
@Composable
fun AppScaffold(
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    contentWindowInsets: WindowInsets = WindowInsets.systemBars,
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    if (LocalCouiStyle.current) {
        val backdrop = rememberLayerBackdrop(backgroundColor = CouiTheme.colorScheme.backgroundWithCard)
        val blurProvider = remember(backdrop) { CouiBlurProvider(backdrop) }
        CompositionLocalProvider(
            LocalCouiBackdrop provides backdrop,
            LocalPopupMaterialBlur provides blurProvider,
            LocalPanelMaterialBlur provides blurProvider
        ) {
            CouiScaffold(
                topBar = {
                    CompositionLocalProvider(LocalCouiBackdrop provides backdrop) { topBar() }
                },
                bottomBar = bottomBar,
                contentWindowInsets = contentWindowInsets,
                floatingActionButton = floatingActionButton,
                content = { padding ->
                    Box(Modifier.fillMaxSize().layerBackdrop(backdrop)) { content(padding) }
                }
            )
        }
    } else {
        androidx.compose.material3.Scaffold(
            topBar = topBar,
            bottomBar = bottomBar,
            contentWindowInsets = contentWindowInsets,
            floatingActionButton = floatingActionButton,
            content = content
        )
    }
}

/**
 * 顶栏：MD3 使用 Material TopAppBar；COUI 使用官方 SmallTopAppBar 与毛玻璃光晕底。
 */
@Composable
fun AppTopAppBar(
    title: String,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    if (!LocalCouiStyle.current) {
        TopAppBar(title = { Text(title) }, navigationIcon = navigationIcon, actions = actions)
        return
    }
    val backdrop = LocalCouiBackdrop.current
    val dark = LocalAppDark.current
    val glow: (@Composable BoxScope.() -> Unit)? = if (backdrop != null) {
        {
            val effect = if (isRuntimeShaderSupported()) {
                Modifier.couiViewBlur(
                    backdrop = backdrop,
                    style = ViewBlurDefaults.topBar(TopBarMaterialTier.DefaultBlur, dark),
                    shape = RectangleShape
                )
            } else {
                Modifier.background(CouiTheme.colorScheme.bar)
            }
            Box(Modifier.matchParentSize().then(effect))
        }
    } else null
    CouiSmallTopAppBar(
        title = title,
        navigationIcon = navigationIcon,
        actions = actions,
        color = if (glow != null) Color.Transparent else CouiTheme.colorScheme.bar,
        glow = glow
    )
}

/** 根级 COUI Scaffold：为全应用提供 Overlay 弹层宿主与材质模糊背景源。 */
@Composable
fun CouiRootScaffold(enabled: Boolean, content: @Composable () -> Unit) {
    if (enabled) {
        val backdrop = rememberLayerBackdrop(backgroundColor = CouiTheme.colorScheme.backgroundWithCard)
        val blurProvider = remember(backdrop) { CouiBlurProvider(backdrop) }
        CompositionLocalProvider(
            LocalCouiBackdrop provides backdrop,
            LocalPopupMaterialBlur provides blurProvider,
            LocalPanelMaterialBlur provides blurProvider
        ) {
            CouiScaffold(contentWindowInsets = WindowInsets(0, 0, 0, 0)) {
                Box(Modifier.fillMaxSize().layerBackdrop(backdrop)) { content() }
            }
        }
    } else {
        content()
    }
}
