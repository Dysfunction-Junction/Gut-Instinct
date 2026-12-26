package com.registry.coach.filter

import java.io.File
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContextGuardTest {
    @Test fun `password managers are blocked`() = assertBlocked(
        "com.x8bit.bitwarden",
        "com.onepassword.android",
        "com.dashlane",
        "com.lastpass.lpandroid",
        "com.callpod.android_apps.keeper",
        "proton.android.pass",
        "com.samsung.android.samsungpass",
        "com.samsung.android.samsungpassautofill",
        "keepass2android.keepass2android",
        "com.kunzisoft.keepass.free"
    )

    @Test fun `money and pharmacy apps without a telling name are blocked`() = assertBlocked(
        "com.discoverfinancial.mobile",
        "com.zellepay.zelle",
        "com.cvs.launchers.cvs"
    )

    @Test fun `everyday apps are not blocked`() {
        val wrong = listOf(
            "com.whatsapp",
            "com.google.android.youtube",
            "com.google.android.gm",
            "com.android.chrome",
            "com.google.android.keep"
        ).filter(ContextGuard::isSensitivePackage)
        assertEquals(emptyList<String>(), wrong)
        assertFalse(ContextGuard.isSensitivePackage(""))
    }

    @Test fun `the resource list and the code list are the same`() {
        val raw = File("src/main/res/raw/sensitive_apps.json").readText()
        val listed = Json.parseToJsonElement(raw).jsonObject.getValue("packages").jsonArray.map { it.jsonPrimitive.content }
        assertEquals(listed.size, listed.toSet().size)
        assertEquals(ContextGuard.KNOWN_SENSITIVE_PACKAGES, listed.toSet())
        assertTrue(listed.isNotEmpty())
    }

    private fun assertBlocked(vararg packages: String) =
        assertEquals(emptyList<String>(), packages.filterNot(ContextGuard::isSensitivePackage))
}
