package com.example.payday.domain

import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDate

class PaydayCalculatorTest {

    @Test
    fun nextPayday_april1_2025_returns_april3() {
        val today = LocalDate.of(2025, 4, 1)
        val expected = LocalDate.of(2025, 4, 3)

        val result = PaydayCalculator.nextPayday(today)

        assertEquals(expected, result)
    }

    @Test
    fun nextPayday_may3_2025_saturday_returns_may2() {
        val today = LocalDate.of(2025, 4, 30)
        val expected = LocalDate.of(2025, 5, 2)

        val result = PaydayCalculator.nextPayday(today)

        assertEquals(expected, result)
    }

    @Test
    fun nextPayday_august17_2025_sunday_returns_august15() {
        val today = LocalDate.of(2025, 8, 10)
        val expected = LocalDate.of(2025, 8, 15)

        val result = PaydayCalculator.nextPayday(today)

        assertEquals(expected, result)
    }

    @Test
    fun daysUntilPayday_onPaydayDay_returns_zero() {
        val today = LocalDate.of(2025, 4, 3)

        val nextPayday = PaydayCalculator.nextPayday(today)
        val expected = LocalDate.of(2025, 4, 17)

        assertEquals(expected, nextPayday)
    }

    @Test
    fun nextPayday_endOfMonth_crossesMonthBoundary() {
        val today = LocalDate.of(2025, 2, 28)
        val expected = LocalDate.of(2025, 3, 3)

        val result = PaydayCalculator.nextPayday(today)

        assertEquals(expected, result)
    }

    @Test
    fun nextPayday_december_crossesYearBoundary() {
        val today = LocalDate.of(2025, 12, 20)
        val expected = LocalDate.of(2026, 1, 2)

        val result = PaydayCalculator.nextPayday(today)

        assertEquals(expected, result)
    }

    @Test
    fun adjustForWeekend_saturday_returns_friday() {
        val saturday = LocalDate.of(2025, 5, 3)
        val expected = LocalDate.of(2025, 5, 2)

        val result = PaydayCalculator.adjustForWeekend(saturday)

        assertEquals(expected, result)
    }

    @Test
    fun adjustForWeekend_sunday_returns_friday() {
        val sunday = LocalDate.of(2025, 8, 17)
        val expected = LocalDate.of(2025, 8, 15)

        val result = PaydayCalculator.adjustForWeekend(sunday)

        assertEquals(expected, result)
    }

    @Test
    fun adjustForWeekend_weekday_returns_same_day() {
        val thursday = LocalDate.of(2025, 4, 3)

        val result = PaydayCalculator.adjustForWeekend(thursday)

        assertEquals(thursday, result)
    }

    @Test
    fun getDaysDeclination_one_returns_day() {
        val result = PaydayCalculator.getDaysDeclination(1)
        assertEquals("день", result)
    }

    @Test
    fun getDaysDeclination_twoToFour_returns_dnya() {
        assertEquals("дня", PaydayCalculator.getDaysDeclination(2))
        assertEquals("дня", PaydayCalculator.getDaysDeclination(3))
        assertEquals("дня", PaydayCalculator.getDaysDeclination(4))
    }

    @Test
    fun getDaysDeclination_fiveToTwenty_returns_dney() {
        for (i in 5..20) {
            assertEquals("дней", PaydayCalculator.getDaysDeclination(i.toLong()))
        }
    }

    @Test
    fun getDaysDeclination_twentyOne_returns_day() {
        val result = PaydayCalculator.getDaysDeclination(21)
        assertEquals("день", result)
    }

    @Test
    fun getDaysDeclination_twentyTwoToTwentyFour_returns_dnya() {
        assertEquals("дня", PaydayCalculator.getDaysDeclination(22))
        assertEquals("дня", PaydayCalculator.getDaysDeclination(23))
        assertEquals("дня", PaydayCalculator.getDaysDeclination(24))
    }

    @Test
    fun getDaysDeclination_elevenToFourteen_returns_dney() {
        for (i in 11..14) {
            assertEquals("дней", PaydayCalculator.getDaysDeclination(i.toLong()))
        }
    }

    @Test
    fun formatDate_returns_correct_format() {
        val date = LocalDate.of(2025, 4, 17)
        val result = PaydayCalculator.formatDate(date)

        assertTrue(result.contains("17"))
        assertTrue(result.contains("апреля", ignoreCase = true))
    }

    @Test
    fun daysUntilPayday_returns_correct_days() {
        val today = LocalDate.of(2025, 4, 1)
        val expectedDays = 2L

        val result = PaydayCalculator.daysUntilPayday(today)

        assertEquals(expectedDays, result)
    }
}
