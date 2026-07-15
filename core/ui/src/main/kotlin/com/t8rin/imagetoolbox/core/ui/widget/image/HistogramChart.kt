
package com.t8rin.imagetoolbox.core.ui.widget.image

import android.graphics.Bitmap
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.t8rin.histogram.HistogramType
import com.t8rin.histogram.ImageHistogram
import com.t8rin.imagetoolbox.core.ui.widget.modifier.ShapeDefaults

@Composable
fun HistogramChart(
    model: Any?,
    modifier: Modifier,
    initialType: HistogramType = HistogramType.RGB,
    onSwapType: ((HistogramType) -> HistogramType)? = { type ->
        when (type) {
            HistogramType.RGB -> HistogramType.Brightness
            HistogramType.Brightness -> HistogramType.Camera
            HistogramType.Camera -> HistogramType.RGB
        }
    },
    harmonizationColor: Color = MaterialTheme.colorScheme.primary,
    linesThickness: Dp = 0.5.dp,
    bordersColor: Color = MaterialTheme.colorScheme.outline,
    bordersShape: Shape = ShapeDefaults.extraSmall
) {
    when (model) {
        is Bitmap -> {
            ImageHistogram(
                image = model,
                modifier = modifier,
                initialType = initialType,
                onSwapType = onSwapType,
                harmonizationColor = harmonizationColor,
                linesThickness = linesThickness,
                bordersColor = bordersColor,
                bordersShape = bordersShape
            )
        }

        else -> {
            ImageHistogram(
                model = model,
                modifier = modifier,
                initialType = initialType,
                onSwapType = onSwapType,
                harmonizationColor = harmonizationColor,
                linesThickness = linesThickness,
                bordersColor = bordersColor,
                bordersShape = bordersShape
            )
        }
    }
}