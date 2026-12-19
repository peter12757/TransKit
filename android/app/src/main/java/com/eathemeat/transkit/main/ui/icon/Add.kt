package com.eathemeat.transkit.main.ui.icon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
/**
 * author: PeterX
 * time: 2026/12/19 7:11
 */


@Suppress("CheckReturnValue")
public val JIcons.COMMON.Add: ImageVector
    get() {
        if (_add != null) {
            return _add!!
        }
        _add =
            ImageVector.Builder(
                name = "add",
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
                        moveTo(22.5f, 25.5f)
                        horizontalLineTo(10f)
                        verticalLineToRelative(-3f)
                        horizontalLineTo(22.5f)
                        verticalLineTo(10f)
                        horizontalLineToRelative(3f)
                        verticalLineTo(22.5f)
                        horizontalLineTo(38f)
                        verticalLineToRelative(3f)
                        horizontalLineTo(25.5f)
                        verticalLineTo(38f)
                        horizontalLineToRelative(-3f)
                        verticalLineTo(25.5f)
                        close()
                    }
                }
                .build()
        return _add!!
    }

private var _add: ImageVector? = null
