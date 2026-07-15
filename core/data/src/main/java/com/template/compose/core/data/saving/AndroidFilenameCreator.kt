
package com.template.compose.core.data.saving

import android.content.Context
import android.net.Uri
import androidx.core.net.toUri
import com.template.compose.core.data.utils.computeFromByteArray
import com.template.compose.core.domain.coroutines.DispatchersHolder
import com.template.compose.core.domain.image.model.ImageScaleMode
import com.template.compose.core.domain.image.model.Preset
import com.template.compose.core.domain.image.model.title
import com.template.compose.core.domain.resource.ResourceManager
import com.template.compose.core.domain.saving.FilenameCreator
import com.template.compose.core.domain.saving.RandomStringGenerator
import com.template.compose.core.domain.saving.model.FilenamePattern
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Date
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.DateUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Extension
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.ExtensionUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Height
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.OriginalName
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.OriginalNameUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.ParentFolder
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.ParentFolderUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Prefix
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.PrefixUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.PresetInfo
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.PresetInfoUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Rand
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.ScaleMode
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.ScaleModeUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Sequence
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Suffix
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.SuffixUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Uuid
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.UuidUpper
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.Width
import com.template.compose.core.domain.saving.model.FilenamePattern.Companion.replace
import com.template.compose.core.domain.saving.model.ImageSaveTarget
import com.template.compose.core.domain.utils.slice
import com.template.compose.core.domain.utils.timestamp
import com.template.compose.core.domain.utils.transliterate
import com.template.compose.core.settings.domain.SettingsManager
import com.template.compose.core.settings.domain.model.FilenameBehavior
import com.template.compose.core.utils.filename
import com.template.compose.core.utils.makeLog
import com.template.compose.core.utils.path
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import kotlin.random.Random
import kotlin.uuid.Uuid as UUID

