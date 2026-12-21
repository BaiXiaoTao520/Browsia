/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.zex.zexbrowse.ui

import android.graphics.Paint
import android.graphics.RuntimeShader
import android.os.Build
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import kotlin.math.cos
import kotlin.math.sin

private fun fsin(x: Float): Float = sin(x.toDouble()).toFloat()
private fun fcos(x: Float): Float = cos(x.toDouble()).toFloat()

private const val HOME_SHADER_SOURCE = """
uniform float2 uResolution;
uniform float uTime;
uniform float4 uBase;
uniform float4 uC1;
uniform float4 uC2;
uniform float4 uC3;
uniform float4 uC4;
uniform float uStrength;

float hash(float2 p) {
    return fract(sin(dot(p, float2(127.1, 311.7))) * 43758.5453);
}

float blob(float2 p, float2 center, float radius, float t) {
    float2 d = p - center;
    float r = length(d);
    float wobble = sin(d.x * 9.0 + t) * 0.025 + cos(d.y * 9.0 + t * 0.8) * 0.025;
    return 1.0 - smoothstep(0.0, radius, r + wobble);
}

half4 main(float2 fragCoord) {
    float2 res = max(uResolution, float2(1.0, 1.0));
    float2 uv = fragCoord / res;
    float aspect = res.x / res.y;
    float2 p = float2(uv.x * aspect, uv.y);
    float t = uTime;

    float2 c1 = float2(0.24 * aspect + sin(t * 0.70) * 0.08, 0.20 + cos(t * 0.62) * 0.06);
    float2 c2 = float2(0.76 * aspect + cos(t * 0.53) * 0.09, 0.30 + sin(t * 0.78) * 0.07);
    float2 c3 = float2(0.46 * aspect + sin(t * 0.47 + 2.0) * 0.12, 0.68 + cos(t * 0.58) * 0.08);
    float2 c4 = float2(0.16 * aspect + cos(t * 0.41 + 1.0) * 0.07, 0.84 + sin(t * 0.66) * 0.05);

    float b1 = blob(p, c1, 0.58, t * 0.9);
    float b2 = blob(p, c2, 0.52, t * 0.8 + 1.5);
    float b3 = blob(p, c3, 0.64, t * 0.7 + 3.0);
    float b4 = blob(p, c4, 0.52, t * 0.85 + 4.5);

    float3 col = uBase.rgb;
    col = mix(col, uC1.rgb, b1 * uStrength);
    col = mix(col, uC2.rgb, b2 * uStrength * 0.92);
    col = mix(col, uC3.rgb, b3 * uStrength * 0.86);
    col = mix(col, uC4.rgb, b4 * uStrength * 0.78);

    // 底部向页面底色淡出，保证下方卡片与文字可读
    float fade = smoothstep(0.52, 1.0, uv.y);
    col = mix(col, uBase.rgb, fade * 0.62);

    // 轻微流动颗粒，增加材质感
    float grain = hash(fragCoord * 0.55 + float2(t * 13.0, t * 7.0)) - 0.5;
    col += grain * 0.012;

    return half4(clamp(col, 0.0, 1.0), 1.0);
}
"""

/**
 * 首页全屏动态着色器背景。
 *
 * Android 13+ 使用 AGSL RuntimeShader 绘制流动的光斑着色器；
 * 低版本自动回退为同风格的径向渐变，保证兼容性。
 */
@Composable
internal fun HomeShaderBackground(
    modifier: Modifier = Modifier,
    colors: List<Color>,
    baseColor: Color,
    dark: Boolean
) {
    val transition = rememberInfiniteTransition(label = "homeShaderBackground")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18_000, easing = LinearEasing)
        ),
        label = "homeShaderPhase"
    )
    val c1 = colors.getOrElse(0) { baseColor }
    val c2 = colors.getOrElse(1) { c1 }
    val c3 = colors.getOrElse(2) { c1 }
    val c4 = colors.getOrElse(3) { c1 }
    val strength = if (dark) 0.52f else 0.40f

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val shader = remember {
            runCatching { RuntimeShader(HOME_SHADER_SOURCE) }.getOrNull()
        }
        val paint = remember { Paint().apply { isAntiAlias = false } }
        if (shader != null) {
            Canvas(modifier.fillMaxSize()) {
                val t = phase * 14f
                shader.setFloatUniform("uResolution", size.width.coerceAtLeast(1f), size.height.coerceAtLeast(1f))
                shader.setFloatUniform("uTime", t)
                shader.setFloatUniform("uBase", baseColor.red, baseColor.green, baseColor.blue, 1f)
                shader.setFloatUniform("uC1", c1.red, c1.green, c1.blue, 1f)
                shader.setFloatUniform("uC2", c2.red, c2.green, c2.blue, 1f)
                shader.setFloatUniform("uC3", c3.red, c3.green, c3.blue, 1f)
                shader.setFloatUniform("uC4", c4.red, c4.green, c4.blue, 1f)
                shader.setFloatUniform("uStrength", strength)
                paint.shader = shader
                drawIntoCanvas { canvas ->
                    canvas.nativeCanvas.drawRect(0f, 0f, size.width, size.height, paint)
                }
            }
            return
        }
    }

    // Android 12 及以下回退：动态径向光斑渐变
    Canvas(modifier.fillMaxSize()) {
        val t = phase * 6.2831853f
        val w = size.width
        val h = size.height
        drawRect(Brush.verticalGradient(listOf(baseColor, baseColor)))
        val blobs = listOf(
            Triple(c1, Offset(w * (0.25f + 0.08f * fsin(t)), h * (0.20f + 0.06f * fcos(t * 0.8f))), w * 0.55f),
            Triple(c2, Offset(w * (0.75f + 0.09f * fcos(t * 0.7f)), h * (0.30f + 0.07f * fsin(t))), w * 0.50f),
            Triple(c3, Offset(w * (0.45f + 0.10f * fsin(t * 0.6f + 2f)), h * (0.68f + 0.08f * fcos(t * 0.9f))), w * 0.60f),
            Triple(c4, Offset(w * (0.16f + 0.07f * fcos(t * 0.5f + 1f)), h * (0.84f + 0.05f * fsin(t * 0.8f))), w * 0.48f)
        )
        blobs.forEach { (color, center, radius) ->
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color.copy(alpha = strength), color.copy(alpha = strength * 0.35f), Color.Transparent),
                    center = center,
                    radius = radius
                ),
                radius = radius,
                center = center
            )
        }
        drawRect(
            Brush.verticalGradient(
                0.0f to Color.Transparent,
                0.52f to Color.Transparent,
                1.0f to baseColor.copy(alpha = 0.62f)
            )
        )
    }
}
