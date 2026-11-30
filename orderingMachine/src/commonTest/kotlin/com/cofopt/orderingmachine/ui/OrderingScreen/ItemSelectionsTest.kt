package com.cofopt.orderingmachine.ui.OrderingScreen

import com.cofopt.orderingmachine.CustomizationChoice
import com.cofopt.orderingmachine.CustomizationOption
import com.cofopt.orderingmachine.MenuCategory
import com.cofopt.orderingmachine.MenuItem
import kotlin.test.Test
import kotlin.test.assertEquals

class ItemSelectionsTest {
    @Test
    fun skipsEmptyOptionsAndKeepsAvailableDefaults() {
        val empty = CustomizationOption("size", "Size", "", "", false, emptyList())
        val side = empty.copy(id = "side", choices = listOf(CustomizationChoice("fries", "Fries", "", "")))
        val item = MenuItem(
            id = "burger", nameEn = "Burger", nameZh = "", nameNl = "",
            descriptionEn = "", descriptionZh = "", descriptionNl = "",
            price = 4.0, category = MenuCategory.BURGERS,
            customizations = listOf(empty, side), chooseDrink = true,
        )

        assertEquals(mapOf("side" to "fries", "special_drink" to "drink1"), buildDefaultSelectionsForItem(item))
    }
}
