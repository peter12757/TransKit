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
 * time: 2026/12/16 16:30
 */
public val  JIcons.NAVIGATIOPN.Transmit: ImageVector
get() {
    if (_file_copy != null) {
        return _file_copy!!
    }
    _file_copy =
        ImageVector.Builder(
            name = "file_copy",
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
                    moveTo(39.35f, 39.4f)
                    horizontalLineTo(14.9f)
                    quadToRelative(-1.88f, 0f, -3.24f, -1.34f)
                    reflectiveQuadTo(10.3f, 34.8f)
                    verticalLineTo(5.7f)
                    quadToRelative(0f, -1.86f, 1.36f, -3.2f)
                    reflectiveQuadTo(14.9f, 1.15f)
                    horizontalLineTo(31.8f)
                    lineToRelative(12.1f, 12.1f)
                    verticalLineTo(34.8f)
                    quadToRelative(0f, 1.91f, -1.37f, 3.26f)
                    reflectiveQuadTo(39.35f, 39.4f)
                    close()
                    moveTo(29.4f, 15.45f)
                    verticalLineTo(5.7f)
                    horizontalLineTo(14.9f)
                    verticalLineTo(34.8f)
                    horizontalLineTo(39.35f)
                    verticalLineTo(15.45f)
                    horizontalLineTo(29.4f)
                    close()
                    moveTo(7.45f, 46.8f)
                    quadToRelative(-1.86f, 0f, -3.2f, -1.33f)
                    reflectiveQuadTo(2.9f, 42.25f)
                    verticalLineTo(11.95f)
                    horizontalLineTo(7.45f)
                    verticalLineToRelative(30.3f)
                    horizontalLineTo(32.6f)
                    verticalLineTo(46.8f)
                    horizontalLineTo(7.45f)
                    close()
                    moveTo(14.9f, 5.7f)
                    verticalLineToRelative(9.75f)
                    verticalLineTo(5.7f)
                    verticalLineToRelative(9.75f)
                    verticalLineTo(34.8f)
                    verticalLineTo(5.7f)
                    close()
                }
            }
            .build()
    return _file_copy!!
}

private var _file_copy: ImageVector? = null