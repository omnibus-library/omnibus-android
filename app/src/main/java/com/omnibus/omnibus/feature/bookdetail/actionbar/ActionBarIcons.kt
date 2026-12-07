package com.omnibus.omnibus.feature.bookdetail.actionbar

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/** The open book for the reading labels, drawn in code from the design's 24 by 24 path. */
internal val OpenBookIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ActionBarOpenBook",
        defaultWidth = 21.dp,
        defaultHeight = 21.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
        .addPath(
            pathData = addPathNodes("M12 6.5C10.4 5.2 8 4.5 4.5 4.5H3v13.5h1.5c3.5 0 5.9.7 7.5 2"),
            fill = null,
            stroke = SolidColor(Color.White),
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .addPath(
            pathData = addPathNodes("M12 6.5c1.6-1.3 4-2 7.5-2H21v13.5h-1.5c-3.5 0-5.9.7-7.5 2"),
            fill = null,
            stroke = SolidColor(Color.White),
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .addPath(
            pathData = addPathNodes("M12 6.5v13.5"),
            fill = null,
            stroke = SolidColor(Color.White),
            strokeLineWidth = 1.8f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .build()
}

/** The book with sound waves for Immersive read, drawn in code from the design's 24 by 24 path. */
internal val ImmersiveReadIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ActionBarImmersiveRead",
        defaultWidth = 21.dp,
        defaultHeight = 21.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
        .addPath(
            pathData = addPathNodes(
                "M4 5.2A2 2 0 0 1 6 4h4.2a1.8 1.8 0 0 1 1.8 1.8V18a1.6 1.6 0 0 0-1.6-1.6H6A2 2 0 0 1 4 14.4V5.2z",
            ),
            fill = null,
            stroke = SolidColor(Color.White),
            strokeLineWidth = 1.7f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .addPath(
            pathData = addPathNodes("M15.5 8v8M18.5 6v12M21 9.5v5"),
            fill = null,
            stroke = SolidColor(Color.White),
            strokeLineWidth = 1.7f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        )
        .build()
}
