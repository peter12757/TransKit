package com.eathemeat.transkit.main.ui.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * author: PeterX
 * time: 2026/12/19 7:14
 */
fun Modifier.dashBorder(
    color: Color = Color.Black,
    width: Dp = 1.dp,
    cornerRadiusDp: Dp = 0.dp,
    dashLength: Dp = 5.dp
) = drawBehind {
    drawRoundRect(
        color = color,
        style = Stroke(
            width = width.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                // intervals 数组交替表示实线段和空白段的长度
                intervals = floatArrayOf(dashLength.toPx(), dashLength.toPx()),
                phase = 0f
            )
        ),
        cornerRadius = CornerRadius(cornerRadiusDp.toPx())
    )
}