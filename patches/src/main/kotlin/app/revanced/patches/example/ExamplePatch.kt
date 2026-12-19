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

context(BytecodePatchContext)
private fun applyPatch() {
    // تعطيل واجهة Gemini (Robin) بإرجاع القيمة False (0x0)
    disableGeminiFingerprint.method.addInstructions(
        0,
        """
            const/4 v0, 0x0
            return v0
        """,
    )

    // إجبار تفعيل دائرة البحث (Omni) بإرجاع القيمة True (0x1)
    enableOmniFingerprint.method.addInstructions(
        0,
        """
            const/4 v0, 0x1
            return v0
        """,
    )
}