internal class AndroidFilenameCreator @Inject constructor(
    private val randomStringGenerator: RandomStringGenerator,
    @ApplicationContext private val context: Context,
    settingsManager: SettingsManager,
    dispatchersHolder: DispatchersHolder,
    resourceManager: ResourceManager
) : FilenameCreator,
    DispatchersHolder by dispatchersHolder,
    ResourceManager by resourceManager {

    private val _settingsState = settingsManager.settingsState
    private val settingsState get() = _settingsState.value

    override fun constructImageFilename(
        saveTarget: ImageSaveTarget,
        oneTimePrefix: String?,
        forceNotAddSizeInFilename: Boolean,
        pattern: String?
    ): String {
        val extension = saveTarget.extension

        return when (val behavior = settingsState.filenameBehavior) {
            is FilenameBehavior.Checksum -> "${behavior.hashingType.computeFromByteArray(saveTarget.data)}.$extension"
            is FilenameBehavior.Random -> "${randomStringGenerator.generate(32)}.$extension"
            is FilenameBehavior.Overwrite,
            is FilenameBehavior.None -> constructImageFilename(
                saveTarget = saveTarget,
                oneTimePrefix = oneTimePrefix,
                pattern = (pattern ?: settingsState.filenamePattern).orEmpty().ifBlank {
                    if (settingsState.addOriginalFilename) {
                        FilenamePattern.ForOriginal
                    } else {
                        FilenamePattern.Default
                    }
                }
            )
        }.makeLog("Filename")
    }

    private fun constructImageFilename(
        saveTarget: ImageSaveTarget,
        oneTimePrefix: String?,
        pattern: String
    ): String {
        val random = Random(Date().time)
        val extension = saveTarget.extension

        val isOriginalEmpty = saveTarget.originalUri.toUri() == Uri.EMPTY

        val widthString = if (settingsState.addSizeInFilename) {
            if (isOriginalEmpty) "" else saveTarget.imageInfo.width.toString()
        } else ""
        val heightString = if (settingsState.addSizeInFilename) {
            if (isOriginalEmpty) "" else saveTarget.imageInfo.height.toString()
        } else ""

        val prefix = oneTimePrefix ?: settingsState.filenamePrefix
        val suffix = settingsState.filenameSuffix

        val originalName = if (settingsState.addOriginalFilename && !isOriginalEmpty) {
            saveTarget.originalUri.toUri().filename(context)
                ?.substringBeforeLast('.').orEmpty()
        } else ""

        val presetInfo =
            if (settingsState.addPresetInfoToFilename && saveTarget.presetInfo != null && saveTarget.presetInfo != Preset.None) {
                saveTarget.presetInfo?.asString().orEmpty()
            } else ""

        val scaleModeInfo =
            if (settingsState.addImageScaleModeInfoToFilename && saveTarget.imageInfo.imageScaleMode != ImageScaleMode.NotPresent) {
                getStringLocalized(
                    resId = saveTarget.imageInfo.imageScaleMode.title,
                    language = Locale.ENGLISH.language
                ).replace(" ", "-")
            } else ""

        val randomNumber: (count: Int) -> String = { count ->
            buildString {
                repeat(count.coerceAtMost(500)) {
                    append(random.nextInt(0, 10))
                }
            }.take(count)
        }

        val timestampString = if (settingsState.addTimestampToFilename) {
            if (settingsState.useFormattedFilenameTimestamp) {
                "${timestamp()}_${randomNumber(4)}"
            } else Date().time.toString()
        } else ""

        val sequenceNumber = saveTarget.sequenceNumber?.toString() ?: ""

        var result = pattern

        runCatching {
            result = result.replace("""\\d\{(.*?)\}""".toRegex()) { match ->
                if (settingsState.addTimestampToFilename) {
                    timestamp(
                        format = match.groupValues[1]
                    )
                } else {
                    ""
                }
            }

            result = result.replace("""\\D\{(.*?)\}""".toRegex()) { match ->
                if (settingsState.addTimestampToFilename) {
                    timestamp(
                        format = match.groupValues[1]
                    ).uppercase()
                } else {
                    ""
                }
            }
        }.onFailure {
            it.makeLog("pattern date")
        }

        runCatching {
            result = result.replace("""\\r\{(\d+)\}""".toRegex()) { match ->
                randomNumber(match.groupValues[1].toIntOrNull() ?: 4)
            }
        }.onFailure {
            it.makeLog("pattern random")
        }

        runCatching {
            result = result.replace("""\\c\{([^}]*)\}""".toRegex()) { match ->
                val params = match.groupValues[1].split(":")
                val start = params.getOrNull(0)?.toIntOrNull() ?: 1
                val step = params.getOrNull(1)?.toIntOrNull() ?: 1
                val padding = params.getOrNull(2)?.toIntOrNull()
                    ?: if (params.size == 1) params[0].toIntOrNull() ?: 0 else 0

                val current = start + ((saveTarget.sequenceNumber ?: 1) - 1) * step
                current.toString().padStart(padding, '0')
            }
        }.onFailure {
            it.makeLog("pattern sequence")
        }

        runCatching {
            result = result.replace("""\\o\{(-?\d+)?:(-?\d+)?\}""".toRegex()) { match ->
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    val start = match.groupValues[1].toIntOrNull()
                    val end = match.groupValues[2].toIntOrNull()
                    originalName.slice(start, end)
                } else {
                    ""
                }
            }

            result = result.replace("""\\O\{(-?\d+)?:(-?\d+)?\}""".toRegex()) { match ->
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    val start = match.groupValues[1].toIntOrNull()
                    val end = match.groupValues[2].toIntOrNull()
                    originalName.uppercase().slice(start, end)
                } else {
                    ""
                }
            }

            result = result.replace("""\\o\{t\}""".toRegex()) {
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    originalName.transliterate()
                } else {
                    ""
                }
            }

            result = result.replace("""\\O\{t\}""".toRegex()) {
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    originalName.uppercase().transliterate()
                } else {
                    ""
                }
            }

            result = result.replace("""\\o\{s/(.*?)/(.*?)/\}""".toRegex()) { match ->
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    val old = match.groupValues[1]
                    val new = match.groupValues[2]
                    originalName.replace(old, new)
                } else {
                    ""
                }
            }

            result = result.replace("""\\O\{s/(.*?)/(.*?)/\}""".toRegex()) { match ->
                if (settingsState.addOriginalFilename && !isOriginalEmpty) {
                    val old = match.groupValues[1]
                    val new = match.groupValues[2]
                    originalName.uppercase().replace(old, new)
                } else {
                    ""
                }
            }
        }.onFailure {
            it.makeLog("pattern original slice")
        }

        val parentFolder = if (isOriginalEmpty) ""
        else saveTarget.originalUri.toUri().path()?.let { path ->
            if ('/' in path) {
                path.substringBeforeLast('/').substringAfterLast('/')
            } else ""
        }.orEmpty()

        return result
            .replace(Width, widthString)
            .replace(Height, heightString)
            .replace(Prefix, prefix)
            .replace(Suffix, suffix)
            .replace(OriginalName, originalName)
            .replace(Sequence, sequenceNumber)
            .replace(PresetInfo, presetInfo)
            .replace(ScaleMode, scaleModeInfo)
            .replace(Extension, extension)
            .replace(Rand, randomNumber(4))
            .replace(Date, timestampString)
            .replace(ParentFolder, parentFolder)
            .replace(Uuid, UUID.random().toString())
            .replace(PrefixUpper, prefix.uppercase())
            .replace(SuffixUpper, suffix.uppercase())
            .replace(OriginalNameUpper, originalName.uppercase())
            .replace(PresetInfoUpper, presetInfo.uppercase())
            .replace(ScaleModeUpper, scaleModeInfo.uppercase())
            .replace(ExtensionUpper, extension.uppercase())
            .replace(DateUpper, timestampString.uppercase())
            .replace(ParentFolderUpper, parentFolder.uppercase())
            .replace(UuidUpper, UUID.random().toString().uppercase())
            .clean()
            .let { str ->
                if (str.split(".").filter { it.isNotBlank() }.size < 2) {
                    "image${randomNumber(4)}.$extension"
                } else {
                    str
                }
            }
            .clean()
    }

    private fun String.clean(): String = this
        .replace("[]", "")
        .replace("{}", "")
        .replace("()x()", "")
        .replace("()", "")
        .replace("___", "_")
        .replace("__", "_")
        .replace("_.", ".")
        .removePrefix("_")

    override fun constructRandomFilename(
        extension: String,
        length: Int
    ): String = "${randomStringGenerator.generate(length)}.${extension}"

    override fun getFilename(uri: String): String = uri.toUri().filename(context) ?: ""

}