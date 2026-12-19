package app.revanced.patches.example

import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.fingerprint
import app.revanced.patcher.patch.BytecodePatchContext
import app.revanced.patcher.patch.bytecodePatch

private val disableGeminiFingerprint = fingerprint {
    returns("Z")
    strings("assistant_robin_enabled")
}

private val enableOmniFingerprint = fingerprint {
    returns("Z")
    strings("enable_omni")
}

@Suppress("unused")
val forceCircleToSearchPatch = bytecodePatch(
    name = "Force Circle to Search (No Gemini)",
    description = "يمنع فتح واجهة Gemini ويجبر تطبيق Google على تشغيل دائرة البحث مباشرة",
) {
    compatibleWith(
        "com.google.android.googlequicksearchbox",
        "com.google.android.googlequicksearchbox.morphe",
    )

    execute {
        patchMethods(this)
    }
}

private fun patchMethods(context: BytecodePatchContext) = with(context) {
    disableGeminiFingerprint.methodOrNull?.addInstructions(
        0,
        """
            const/4 v0, 0x0
            return v0
        """,
    )

    enableOmniFingerprint.methodOrNull?.addInstructions(
        0,
        """
            const/4 v0, 0x1
            return v0
        """,
    )
}
