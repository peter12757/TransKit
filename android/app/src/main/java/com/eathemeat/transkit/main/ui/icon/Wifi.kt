package com.eathemeat.transkit.main.ui.icon

/**
 * author: PeterX
 * time: 2026/12/19 8:15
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
public val wifi: ImageVector
    get() {
        if (_wifi != null) {
            return _wifi!!
        }
        _wifi =
            ImageVector.Builder(
                name = "wifi",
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
                        moveTo(20.85f, 40.3f)
                        quadTo(19.5f, 38.95f, 19.5f, 37.15f)
                        reflectiveQuadTo(20.85f, 34f)
                        reflectiveQuadTo(24f, 32.65f)
                        reflectiveQuadTo(27.15f, 34f)
                        reflectiveQuadToRelative(1.35f, 3.15f)
                        reflectiveQuadTo(27.15f, 40.3f)
                        reflectiveQuadTo(24f, 41.65f)
                        reflectiveQuadTo(20.85f, 40.3f)
                        close()
                        moveTo(11.6f, 30.15f)
                        lineTo(8.45f, 27f)
                        quadToRelative(3.5f, -3.5f, 7.32f, -5.25f)
                        reflectiveQuadTo(24f, 20f)
                        reflectiveQuadToRelative(8.23f, 1.75f)
                        reflectiveQuadTo(39.55f, 27f)
                        lineTo(36.4f, 30.15f)
                        quadTo(33.35f, 27.1f, 30.25f, 25.8f)
                        reflectiveQuadTo(24f, 24.5f)
                        reflectiveQuadToRelative(-6.25f, 1.3f)
                        reflectiveQuadTo(11.6f, 30.15f)
                        close()
                        moveTo(3.15f, 21.7f)
                        lineTo(0f, 18.55f)
                        quadTo(4.65f, 13.8f, 10.83f, 10.9f)
                        reflectiveQuadTo(24f, 8f)
                        reflectiveQuadToRelative(13.18f, 2.9f)
                        reflectiveQuadTo(48f, 18.55f)
                        lineTo(44.85f, 21.7f)
                        quadTo(40.45f, 17.5f, 35.23f, 15f)
                        reflectiveQuadTo(24f, 12.5f)
                        reflectiveQuadTo(12.78f, 15f)
                        reflectiveQuadTo(3.15f, 21.7f)
                        close()
                    }
                }
                .build()
        return _wifi!!
    }

private var _wifi: ImageVector? = null