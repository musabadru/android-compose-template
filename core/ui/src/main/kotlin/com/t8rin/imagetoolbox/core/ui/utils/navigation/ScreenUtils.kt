package com.t8rin.imagetoolbox.core.ui.utils.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.core.net.toUri
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen.EasterEgg
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen.Help
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen.Main
import com.t8rin.imagetoolbox.core.ui.utils.navigation.Screen.Settings
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import android.net.Uri as AndroidUri

@Suppress("UnusedReceiverParameter")
internal fun Screen.isBetaFeature(): Boolean = false

internal fun Screen.simpleName(): String = when (this) {
    is EasterEgg -> "Easter_Egg"
    is Main -> "Main"
    is Settings -> "Settings"
    is Help -> "Help_Tips"
}

@Suppress("UnusedReceiverParameter")
internal fun Screen.icon(): ImageVector? = when (this) {
    is EasterEgg,
    is Main,
    is Settings,
    is Help -> null
}

@Suppress("UnusedReceiverParameter")
internal fun Screen.twoToneIcon(): ImageVector? = when (this) {
    is EasterEgg,
    is Main,
    is Settings,
    is Help -> null
}

internal object UriSerializer : KSerializer<AndroidUri> {
    override val descriptor = PrimitiveSerialDescriptor("Uri", PrimitiveKind.STRING)

    override fun deserialize(
        decoder: Decoder
    ): AndroidUri = decoder.decodeString().toUri()

    override fun serialize(
        encoder: Encoder,
        value: AndroidUri
    ) = encoder.encodeString(value.toString())
}

internal typealias Uri = @Serializable(UriSerializer::class) AndroidUri

internal interface ScreenConstants {
    val typedEntries: List<ScreenGroup>

    val entries: List<Screen>

    val FEATURES_COUNT: Int

    companion object : ScreenConstants by ScreenConstantsImpl
}

private object ScreenConstantsImpl : ScreenConstants {
    // A fresh template starts with an empty tool grid on the home screen.
    // Add new feature modules and register their Screen entries here,
    // following the same ScreenGroup pattern used by the original app.
    override val typedEntries: List<ScreenGroup> by lazy { emptyList() }

    override val entries: List<Screen> by lazy { emptyList() }

    override val FEATURES_COUNT = 0
}
