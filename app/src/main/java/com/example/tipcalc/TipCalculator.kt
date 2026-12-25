package com.example.tipcalc

import java.util.Locale
import kotlin.math.roundToInt

/**
 * Результат расчёта чаевых, скидки и итоговой суммы к оплате.
 */
data class TipResult(
    val bill: Double,
    val tipPercent: Int,
    val tipAmount: Double,
    val discountPercent: Int,
    val discountAmount: Double,
    val total: Double,
)

/**
 * Чистая логика калькулятора чаевых. Вынесена отдельно, чтобы её можно было
 * проверить модульными тестами без запуска Android.
 */
object TipCalculator {

    /**
     * Скидка зависит от количества заказанных блюд:
     * 1–2 блюда — 3 %, 3–5 — 5 %, 6–10 — 7 %, более 10 — 10 %.
     * Для нулевого или отрицательного количества скидка не предоставляется.
     */
    fun discountPercentForDishes(dishes: Int): Int = when {
        dishes <= 0 -> 0
        dishes <= 2 -> 3
        dishes <= 5 -> 5
        dishes <= 10 -> 7
        else -> 10
    }

    fun calculate(bill: Double, dishes: Int, tipPercent: Int): TipResult {
        val safeBill = bill.coerceAtLeast(0.0)
        val safeTipPercent = tipPercent.coerceIn(0, 100)
        val discountPercent = discountPercentForDishes(dishes)

        val tipAmount = safeBill * safeTipPercent / 100.0
        val discountAmount = safeBill * discountPercent / 100.0
        val total = (safeBill + tipAmount - discountAmount).coerceAtLeast(0.0)

        return TipResult(
            bill = safeBill,
            tipPercent = safeTipPercent,
            tipAmount = tipAmount,
            discountPercent = discountPercent,
            discountAmount = discountAmount,
            total = total,
        )
    }

    fun formatMoney(value: Double): String = String.format(Locale.US, "%.2f", value)

    fun formatTipPercent(value: Float): Int = value.roundToInt()
}
