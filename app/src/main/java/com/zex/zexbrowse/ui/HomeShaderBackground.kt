/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.zex.zexbrowse.ui

import android.graphics.Paint
import android.graphics.RuntimeShader
import android.os.Build
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalConfiguration
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

private fun fsin(x: Float): Float = sin(x.toDouble()).toFloat()
private fun fcos(x: Float): Float = cos(x.toDouble()).toFloat()

/**
 * HyperOS 3 背景着色器预设参数。
 * 参数与配色来自 Miuix 示例中的 HyperOS 3（OS3）官方背景效果实现（Apache-2.0）。
 */
private class HyperOs3BgPreset(
    val points: FloatArray,
    val colors1: FloatArray,
    val colors2: FloatArray,
    val colors3: FloatArray,
    val colorInterpPeriod: Float,
    val lightOffset: Float,
    val saturateOffset: Float,
    val pointOffset: Float
)

private val OS3_PHONE_LIGHT = HyperOs3BgPreset(
    points = floatArrayOf(0.8f, 0.2f, 1.0f, 0.8f, 0.9f, 1.0f, 0.2f, 0.9f, 1.0f, 0.2f, 0.2f, 1.0f),
    colors1 = floatArrayOf(1.0f, 0.9f, 0.94f, 1.0f, 1.0f, 0.84f, 0.89f, 1.0f, 0.97f, 0.73f, 0.82f, 1.0f, 0.64f, 0.65f, 0.98f, 1.0f),
    colors2 = floatArrayOf(0.58f, 0.74f, 1.0f, 1.0f, 1.0f, 0.9f, 0.93f, 1.0f, 0.74f, 0.76f, 1.0f, 1.0f, 0.97f, 0.77f, 0.84f, 1.0f),
    colors3 = floatArrayOf(0.98f, 0.86f, 0.9f, 1.0f, 0.6f, 0.73f, 0.98f, 1.0f, 0.92f, 0.93f, 1.0f, 1.0f, 0.56f, 0.69f, 1.0f, 1.0f),
    colorInterpPeriod = 5.0f,
    lightOffset = 0.1f,
    saturateOffset = 0.2f,
    pointOffset = 0.2f
)

private val OS3_PHONE_DARK = HyperOs3BgPreset(
    points = floatArrayOf(0.8f, 0.2f, 1.0f, 0.8f, 0.9f, 1.0f, 0.2f, 0.9f, 1.0f, 0.2f, 0.2f, 1.0f),
    colors1 = floatArrayOf(0.2f, 0.06f, 0.88f, 0.4f, 0.3f, 0.14f, 0.55f, 0.5f, 0.0f, 0.64f, 0.96f, 0.5f, 0.11f, 0.16f, 0.83f, 0.4f),
    colors2 = floatArrayOf(0.07f, 0.15f, 0.79f, 0.5f, 0.62f, 0.21f, 0.67f, 0.5f, 0.06f, 0.25f, 0.84f, 0.5f, 0.0f, 0.2f, 0.78f, 0.5f),
    colors3 = floatArrayOf(0.58f, 0.3f, 0.74f, 0.4f, 0.27f, 0.18f, 0.6f, 0.5f, 0.66f, 0.26f, 0.62f, 0.5f, 0.12f, 0.16f, 0.7f, 0.6f),
    colorInterpPeriod = 8.0f,
    lightOffset = 0.0f,
    saturateOffset = 0.17f,
    pointOffset = 0.4f
)

private val OS3_PAD_LIGHT = HyperOs3BgPreset(
    points = floatArrayOf(0.8f, 0.2f, 1.0f, 0.8f, 0.9f, 1.0f, 0.2f, 0.9f, 1.0f, 0.2f, 0.2f, 1.0f),
    colors1 = floatArrayOf(0.99f, 0.77f, 0.86f, 1.0f, 0.74f, 0.76f, 1.0f, 1.0f, 0.72f, 0.74f, 1.0f, 1.0f, 0.98f, 0.76f, 0.8f, 1.0f),
    colors2 = floatArrayOf(0.66f, 0.75f, 1.0f, 1.0f, 1.0f, 0.86f, 0.91f, 1.0f, 0.74f, 0.76f, 1.0f, 1.0f, 0.97f, 0.77f, 0.84f, 1.0f),
    colors3 = floatArrayOf(0.97f, 0.79f, 0.85f, 1.0f, 0.65f, 0.68f, 0.98f, 1.0f, 0.66f, 0.77f, 1.0f, 1.0f, 0.72f, 0.73f, 0.98f, 1.0f),
    colorInterpPeriod = 7.0f,
    lightOffset = 0.1f,
    saturateOffset = 0.2f,
    pointOffset = 0.2f
)

