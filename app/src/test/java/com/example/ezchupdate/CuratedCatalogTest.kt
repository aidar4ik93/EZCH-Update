package com.example.ezchupdate

import com.example.ezchupdate.data.RemoteApp
import org.junit.Assert.*
import org.junit.Test

class CuratedCatalogTest {
    private fun app(id: String) = RemoteApp(id, id, 1, "1", "https://example.test/app.apk", "/app.apk")

    @Test fun noMissingOrInventedCards() {
        assertTrue(CuratedCatalog.decorate(emptyList(), "com.example.ezchupdate.tvtest").isEmpty())
    }

    @Test fun additionsAndRemovalsReflectCatalogImmediately() {
        val known = app("limehd.ru.lite")
        val uploaded = app("example.new")
        val first = CuratedCatalog.decorate(listOf(known), "com.example.ezchupdate.tvtest")
        assertEquals(listOf(known.packageName), first.map { it.packageName })
        assertEquals("Фильмы и ТВ", CuratedCatalog.section(first.single().packageName))
        val second = CuratedCatalog.decorate(listOf(uploaded), "com.example.ezchupdate.tvtest")
        assertEquals(listOf(uploaded), second)
        assertTrue(second.none { it.packageName == known.packageName })
    }

    @Test fun bothVerifiedUpdaterIdentitiesRemainVisibleWithoutSyntheticLegacy() {
        val legacy = app("com.example.ezchupdate")
        val tv = app("com.example.ezchupdate.tvtest")
        assertEquals(listOf(legacy.packageName), CuratedCatalog.decorate(listOf(legacy), legacy.packageName).map { it.packageName })
        assertEquals(setOf(legacy.packageName, tv.packageName), CuratedCatalog.decorate(listOf(legacy, tv), legacy.packageName).map { it.packageName }.toSet())
        assertEquals(listOf(tv.packageName), CuratedCatalog.decorate(listOf(tv), legacy.packageName).map { it.packageName })
    }
}
