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
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.Button as MaterialButton
import androidx.compose.material3.ButtonDefaults as MaterialButtonDefaults
import androidx.compose.material3.ButtonColors as MaterialButtonColors
import androidx.compose.material3.OutlinedButton as MaterialOutlinedButton
import androidx.compose.material3.TextButton as MaterialTextButton
import io.github.suqi8.coui.kmp.basic.Button as CouiButton
import io.github.suqi8.coui.kmp.basic.ButtonDefaults as CouiButtonDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.WavyProgressIndicatorDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.suqi8.coui.kmp.basic.COUIScrollBehavior
import io.github.suqi8.coui.kmp.basic.ScrollBehavior
import io.github.suqi8.coui.kmp.basic.Card as CouiCard
import io.github.suqi8.coui.kmp.basic.CardListGroup as CouiCardListGroup
import io.github.suqi8.coui.kmp.blur.Backdrop
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.MaterialBlendMode
import io.github.suqi8.coui.kmp.blur.MaterialBlurStyle
import io.github.suqi8.coui.kmp.blur.TopAppBarGlow
import io.github.suqi8.coui.kmp.blur.TopBarMaterialTier
import io.github.suqi8.coui.kmp.blur.ViewBlurDefaults
import io.github.suqi8.coui.kmp.blur.ViewBlurStyle
import io.github.suqi8.coui.kmp.blur.couiMaterialBlur
import io.github.suqi8.coui.kmp.blur.couiViewBlur
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.blur.rememberLayerBackdrop
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.Add
import io.github.suqi8.coui.kmp.icon.extended.Back
import io.github.suqi8.coui.kmp.icon.extended.ChevronForward
import io.github.suqi8.coui.kmp.icon.extended.Close
import io.github.suqi8.coui.kmp.icon.extended.Delete
import io.github.suqi8.coui.kmp.icon.extended.Download
import io.github.suqi8.coui.kmp.icon.extended.Edit
import io.github.suqi8.coui.kmp.icon.extended.ExpandMore
import io.github.suqi8.coui.kmp.icon.extended.Favorites
import io.github.suqi8.coui.kmp.icon.extended.Home
import io.github.suqi8.coui.kmp.icon.extended.Info
import io.github.suqi8.coui.kmp.icon.extended.Lock
import io.github.suqi8.coui.kmp.icon.extended.More
import io.github.suqi8.coui.kmp.icon.extended.Ok
import io.github.suqi8.coui.kmp.icon.extended.Recent
import io.github.suqi8.coui.kmp.icon.extended.Refresh
import io.github.suqi8.coui.kmp.icon.extended.Search
import io.github.suqi8.coui.kmp.icon.extended.Settings
import io.github.suqi8.coui.kmp.icon.extended.Share
import io.github.suqi8.coui.kmp.icon.extended.Unlock
import io.github.suqi8.coui.kmp.basic.SearchBar as CouiSearchBar
import io.github.suqi8.coui.kmp.basic.InputView as CouiInputView
import io.github.suqi8.coui.kmp.basic.InputField as CouiInputField
import io.github.suqi8.coui.kmp.basic.CircularProgressIndicator as CouiCircularProgressIndicator
import io.github.suqi8.coui.kmp.basic.IconButton as CouiIconButton
import io.github.suqi8.coui.kmp.basic.LinearProgressIndicator as CouiLinearProgressIndicator
import io.github.suqi8.coui.kmp.basic.RotatingProgressIndicator as CouiRotatingProgressIndicator
import io.github.suqi8.coui.kmp.basic.ProgressIndicatorDefaults as CouiProgressIndicatorDefaults
import io.github.suqi8.coui.kmp.basic.Scaffold as CouiScaffold
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar as CouiSmallTopAppBar
import io.github.suqi8.coui.kmp.basic.Switch as CouiSwitch
import io.github.suqi8.coui.kmp.basic.TextField as CouiTextField
import io.github.suqi8.coui.kmp.squircle.SquircleShape
import io.github.suqi8.coui.kmp.squircle.addSquircleRect
import io.github.suqi8.coui.kmp.theme.COUIRoundCorner
import io.github.suqi8.coui.kmp.overlay.OverlayDialog as CouiOverlayDialog
import io.github.suqi8.coui.kmp.preference.ArrowPreference as CouiArrowPreference
import io.github.suqi8.coui.kmp.theme.ColorSchemeMode as CouiColorSchemeMode
import io.github.suqi8.coui.kmp.theme.COUITheme as CouiTheme
import io.github.suqi8.coui.kmp.theme.COUIThemeColor as CouiThemeColor
import io.github.suqi8.coui.kmp.theme.TextStyles as CouiTextStyles
import io.github.suqi8.coui.kmp.theme.ThemeController as CouiThemeController
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.LocalPanelMaterialBlur
import io.github.suqi8.coui.kmp.effect.LocalPopupMaterialBlur
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.effect.MaterialBackdropSpec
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