private val OS3_PAD_DARK = HyperOs3BgPreset(
    points = floatArrayOf(0.8f, 0.2f, 1.0f, 0.8f, 0.9f, 1.0f, 0.2f, 0.9f, 1.0f, 0.2f, 0.2f, 1.0f),
    colors1 = floatArrayOf(0.66f, 0.26f, 0.62f, 0.4f, 0.06f, 0.25f, 0.84f, 0.5f, 0.0f, 0.64f, 0.96f, 0.5f, 0.14f, 0.18f, 0.55f, 0.5f),
    colors2 = floatArrayOf(0.07f, 0.15f, 0.79f, 0.5f, 0.11f, 0.16f, 0.83f, 0.5f, 0.06f, 0.25f, 0.84f, 0.5f, 0.66f, 0.26f, 0.62f, 0.5f),
    colors3 = floatArrayOf(0.58f, 0.3f, 0.74f, 0.5f, 0.11f, 0.16f, 0.83f, 0.5f, 0.66f, 0.26f, 0.62f, 0.5f, 0.27f, 0.18f, 0.6f, 0.6f),
    colorInterpPeriod = 7.0f,
    lightOffset = 0.0f,
    saturateOffset = 0.0f,
    pointOffset = 0.2f
)

private const val OS3_BG_SHADER = """
    uniform vec2 uResolution;
    uniform float uAnimTime;
    uniform vec4 uBound;
    uniform float uTranslateY;
    uniform vec3 uPoints[4];
    uniform vec2 uPointsAnim[4];
    uniform vec4 uColors[4];
    uniform float uAlphaMulti;
    uniform float uNoiseScale;
    uniform float uPointRadiusMulti;
    uniform float uSaturateOffset;
    uniform float uLightOffset;

    vec3 rgb2hsv(vec3 c) {
        vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);
        vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));
        vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));
        float d = q.x - min(q.w, q.y);
        float e = 1.0e-10;
        return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);
    }

    vec3 hsv2rgb(vec3 c) {
        vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);
        vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);
        return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);
    }

    float hash(vec2 p) {
        vec3 p3 = fract(vec3(p.xyx) * 0.13);
        p3 += dot(p3, p3.yzx + 3.333);
        return fract((p3.x + p3.y) * p3.z);
    }

    float perlin(vec2 x) {
        vec2 i = floor(x); vec2 f = fract(x);

        float a = hash(i); float b = hash(i + vec2(1.0, 0.0));
        float c = hash(i + vec2(0.0, 1.0)); float d = hash(i + vec2(1.0, 1.0));

        vec2 u = f * f * (3.0 - 2.0 * f);
        return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
    }

    float gradientNoise(in vec2 uv) {
        return fract(52.9829189 * fract(dot(uv, vec2(0.06711056, 0.00583715))));
    }

    vec4 main(vec2 fragCoord){
        vec2 vUv = fragCoord/uResolution;
        vUv.y = 1.0-vUv.y;
        vec2 uv = vUv;
        uv -= vec2(0., uTranslateY);
        uv.xy -= uBound.xy;
        uv.xy /= uBound.zw;

        vec4 color = vec4(0.0);
        float noiseValue = perlin(vUv * uNoiseScale + vec2(-uAnimTime, -uAnimTime));

        for (int i = 0; i < 4; i++){
            vec4 pointColor = uColors[i];
            pointColor.rgb *= pointColor.a;
            vec2 point = uPointsAnim[i];
            float rad = uPoints[i].z * uPointRadiusMulti;

            float d = distance(uv, point);
            float pct = smoothstep(rad, 0., d);
            color.rgb = mix(color.rgb, pointColor.rgb, pct);
            color.a = mix(color.a, pointColor.a, pct);
        }

        float oppositeNoise = smoothstep(0., 1., noiseValue);
        color.rgb /= color.a;
        vec3 hsv = rgb2hsv(color.rgb);
        hsv.y = mix(hsv.y, 0.0, oppositeNoise * uSaturateOffset);
        color.rgb = hsv2rgb(hsv);
        color.rgb += oppositeNoise * uLightOffset;

        color.a = clamp(color.a, 0., 1.);
        color.a *= uAlphaMulti;

        color += (10.0 / 255.0) * gradientNoise(fragCoord.xy) - (5.0 / 255.0);
        return vec4(color.rgb * color.a, color.a);
    }
"""

private fun colorsForCycleIndex(preset: HyperOs3BgPreset, index: Int): FloatArray {
    val mod = ((index % 4) + 4) % 4
    return when (mod) {
        1 -> preset.colors1
        3 -> preset.colors3
        else -> preset.colors2
    }
}

/**
 * 首页全屏 HyperOS 3 动态着色器背景。
 *
 * 使用官方 OS3 背景预设配色（非动态主题色）与 AGSL 着色器；
 * 支持颜色过渡动画、动态光斑与 Full Screen Background 范围。
 * Android 13+ 使用 RuntimeShader，低版本回退为同配色径向渐变。
 */
