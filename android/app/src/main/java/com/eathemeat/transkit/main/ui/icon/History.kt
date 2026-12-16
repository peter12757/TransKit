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
 * time: 2026/12/16 17:30
 */
public val  JIcons.NAVIGATIOPN.History : ImageVector
    get() {
        if (_work_history != null) {
            return _work_history!!
        }
        _work_history =
            ImageVector.Builder(
                name = "work_history",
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
                        moveTo(7.5f, 38.5f)
                        verticalLineTo(16f)
                        verticalLineTo(38.5f)
                        quadToRelative(0f, -1.3f, 0f, -0.96f)
                        reflectiveQuadToRelative(0f, 0.96f)
                        close()
                        moveToRelative(0f, 4.55f)
                        quadToRelative(-1.86f, 0f, -3.2f, -1.35f)
                        reflectiveQuadTo(2.95f, 38.5f)
                        verticalLineTo(16f)
                        quadToRelative(0f, -1.88f, 1.35f, -3.24f)
                        reflectiveQuadTo(7.5f, 11.4f)
                        horizontalLineTo(15f)
                        verticalLineToRelative(-5f)
                        quadTo(15f, 4.56f, 16.35f, 3.2f)
                        reflectiveQuadToRelative(3.2f, -1.35f)
                        horizontalLineToRelative(8.9f)
                        quadToRelative(1.86f, 0f, 3.2f, 1.35f)
                        reflectiveQuadTo(33f, 6.4f)
                        verticalLineToRelative(5f)
                        horizontalLineToRelative(7.5f)
                        quadToRelative(1.88f, 0f, 3.24f, 1.36f)
                        reflectiveQuadTo(45.1f, 16f)
                        verticalLineTo(27.35f)
                        quadTo(44.15f, 26.38f, 42.97f, 25.62f)
                        reflectiveQuadTo(40.5f, 24.4f)
                        verticalLineTo(16f)
                        horizontalLineTo(7.5f)
                        verticalLineTo(38.5f)
                        horizontalLineTo(23.85f)
                        quadToRelative(0.1f, 1.25f, 0.6f, 2.38f)
                        reflectiveQuadToRelative(1.25f, 2.17f)
                        horizontalLineTo(7.5f)
                        close()
                        moveTo(19.55f, 11.4f)
                        horizontalLineToRelative(8.9f)
                        verticalLineToRelative(-5f)
                        horizontalLineToRelative(-8.9f)
                        verticalLineToRelative(5f)
                        close()
                        moveTo(29.3f, 42.7f)
                        quadTo(26.5f, 39.9f, 26.5f, 36f)
                        reflectiveQuadToRelative(2.8f, -6.7f)
                        reflectiveQuadTo(36f, 26.5f)
                        reflectiveQuadToRelative(6.7f, 2.8f)
                        reflectiveQuadTo(45.5f, 36f)
                        reflectiveQuadToRelative(-2.8f, 6.7f)
                        reflectiveQuadTo(36f, 45.5f)
                        reflectiveQuadTo(29.3f, 42.7f)
                        close()
                        moveToRelative(7.8f, -6.92f)
                        verticalLineTo(29.55f)
                        horizontalLineTo(34.45f)
                        verticalLineToRelative(7.04f)
                        lineTo(39.7f, 41.4f)
                        lineToRelative(1.75f, -1.7f)
                        lineTo(37.1f, 35.78f)
                        close()
                    }
                }
                .build()
        return _work_history!!
    }

private var _work_history: ImageVector? = null