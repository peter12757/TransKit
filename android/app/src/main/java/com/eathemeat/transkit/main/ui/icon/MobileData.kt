package com.eathemeat.transkit.main.ui.icon

/**
 * author: PeterX
 * time: 2026/12/19 8:20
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
public val mobiledata_arrows: ImageVector
    get() {
        if (_mobiledata_arrows != null) {
            return _mobiledata_arrows!!
        }
        _mobiledata_arrows =
            ImageVector.Builder(
                name = "mobiledata_arrows",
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
                        moveTo(15.9f, 19.1f)
                        horizontalLineToRelative(3f)
                        verticalLineTo(36.2f)
                        lineToRelative(3.95f, -3.95f)
                        lineTo(25f, 34.4f)
                        lineTo(17.4f, 42f)
                        lineTo(9.8f, 34.4f)
                        lineToRelative(2.15f, -2.15f)
                        lineTo(15.9f, 36.2f)
                        verticalLineTo(19.1f)
                        close()
                        moveTo(31.55f, 29.45f)
                        horizontalLineToRelative(-3f)
                        verticalLineTo(11.8f)
                        lineTo(24.6f, 15.75f)
                        lineTo(22.45f, 13.6f)
                        lineTo(30.05f, 6f)
                        lineToRelative(7.6f, 7.6f)
                        lineTo(35.5f, 15.75f)
                        lineTo(31.55f, 11.8f)
                        verticalLineTo(29.45f)
                        close()
                    }
                }
                .build()
        return _mobiledata_arrows!!
    }

private var _mobiledata_arrows: ImageVector? = null