@Composable
internal fun HomeShaderBackground(
    modifier: Modifier = Modifier,
    baseColor: Color,
    dark: Boolean
) {
    val isPad = LocalConfiguration.current.screenWidthDp >= 600
    val preset = remember(isPad, dark) {
        if (isPad) {
            if (dark) OS3_PAD_DARK else OS3_PAD_LIGHT
        } else {
            if (dark) OS3_PHONE_DARK else OS3_PHONE_LIGHT
        }
    }

    val colorStage = remember { Animatable(0f) }
    LaunchedEffect(preset) {
        val animatesColors = !(preset.colors1 contentEquals preset.colors2 && preset.colors2 contentEquals preset.colors3)
        if (!animatesColors) return@LaunchedEffect
        var targetStage = floor(colorStage.value) + 1f
        while (isActive) {
            delay((preset.colorInterpPeriod * 500).toLong())
            colorStage.animateTo(
                targetValue = targetStage,
                animationSpec = spring(dampingRatio = 0.9f, stiffness = 35f)
            )
            targetStage += 1f
        }
    }

    var animTime by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        val origin = withFrameNanos { it }
        while (isActive) {
            withFrameNanos { now ->
                animTime = (now - origin) / 1_000_000_000f
            }
        }
    }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val shader = remember {
            runCatching { RuntimeShader(OS3_BG_SHADER) }.getOrNull()?.also { shader ->
                shader.setFloatUniform("uTranslateY", 0f)
                shader.setFloatUniform("uNoiseScale", 1.5f)
                shader.setFloatUniform("uPointRadiusMulti", 1f)
                shader.setFloatUniform("uAlphaMulti", 1f)
            }
        }
        val paint = remember { Paint().apply { isAntiAlias = false } }
        val pointsAnim = remember { FloatArray(8) }
        val colorsBuffer = remember { FloatArray(16) }
        if (shader != null) {
            Canvas(modifier.fillMaxSize()) {
                val w = size.width.coerceAtLeast(1f)
                val h = size.height.coerceAtLeast(1f)
                drawRect(baseColor)

                // Full Screen Background：效果覆盖 80% 页面高度
                val drawHeight = h * 0.8f
                val heightRatio = drawHeight / h
                val bound = if (w <= h) {
                    floatArrayOf(0f, 1f - heightRatio, 1f, heightRatio)
                } else {
                    val aspectRatio = w / h
                    val contentCenterY = 1f - heightRatio / 2f
                    floatArrayOf(0f, contentCenterY - aspectRatio / 2f, 1f, aspectRatio)
                }

                val time = animTime
                shader.setFloatUniform("uResolution", w, h)
                shader.setFloatUniform("uBound", bound)
                shader.setFloatUniform("uAnimTime", time)
                shader.setFloatUniform("uPoints", preset.points)
                shader.setFloatUniform("uLightOffset", preset.lightOffset)
                shader.setFloatUniform("uSaturateOffset", preset.saturateOffset)

                val offset = preset.pointOffset
                for (i in 0 until 4) {
                    val srcX = preset.points[i * 3]
                    val srcY = preset.points[i * 3 + 1]
                    val animX = srcX + fsin(time + srcY) * offset
                    val animY = srcY + fcos(time + animX) * offset
                    pointsAnim[i * 2] = animX
                    pointsAnim[i * 2 + 1] = animY
                }
                shader.setFloatUniform("uPointsAnim", pointsAnim)

                val stage = colorStage.value
                val base = stage.toInt()
                val fraction = stage - base
                val start = colorsForCycleIndex(preset, base)
                val end = colorsForCycleIndex(preset, base + 1)
                for (i in 0 until 16) {
                    colorsBuffer[i] = start[i] + (end[i] - start[i]) * fraction
                }
                shader.setFloatUniform("uColors", colorsBuffer)

                paint.shader = shader
                drawIntoCanvas { canvas ->
                    canvas.nativeCanvas.drawRect(0f, 0f, w, h, paint)
                }
            }
            return
        }
    }

    // Android 12 及以下回退：使用同一套 OS3 预设配色绘制动态光斑
    Canvas(modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        drawRect(baseColor)
        val t = animTime
        val offset = preset.pointOffset
        for (i in 0 until 4) {
            val srcX = preset.points[i * 3]
            val srcY = preset.points[i * 3 + 1]
            val animX = srcX + fsin(t + srcY) * offset
            val animY = srcY + fcos(t + animX) * offset
            val color = Color(
                preset.colors1[i * 4],
                preset.colors1[i * 4 + 1],
                preset.colors1[i * 4 + 2],
                preset.colors1[i * 4 + 3]
            )
            val center = Offset(w * animX, h * (1f - animY))
            val radius = h * 0.55f * preset.points[i * 3 + 2]
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color.copy(alpha = color.alpha * 0.75f), color.copy(alpha = color.alpha * 0.25f), Color.Transparent),
                    center = center,
                    radius = radius
                ),
                radius = radius,
                center = center
            )
        }
    }
}
