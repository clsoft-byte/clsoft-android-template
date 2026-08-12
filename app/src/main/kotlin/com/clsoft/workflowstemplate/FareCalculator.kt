package com.clsoft.workflowstemplate

import kotlin.math.roundToInt

data class FareBreakdown(
    val subtotalCents: Int,
    val discountCents: Int,
    val taxCents: Int,
) {
    val totalCents: Int = subtotalCents - discountCents + taxCents
}

class FareCalculator(
    private val taxRate: Double = DEFAULT_TAX_RATE,
) {
    fun calculate(baseFareCents: Int, passengerCount: Int, discountCents: Int = 0): FareBreakdown {
        require(baseFareCents >= 0) { "Base fare must be non-negative." }
        require(passengerCount > 0) { "Passenger count must be greater than zero." }
        require(discountCents >= 0) { "Discount must be non-negative." }

        val subtotal = baseFareCents * passengerCount
        val appliedDiscount = discountCents.coerceAtMost(subtotal)
        val taxableAmount = subtotal - appliedDiscount
        val tax = (taxableAmount * taxRate).roundToInt()

        return FareBreakdown(
            subtotalCents = subtotal,
            discountCents = appliedDiscount,
            taxCents = tax,
        )
    }

    private companion object {
        const val DEFAULT_TAX_RATE = 0.16
    }
}

