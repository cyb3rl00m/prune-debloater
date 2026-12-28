package io.github.cyb3rl00m.prune

import io.github.cyb3rl00m.prune.core.db.PackageDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PackageDatabaseLocalizationTest {

    private val emptyRules = """
        {
          "schema": 1,
          "updated": "2026-12-27",
          "locked": [],
          "lockedPrefixes": [],
          "ecosystems": [],
          "featureTags": [],
          "entries": {},
          "prefixEntries": []
        }
    """.trimIndent()

    @Test
    fun russianDescriptionsAreLoadedFromSeparateOverlay() {
        val database = PackageDatabase.parse(
            rulesJson = listOf(emptyRules),
            uadJson = """{"com.example.app":{"l":"g","r":"r","d":"English description"}}""",
            uadRuJson = """{"com.example.app":"Русское описание"}""",
        )

        assertEquals("English description", database.uad["com.example.app"]?.description)
        assertEquals("Русское описание", database.uad["com.example.app"]?.descriptionRu)
    }

    @Test
    fun missingRussianDescriptionFallsBackToUpstreamData() {
        val database = PackageDatabase.parse(
            rulesJson = listOf(emptyRules),
            uadJson = """{"com.example.app":{"l":"g","r":"r","d":"English description"}}""",
        )

        assertEquals("English description", database.uad["com.example.app"]?.description)
        assertNull(database.uad["com.example.app"]?.descriptionRu)
    }
}
