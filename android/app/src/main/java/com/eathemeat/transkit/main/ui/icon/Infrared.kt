package com.eathemeat.transkit.main.ui.icon

/**
 * author: PeterX
 * time: 2026/12/19 8:18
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
public val infrared: ImageVector
    get() {
        if (_infrared != null) {
            return _infrared!!
        }
        _infrared =
            ImageVector.Builder(
                name = "infrared",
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
                        moveTo(27.2f, 39.2f)
                        lineTo(25.1f, 37.1f)
                        quadToRelative(2.55f, -2.55f, 3.98f, -5.9f)
                        reflectiveQuadTo(30.5f, 24f)
                        reflectiveQuadTo(29.08f, 16.8f)
                        reflectiveQuadTo(25.1f, 10.9f)
                        lineTo(27.2f, 8.8f)
                        quadToRelative(2.95f, 2.95f, 4.63f, 6.83f)
                        reflectiveQuadTo(33.5f, 24f)
                        reflectiveQuadToRelative(-1.67f, 8.38f)
                        reflectiveQuadTo(27.2f, 39.2f)
                        close()
                        moveTo(22.95f, 34.95f)
                        lineToRelative(-2.1f, -2.1f)
                        quadToRelative(1.7f, -1.7f, 2.68f, -3.98f)
                        reflectiveQuadTo(24.5f, 24f)
                        reflectiveQuadTo(23.53f, 19.13f)
                        reflectiveQuadTo(20.85f, 15.15f)
                        lineToRelative(2.1f, -2.1f)
                        quadToRelative(2.1f, 2.1f, 3.32f, 4.9f)
                        reflectiveQuadTo(27.5f, 24f)
                        reflectiveQuadToRelative(-1.22f, 6.05f)
                        reflectiveQuadToRelative(-3.32f, 4.9f)
                        close()
                        moveTo(18.7f, 30.7f)
                        lineTo(16.6f, 28.6f)
                        quadTo(17.5f, 27.7f, 18f, 26.53f)
                        reflectiveQuadTo(18.5f, 24f)
                        reflectiveQuadTo(18f, 21.48f)
                        reflectiveQuadTo(16.6f, 19.4f)
                        lineToRelative(2.1f, -2.1f)
                        quadToRelative(1.3f, 1.3f, 2.05f, 3.03f)
                        reflectiveQuadTo(21.5f, 24f)
                        reflectiveQuadToRelative(-0.75f, 3.67f)
                        reflectiveQuadTo(18.7f, 30.7f)
                        close()
                        moveTo(9f, 40f)
                        verticalLineTo(8f)
                        horizontalLineToRelative(3f)
                        verticalLineTo(20.5f)
                        quadToRelative(1.45f, 0f, 2.48f, 1.02f)
                        reflectiveQuadTo(15.5f, 24f)
                        reflectiveQuadToRelative(-1.02f, 2.47f)
                        reflectiveQuadTo(12f, 27.5f)
                        verticalLineTo(40f)
                        horizontalLineTo(9f)
                        close()
                    }
                }
                .build()
        return _infrared!!
    }

private var _infrared: ImageVector? = null