/** COUI 选项图标配色：按序号/标识从固定调色盘取色，深浅模式各一套。 */
@Composable
internal fun couiOptionColor(key: Any?): Color {
    val dark = LocalAppDark.current
    val lightPalette = listOf(
        Color(0xFF1E88E5), Color(0xFF43A047), Color(0xFFF57C00), Color(0xFF8E24AA),
        Color(0xFFD81B60), Color(0xFF00897B), Color(0xFFE64A19), Color(0xFF3949AB)
    )
    val darkPalette = listOf(
        Color(0xFF64B5F6), Color(0xFF81C784), Color(0xFFFFB74D), Color(0xFFBA68C8),
        Color(0xFFF06292), Color(0xFF4DB6AC), Color(0xFFFF8A65), Color(0xFF7986CB)
    )
    val palette = if (dark) darkPalette else lightPalette
    val raw = when (key) {
        is Int -> key
        else -> key?.hashCode() ?: 0
    }
    val index = ((raw % palette.size) + palette.size) % palette.size
    return palette[index]
}

/** 当前是否使用 COUI（ColorOS 17）主题风格 */
internal val LocalCouiStyle = staticCompositionLocalOf { false }

/** 当前实际深浅模式（COUI 颜色与卡片需要按模式取官方预设值） */
internal val LocalAppDark = staticCompositionLocalOf { false }

/** COUI 页面录制层：供顶栏材质模糊、弹窗与底部面板共享背景源。 */
internal val LocalCouiBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }

/** 当前 COUI 页面的滚动行为：顶栏光晕与折叠随列表滚动联动。 */
internal val LocalCouiScrollBehavior = staticCompositionLocalOf<ScrollBehavior?> { null }

/** COUI 弹窗里的动作按钮样式：透明文字 / 次级胶囊 / 主按钮胶囊。 */
internal enum class CouiDialogActionStyle { None, Primary, Secondary, Danger }

internal val LocalCouiDialogActionStyle = staticCompositionLocalOf { CouiDialogActionStyle.None }

/** 网页（WebView）等无法被 Compose 背景录制的页面：COUI 浮层改为不透明回退，避免灰边与透明穿透。 */
internal val LocalCouiOpaqueOverlay = staticCompositionLocalOf { false }

private class CouiBackdropProvider(private val backdrop: Backdrop) : MaterialBackdropProvider {
    override fun materialBackdrop(spec: MaterialBackdropSpec, shape: Shape): Modifier =
        if (isRuntimeShaderSupported()) {
            Modifier.couiViewBlur(
                backdrop = backdrop,
                style = ViewBlurStyle(
                    blurRadiusPx = spec.blurRadiusPx,
                    layer1 = spec.layer1,
                    mode1 = spec.mode1,
                    layer2 = spec.layer2,
                    mode2 = spec.mode2
                ),
                shape = shape
            )
        } else Modifier
}

private class CouiBlurProvider(
    private val backdrop: Backdrop,
    private val fallbackColor: Color
) : MaterialBlurProvider {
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
        // 先铺一层不透明底色：背景录制缺失（如 WebView 等平台视图）或采样被跳过时，
        // 面板仍保持不透明，不会把后面的页面内容透出来。
        return Modifier.background(fallbackColor, shape)
            .couiMaterialBlur(backdrop = backdrop, style = style, shape = shape)
    }
}

