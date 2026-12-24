package com.eathemeat.transkit.main.ui.icon

/**
 * author: PeterX
 * time: 2026/12/19 8:17
 */
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val JIcons.COMMON.bluetooth: ImageVector
    get() {
        if (_bluetooth != null) {
            return _bluetooth!!
        }
        _bluetooth =
            ImageVector.Builder(
                name = "bluetooth",
                defaultWidth = 48.dp,
                defaultHeight = 48.dp,
                viewportWidth = 48f,
                viewportHeight = 48f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(22.5f, 43.3f)
                        verticalLineTo(27.6f)
                        lineToRelative(-9.7f, 9.7f)
                        lineTo(10.7f, 35.2f)
                        lineTo(21.9f, 24f)
                        lineTo(10.7f, 12.8f)
                        lineToRelative(2.1f, -2.1f)
                        lineToRelative(9.7f, 9.7f)
                        verticalLineTo(4.7f)
                        horizontalLineTo(24f)
                        lineTo(34.7f, 15.4f)
                        lineTo(26.1f, 24f)
                        lineToRelative(8.6f, 8.6f)
                        lineTo(24f, 43.3f)
                        horizontalLineTo(22.5f)
                        close()
                        moveToRelative(3f, -22.9f)
                        lineToRelative(5f, -5f)
                        lineToRelative(-5f, -4.9f)
                        verticalLineToRelative(9.9f)
                        close()
                        moveToRelative(0f, 17.1f)
                        lineToRelative(5f, -4.9f)
                        lineToRelative(-5f, -5f)
                        verticalLineToRelative(9.9f)
                        close()
                    }
                }
                .build()
        return _bluetooth!!
    }

private var _bluetooth: ImageVector? = null