package de.fisch981.minimallauncher

import de.fisch981.minimallauncher.data.model.AppItem
import org.junit.Assert.assertEquals
import org.junit.Test

class AppItemSortingTest {

    @Test
    fun normalizeSortKey_stripsUmlautsAndHandlesSharpS() {
        assertEquals("arzte", AppItem.normalizeSortKey("Ärzte"))
        assertEquals("opnv", AppItem.normalizeSortKey("ÖPNV"))
        assertEquals("ubersetzer", AppItem.normalizeSortKey("Übersetzer"))
        assertEquals("uber", AppItem.normalizeSortKey("über"))
        assertEquals("strasse", AppItem.normalizeSortKey("Straße"))
        assertEquals("cafe", AppItem.normalizeSortKey("Café"))
    }

    @Test
    fun sortKeys_orderUmlautsUnderBaseLettersAndNumbersLast() {
        val labels = listOf("1Password", "Übersetzer", "Uhr", "Uber", "ÖPNV", "Oma", "Ärzte", "Aldi")
        val sorted = labels.sortedWith(
            compareBy<String> {
                val first = AppItem.normalizeSortKey(it).firstOrNull()?.uppercaseChar() ?: '#'
                if (first in 'A'..'Z') 0 else 1
            }.thenBy { AppItem.normalizeSortKey(it) }
                .thenBy { it.lowercase() }
        )
        assertEquals(
            listOf("Aldi", "Ärzte", "Oma", "ÖPNV", "Uber", "Übersetzer", "Uhr", "1Password"),
            sorted
        )
    }
}