/** 将 COUI 平滑圆角适配为 Material3 Shapes 所需的 CornerBasedShape。 */
@Immutable
private class CouiShape(
    private val weight: Float,
    topStart: CornerSize,
    topEnd: CornerSize,
    bottomEnd: CornerSize,
    bottomStart: CornerSize
) : CornerBasedShape(topStart, topEnd, bottomEnd, bottomStart) {
    constructor(radius: Dp, weight: Float) : this(
        weight, CornerSize(radius), CornerSize(radius), CornerSize(radius), CornerSize(radius)
    )

    override fun createOutline(
        size: Size,
        topStart: Float,
        topEnd: Float,
        bottomEnd: Float,
        bottomStart: Float,
        layoutDirection: LayoutDirection
    ): Outline {
        if (topStart == topEnd && topStart == bottomEnd && topStart == bottomStart) {
            // CornerBasedShape already resolved the radius to pixels.
            return SquircleShape(topStart.dp, weight).createOutline(size, layoutDirection, Density(1f))
        }

        // Material3 can copy a shape with different start and end corners.
        val ltr = layoutDirection == LayoutDirection.Ltr
        return Outline.Generic(Path().apply {
            addSquircleRect(
                rect = Rect(0f, 0f, size.width, size.height),
                topLeft = if (ltr) topStart else topEnd,
                topRight = if (ltr) topEnd else topStart,
                bottomRight = if (ltr) bottomEnd else bottomStart,
                bottomLeft = if (ltr) bottomStart else bottomEnd,
                weight = weight
            )
        })
    }

    override fun copy(
        topStart: CornerSize,
        topEnd: CornerSize,
        bottomEnd: CornerSize,
        bottomStart: CornerSize
    ): CornerBasedShape = CouiShape(weight, topStart, topEnd, bottomEnd, bottomStart)

    override fun equals(other: Any?): Boolean =
        other is CouiShape && weight == other.weight &&
            topStart == other.topStart && topEnd == other.topEnd &&
            bottomEnd == other.bottomEnd && bottomStart == other.bottomStart

    override fun hashCode(): Int {
        var result = weight.hashCode()
        result = 31 * result + topStart.hashCode()
        result = 31 * result + topEnd.hashCode()
        result = 31 * result + bottomEnd.hashCode()
        return 31 * result + bottomStart.hashCode()
    }
}

/** COUI 官方全圆软胶囊：72dp 覆盖任意高度，权重 1.0。 */
val CouiCapsuleShape: Shape = SquircleShape(COUIRoundCorner.Full, COUIRoundCorner.CapsuleWeight)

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
    if (LocalCouiStyle.current) SquircleShape(45.dp, COUIRoundCorner.Large.Weight) else RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)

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
    CouiLinearProgressIndicator(
        modifier = modifier,
        progress = null,
        colors = CouiProgressIndicatorDefaults.progressIndicatorColors(
            foregroundColor = color ?: CouiTheme.colorScheme.primary,
            backgroundColor = trackColor ?: CouiTheme.colorScheme.divider
        )
    )
}

/** COUI 确定态进度条：4dp 细轨 + 胶囊填充；MD3 由调用方继续使用波浪条 */
@Composable
fun AppProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color? = null
) {
    if (LocalCouiStyle.current) {
        CouiLinearProgressIndicator(
            modifier = modifier,
            progress = progress.coerceIn(0f, 1f),
            colors = CouiProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = color ?: CouiTheme.colorScheme.primary
            )
        )
        return
    }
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

