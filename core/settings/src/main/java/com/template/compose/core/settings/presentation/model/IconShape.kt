
package com.template.compose.core.settings.presentation.model

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialShapes
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.template.compose.core.resources.shapes.ArrowShape
import com.template.compose.core.resources.shapes.BookmarkShape
import com.template.compose.core.resources.shapes.BurgerShape
import com.template.compose.core.resources.shapes.CloverShape
import com.template.compose.core.resources.shapes.DropletShape
import com.template.compose.core.resources.shapes.EggShape
import com.template.compose.core.resources.shapes.ExplosionShape
import com.template.compose.core.resources.shapes.HeartShape
import com.template.compose.core.resources.shapes.MapShape
import com.template.compose.core.resources.shapes.MaterialStarShape
import com.template.compose.core.resources.shapes.OctagonShape
import com.template.compose.core.resources.shapes.OvalShape
import com.template.compose.core.resources.shapes.PentagonShape
import com.template.compose.core.resources.shapes.PillShape
import com.template.compose.core.resources.shapes.ShieldShape
import com.template.compose.core.resources.shapes.ShurikenShape
import com.template.compose.core.resources.shapes.SimpleHeartShape
import com.template.compose.core.resources.shapes.SmallMaterialStarShape
import com.template.compose.core.resources.shapes.SquircleShape
import com.template.compose.core.settings.presentation.utils.toShape
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList

data class IconShape(
    val shape: Shape,
    val padding: Dp = 4.dp,
    val iconSize: Dp = 24.dp
) {
    fun takeOrElseFrom(
        iconShapesList: List<IconShape>
    ): IconShape = if (this == Random) iconShapesList
        .filter { it != Random }
        .random()
    else this

    companion object {
        val Random by lazy {
            IconShape(
                shape = RectangleShape,
                padding = 0.dp,
                iconSize = 0.dp
            )
        }

        val entriesNoRandom: ImmutableList<IconShape> by lazy {
            listOf(
                IconShape(SquircleShape),
                IconShape(RoundedCornerShape(15)),
                IconShape(RoundedCornerShape(25)),
                IconShape(RoundedCornerShape(35)),
                IconShape(RoundedCornerShape(45)),
                IconShape(CutCornerShape(25)),
                IconShape(CutCornerShape(35), 8.dp, 22.dp),
                IconShape(CutCornerShape(50), 10.dp, 18.dp),
                IconShape(CloverShape),
                IconShape(MaterialStarShape, 6.dp, 22.dp),
                IconShape(SmallMaterialStarShape, 6.dp, 22.dp),
                IconShape(BookmarkShape, 8.dp, 22.dp),
                IconShape(PillShape, 10.dp, 22.dp),
                IconShape(BurgerShape, 6.dp, 22.dp),
                IconShape(OvalShape, 6.dp),
                IconShape(ShieldShape, 8.dp, 20.dp),
                IconShape(EggShape, 8.dp, 20.dp),
                IconShape(DropletShape, 6.dp, 22.dp),
                IconShape(ArrowShape, 10.dp, 20.dp),
                IconShape(PentagonShape, 6.dp, 22.dp),
                IconShape(OctagonShape, 6.dp, 22.dp),
                IconShape(ShurikenShape, 8.dp, 22.dp),
                IconShape(ExplosionShape, 6.dp),
                IconShape(MapShape, 10.dp, 22.dp),
                IconShape(HeartShape, 10.dp, 18.dp),
                IconShape(SimpleHeartShape, 12.dp, 16.dp),
            ).toMutableList().apply {
                val shapes = listOf(
                    MaterialShapes.Slanted,
                    MaterialShapes.Arch,
                    MaterialShapes.SemiCircle,
                    MaterialShapes.Oval,
                    MaterialShapes.Diamond,
                    MaterialShapes.ClamShell,
                    MaterialShapes.Gem,
                    MaterialShapes.Sunny,
                    MaterialShapes.VerySunny,
                    MaterialShapes.Cookie4Sided,
                    MaterialShapes.Cookie6Sided,
                    MaterialShapes.Cookie9Sided,
                    MaterialShapes.Cookie12Sided,
                    MaterialShapes.Ghostish,
                    MaterialShapes.Clover4Leaf,
                    MaterialShapes.Clover8Leaf,
                    MaterialShapes.Burst,
                    MaterialShapes.SoftBurst,
                    MaterialShapes.Boom,
                    MaterialShapes.SoftBoom,
                    MaterialShapes.Flower,
                    MaterialShapes.Puffy,
                    MaterialShapes.PuffyDiamond,
                    MaterialShapes.PixelCircle,
                    MaterialShapes.Bun
                ).map {
                    IconShape(it.toShape(), 10.dp, 20.dp)
                }
                addAll(shapes)
            }.toPersistentList()
        }

        val entries: ImmutableList<IconShape> by lazy {
            (entriesNoRandom + Random).toPersistentList()
        }
    }
}