package com.cofopt.cashregister.cmp.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DishPriceTest {
    @Test
    fun acceptsFreeAndFractionalPrices() {
        assertEquals(0.0, parseDishPrice("0"))
        assertEquals(1.25, parseDishPrice("1.25"))
    }

    @Test
    fun rejectsInvalidPricesBeforeSavingTheDish() {
        for (input in listOf("-1", "NaN", "Infinity", "1e999", "abc", "")) {
            assertNull(parseDishPrice(input), input)
        }
    }
}