/** 搜索框：COUI 使用官方 SearchBar + InputField 玻璃胶囊，MD3 使用紧凑搜索框。 */
@Composable
fun AppSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    if (LocalCouiStyle.current) {
        CouiSearchBar(
            inputField = {
                CouiInputField(
                    query = value,
                    onQueryChange = onValueChange,
                    onSearch = { onSearch() },
                    expanded = false,
                    onExpandedChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    label = label,
                    enabled = enabled,
                    leadingIcon = leadingIcon
                )
            },
            onExpandedChange = {},
            expanded = false,
            insideMargin = DpSize(0.dp, 6.dp),
            modifier = modifier
        ) {}
    } else {
        // MD3 紧凑搜索框：高度适中，放大镜与占位/输入文字垂直居中对齐
        val scheme = MaterialTheme.colorScheme
        Surface(
            modifier = modifier.height(32.dp),
            shape = RoundedCornerShape(16.dp),
            color = scheme.surfaceContainerHigh,
            border = BorderStroke(1.dp, scheme.outlineVariant)
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(color = scheme.onSurface),
                cursorBrush = SolidColor(scheme.primary),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                decorationBox = { innerTextField ->
                    Row(
                        Modifier.fillMaxSize().padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (leadingIcon != null) {
                            leadingIcon()
                        } else {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = null,
                                tint = scheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                            if (value.isEmpty() && label.isNotBlank()) {
                                Text(
                                    label,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = scheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                            innerTextField()
                        }
                    }
                }
            )
        }
    }
}

/** 输入框：COUI 使用官方 TextField，MD3 保持 OutlinedTextField。 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    singleLine: Boolean = false,
    minLines: Int = 1,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    showClearButton: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    if (LocalCouiStyle.current) {
        Column(modifier) {
            CouiInputView(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                title = label.orEmpty(),
                label = "",
                enabled = enabled,
                showClearButton = showClearButton,
                errorMessage = if (isError) supportingText.orEmpty() else "",
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                singleLine = singleLine,
                maxLines = maxLines,
                leadingIcon = leadingIcon,
                trailingIcon = trailingIcon
            )
            if (!supportingText.isNullOrBlank() && !isError) {
                Text(
                    supportingText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
        }
    } else {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            label = if (label != null) {
                { Text(label) }
            } else null,
            supportingText = if (supportingText != null) {
                { Text(supportingText) }
            } else null,
            isError = isError,
            singleLine = singleLine,
            minLines = minLines,
            maxLines = maxLines,
            enabled = enabled,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions
        )
    }
}

/** 页面/弹窗加载圈：COUI 使用官方 CircularProgressIndicator，MD3 使用 Material CircularProgressIndicator。 */
@Composable
fun AppLoadingSpinner(modifier: Modifier = Modifier, size: Dp = 48.dp) {
    if (LocalCouiStyle.current) {
        CouiCircularProgressIndicator(
            modifier = modifier,
            progress = null,
            size = size,
            strokeWidth = if (size >= 40.dp) 3.dp else 2.dp
        )
    } else {
        ContainedLoadingIndicator(modifier = modifier.size(size))
    }
}

