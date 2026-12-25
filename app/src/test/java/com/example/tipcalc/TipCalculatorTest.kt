package com.example.tipcalc

import org.junit.Assert.assertEquals
import org.junit.Test

class TipCalculatorTest {

    @Test
    fun discountPercent_matchesDishRanges() {
        assertEquals(3, TipCalculator.discountPercentForDishes(1))
        assertEquals(3, TipCalculator.discountPercentForDishes(2))
        assertEquals(5, TipCalculator.discountPercentForDishes(3))
        assertEquals(5, TipCalculator.discountPercentForDishes(5))
        assertEquals(7, TipCalculator.discountPercentForDishes(6))
        assertEquals(7, TipCalculator.discountPercentForDishes(10))
        assertEquals(10, TipCalculator.discountPercentForDishes(11))
        assertEquals(10, TipCalculator.discountPercentForDishes(25))
    }

    @Test
    fun discountPercent_isZeroForInvalidDishes() {
        assertEquals(0, TipCalculator.discountPercentForDishes(0))
        assertEquals(0, TipCalculator.discountPercentForDishes(-3))
    }

    @Test
    fun calculate_computesTipDiscountAndTotal() {
        val result = TipCalculator.calculate(bill = 1000.0, dishes = 4, tipPercent = 10)
        assertEquals(100.0, result.tipAmount, 0.0001)
        assertEquals(5, result.discountPercent)
        assertEquals(50.0, result.discountAmount, 0.0001)
        assertEquals(1050.0, result.total, 0.0001)
    }

    @Test
    fun calculate_withZeroTipAndTenDishes() {
        val result = TipCalculator.calculate(bill = 1000.0, dishes = 10, tipPercent = 0)
        assertEquals(0.0, result.tipAmount, 0.0001)
        assertEquals(7, result.discountPercent)
        assertEquals(70.0, result.discountAmount, 0.0001)
        assertEquals(930.0, result.total, 0.0001)
    }

    @Test
    fun formatMoney_usesTwoDecimals() {
        assertEquals("150.50", TipCalculator.formatMoney(150.5))
        assertEquals("711.20", TipCalculator.formatMoney(711.2))
    }
}
