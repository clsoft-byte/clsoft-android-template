package com.clsoft.workflowstemplate

import org.junit.Assert.assertEquals
import org.junit.Test

class FareCalculatorTest {
    private val calculator = FareCalculator(taxRate = 0.10)

    @Test
    fun calculateReturnsSubtotalTaxAndTotal() {
        val breakdown = calculator.calculate(baseFareCents = 1_000, passengerCount = 2)

        assertEquals(2_000, breakdown.subtotalCents)
        assertEquals(0, breakdown.discountCents)
        assertEquals(200, breakdown.taxCents)
        assertEquals(2_200, breakdown.totalCents)
    }

    @Test
    fun calculateAppliesDiscountBeforeTax() {
        val breakdown = calculator.calculate(
            baseFareCents = 1_000,
            passengerCount = 2,
            discountCents = 500,
        )

        assertEquals(2_000, breakdown.subtotalCents)
        assertEquals(500, breakdown.discountCents)
        assertEquals(150, breakdown.taxCents)
        assertEquals(1_650, breakdown.totalCents)
    }

    @Test
    fun calculateCapsDiscountToSubtotal() {
        val breakdown = calculator.calculate(
            baseFareCents = 1_000,
            passengerCount = 1,
            discountCents = 2_000,
        )

        assertEquals(1_000, breakdown.discountCents)
        assertEquals(0, breakdown.taxCents)
        assertEquals(0, breakdown.totalCents)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calculateRejectsZeroPassengers() {
        calculator.calculate(baseFareCents = 1_000, passengerCount = 0)
    }
}