/** 按钮内加载图标：COUI 使用官方 RotatingProgressIndicator，MD3 使用 Material CircularProgressIndicator。 */
@Composable
fun AppButtonSpinner(modifier: Modifier = Modifier, size: Dp = 18.dp, color: Color? = null) {
    if (LocalCouiStyle.current) {
        CouiRotatingProgressIndicator(
            modifier = modifier,
            color = color ?: CouiProgressIndicatorDefaults.rotatingProgressIndicatorColor(),
            size = size,
            ringDiameter = size - 2.dp,
            strokeWidth = 2.dp
        )
    } else {
        androidx.compose.material3.CircularProgressIndicator(
            modifier = modifier.size(size),
            strokeWidth = 2.dp,
            color = color ?: MaterialTheme.colorScheme.primary
        )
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

private fun couiIconFor(vector: ImageVector): ImageVector? {
    val name = vector.name
    val iconName = name.substringAfterLast('.')
    return when {
        iconName == "MoreVert" || iconName == "MoreHoriz" || iconName == "More" -> COUIIcons.More
        name.contains("ArrowBack") || name.contains("Back") -> COUIIcons.Back
        name.contains("ArrowForward") || name.contains("KeyboardArrowRight") || name.contains("ChevronRight") -> COUIIcons.ChevronForward
        name.contains("ExpandMore") || name.contains("KeyboardArrowDown") -> COUIIcons.ExpandMore
        name.contains("Add") -> COUIIcons.Add
        name.contains("Close") || name.contains("Clear") -> COUIIcons.Close
        name.contains("Delete") -> COUIIcons.Delete
        name.contains("Edit") -> COUIIcons.Edit
        name.contains("Search") -> COUIIcons.Search
        name.contains("Settings") -> COUIIcons.Settings
        name.contains("Home") -> COUIIcons.Home
        name.contains("History") -> COUIIcons.Recent
        name.contains("Info") -> COUIIcons.Info
        name.contains("Share") -> COUIIcons.Share
        name.contains("Download") -> COUIIcons.Download
        name.contains("Refresh") -> COUIIcons.Refresh
        iconName == "Check" || iconName == "CheckCircle" -> COUIIcons.Ok
        iconName == "Lock" -> COUIIcons.Lock
        iconName == "LockOpen" -> COUIIcons.Unlock
        name.contains("Bookmark") || name.contains("Star") || name.contains("Favorite") -> COUIIcons.Favorites
        else -> null
    }
}

/** 图标：COUI 模式优先映射为 ColorOS 17 官方 COUIIcons，MD3 保持原图标。 */
@Composable
fun AppIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current
) {
    val resolved = if (LocalCouiStyle.current) couiIconFor(imageVector) ?: imageVector else imageVector
    Icon(resolved, contentDescription, modifier, tint)
}

@Composable
fun AppIcon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current
) {
    Icon(painter, contentDescription, modifier, tint)
}

/** 主按钮：COUI 使用官方 Button，带 ColorOS 17 材质光感与按压回弹。 */
@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: MaterialButtonColors = MaterialButtonDefaults.buttonColors(),
    content: @Composable RowScope.() -> Unit
) {
    if (LocalCouiStyle.current) {
        val actionStyle = LocalCouiDialogActionStyle.current
        val primary = MaterialTheme.colorScheme.primary
        val onPrimary = MaterialTheme.colorScheme.onPrimary
        val onSurface = MaterialTheme.colorScheme.onSurface
        val isDefaultPrimary = colors.containerColor == primary &&
            colors.contentColor == onPrimary &&
            colors.disabledContainerColor == onSurface.copy(alpha = 0.12f) &&
            colors.disabledContentColor == onSurface.copy(alpha = 0.38f)
        val couiColors = when (actionStyle) {
            CouiDialogActionStyle.Primary -> CouiButtonDefaults.buttonColorsPrimary()
            CouiDialogActionStyle.Secondary -> CouiButtonDefaults.buttonColors()
            CouiDialogActionStyle.Danger -> CouiButtonDefaults.buttonColors(
                color = MaterialTheme.colorScheme.error,
                disabledColor = MaterialTheme.colorScheme.error.copy(alpha = 0.3f),
                contentColor = MaterialTheme.colorScheme.onError,
                disabledContentColor = MaterialTheme.colorScheme.onError.copy(alpha = 0.5f)
            )
            CouiDialogActionStyle.None -> if (isDefaultPrimary) {
                CouiButtonDefaults.buttonColorsPrimary()
            } else {
                CouiButtonDefaults.buttonColors(
                    color = colors.containerColor,
                    disabledColor = colors.disabledContainerColor,
                    contentColor = colors.contentColor,
                    disabledContentColor = colors.disabledContentColor
                )
            }
        }
        val resolvedContent = if (enabled) couiColors.contentColor else couiColors.disabledContentColor
        CouiButton(
            onClick = onClick,
            modifier = if (actionStyle == CouiDialogActionStyle.None) modifier else modifier.fillMaxWidth(),
            enabled = enabled,
            colors = couiColors,
            content = {
                CompositionLocalProvider(LocalContentColor provides resolvedContent) { content() }
            }
        )
    } else {
        MaterialButton(onClick = onClick, modifier = modifier, enabled = enabled, colors = colors, content = content)
    }
}

/** 次级描边按钮：COUI 使用官方次级胶囊按钮。 */
@Composable
fun AppOutlinedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    border: BorderStroke? = null,
    colors: MaterialButtonColors = MaterialButtonDefaults.outlinedButtonColors(),
    content: @Composable RowScope.() -> Unit
) {
    if (LocalCouiStyle.current) {
        val isDefaultOutlined = colors.containerColor == Color.Transparent
        val couiColors = if (isDefaultOutlined) {
            CouiButtonDefaults.buttonColors()
        } else {
            CouiButtonDefaults.buttonColors(
                color = colors.containerColor,
                disabledColor = colors.disabledContainerColor,
                contentColor = colors.contentColor,
                disabledContentColor = colors.disabledContentColor
            )
        }
        val resolvedContent = if (enabled) couiColors.contentColor else couiColors.disabledContentColor
        CouiButton(
            onClick = onClick,
            modifier = if (border != null) modifier.border(border, CouiCapsuleShape) else modifier,
            enabled = enabled,
            colors = couiColors,
            content = {
                CompositionLocalProvider(LocalContentColor provides resolvedContent) { content() }
            }
        )
    } else {
        MaterialOutlinedButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            border = border ?: MaterialButtonDefaults.outlinedButtonBorder(enabled),
            colors = colors,
            content = content
        )
    }
}

/** 文字按钮：COUI 使用官方透明材质胶囊按钮。 */
@Composable
fun AppTextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
    content: @Composable RowScope.() -> Unit
) {
    if (LocalCouiStyle.current) {
        val actionStyle = LocalCouiDialogActionStyle.current
        val couiColors = when (actionStyle) {
            CouiDialogActionStyle.Primary -> CouiButtonDefaults.buttonColorsPrimary()
            CouiDialogActionStyle.Secondary -> CouiButtonDefaults.buttonColors()
            CouiDialogActionStyle.Danger -> CouiButtonDefaults.buttonColors(
                color = MaterialTheme.colorScheme.error,
                disabledColor = MaterialTheme.colorScheme.error.copy(alpha = 0.3f),
                contentColor = MaterialTheme.colorScheme.onError,
                disabledContentColor = MaterialTheme.colorScheme.onError.copy(alpha = 0.5f)
            )
            CouiDialogActionStyle.None -> CouiButtonDefaults.buttonColors(
                color = Color.Transparent,
                disabledColor = Color.Transparent,
                contentColor = CouiTheme.colorScheme.primary,
                disabledContentColor = CouiTheme.colorScheme.labelTertiary
            )
        }
        val resolvedContent = if (enabled) couiColors.contentColor else couiColors.disabledContentColor
        CouiButton(
            onClick = onClick,
            modifier = if (actionStyle == CouiDialogActionStyle.None) modifier else modifier.fillMaxWidth(),
            enabled = enabled,
            minWidth = if (actionStyle == CouiDialogActionStyle.None) 0.dp else CouiButtonDefaults.MinWidth,
            insideMargin = if (actionStyle == CouiDialogActionStyle.None) contentPadding else CouiButtonDefaults.InsideMargin,
            colors = couiColors,
            content = {
                CompositionLocalProvider(LocalContentColor provides resolvedContent) { content() }
            }
        )
    } else {
        MaterialTextButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            contentPadding = contentPadding,
            content = content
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
    material: Boolean = true,
    content: @Composable () -> Unit
) {
    if (LocalCouiStyle.current) {
        CouiIconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            material = material,
            content = content
        )
    } else {
        IconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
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
 * 底部面板：MD3 使用 Material ModalBottomSheet，COUI 使用官方 OverlayDialog 悬浮弹窗。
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
        CouiOverlayDialog(
            show = true,
            onDismissRequest = onDismissRequest,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                CompositionLocalProvider(LocalContentColor provides CouiTheme.colorScheme.labelPrimary) {
                    Column(Modifier.fillMaxWidth().padding(top = 8.dp), content = content)
                }
            },
            content = {}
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
        val backdrop = rememberPageBackdropCompat()
        val fallbackSurface = CouiTheme.colorScheme.surface
        val blurProvider = remember(backdrop, fallbackSurface) { backdrop?.let { CouiBlurProvider(it, fallbackSurface) } }
        val backdropProvider = remember(backdrop) { backdrop?.let { CouiBackdropProvider(it) } }
        val scrollBehavior = COUIScrollBehavior()
        CompositionLocalProvider(
            LocalCouiScrollBehavior provides scrollBehavior,
            LocalCouiBackdrop provides backdrop,
            LocalPopupMaterialBlur provides blurProvider,
            LocalPanelMaterialBlur provides blurProvider
        ) {
            CouiScaffold(
                topBar = {
                    CompositionLocalProvider(
                        LocalCouiScrollBehavior provides scrollBehavior,
                        LocalCouiBackdrop provides backdrop
                    ) { topBar() }
                },
                bottomBar = {
                    CompositionLocalProvider(
                        LocalCouiBackdrop provides backdrop,
                        LocalMaterialBackdrop provides backdropProvider
                    ) { bottomBar() }
                },
                contentWindowInsets = contentWindowInsets,
                floatingActionButton = {
                    CompositionLocalProvider(
                        LocalCouiBackdrop provides backdrop,
                        LocalMaterialBackdrop provides backdropProvider
                    ) { floatingActionButton() }
                },
                content = { padding ->
                    Box(
                        Modifier.fillMaxSize()
                            .nestedScroll(scrollBehavior.nestedScrollConnection)
                            .then(if (backdrop != null) Modifier.layerBackdrop(backdrop) else Modifier)
                    ) { content(padding) }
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
    val scrollBehavior = LocalCouiScrollBehavior.current
    val dark = LocalAppDark.current
    val glow: (@Composable BoxScope.() -> Unit)? = if (backdrop != null) {
        {
            TopAppBarGlow(
                backdrop = backdrop,
                scrollOffsetPx = { scrollBehavior?.state?.glowScrollOffsetPx ?: 0f },
                isDark = dark,
                baseColor = CouiTheme.colorScheme.backgroundWithCard,
                enabled = true
            )
        }
    } else null
    CouiSmallTopAppBar(
        title = title,
        navigationIcon = navigationIcon,
        actions = actions,
        color = if (glow != null) Color.Transparent else CouiTheme.colorScheme.backgroundWithCard,
        scrollBehavior = scrollBehavior,
        showDivider = false,
        glow = glow
    )
}

/** 根级 COUI Scaffold：为全应用提供 Overlay 弹层宿主与材质模糊背景源。 */
@Composable
fun CouiRootScaffold(enabled: Boolean, content: @Composable () -> Unit) {
    if (enabled) {
        val backdrop = rememberPageBackdropCompat()
        val fallbackSurface = CouiTheme.colorScheme.surface
        val blurProvider = remember(backdrop, fallbackSurface) { backdrop?.let { CouiBlurProvider(it, fallbackSurface) } }
        CompositionLocalProvider(
            LocalCouiBackdrop provides backdrop,
            LocalPopupMaterialBlur provides blurProvider,
            LocalPanelMaterialBlur provides blurProvider,
            LocalContentColor provides CouiTheme.colorScheme.labelPrimary
        ) {
            CouiScaffold(contentWindowInsets = WindowInsets(0, 0, 0, 0)) {
                Box(
                    Modifier.fillMaxSize()
                        .then(if (backdrop != null) Modifier.layerBackdrop(backdrop) else Modifier)
                ) { content() }
            }
        }
    } else {
        content()
    }
}

/** 仅在运行时着色器可用时录制页面背景；否则返回 null，保留 COUI 的不透明回退。 */
@Composable
private fun rememberPageBackdropCompat(): LayerBackdrop? {
    val supported = remember { isRuntimeShaderSupported() }
    if (!supported) return null
    return rememberLayerBackdrop(backgroundColor = CouiTheme.colorScheme.backgroundWithCard)
}
