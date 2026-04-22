package com.example.payday.domain

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object PaydayCalculator {

    private val PAYDAY_DAYS = listOf(3, 17)

    fun nextPayday(today: LocalDate): LocalDate {
        val candidates = generateCandidates(today)
            .map { adjustForWeekend(it) }
            .filter { it > today }
            .sorted()

        return candidates.firstOrNull() ?: run {
            generateCandidates(today.plusMonths(1))
                .map { adjustForWeekend(it) }
                .filter { it > today }
                .minOf { it }
        }
    }

    fun daysUntilPayday(today: LocalDate): Long {
        val payday = nextPayday(today)
        return ChronoUnit.DAYS.between(today, payday)
    }

    fun isPaydayToday(today: LocalDate): Boolean {
        val adjustedToday = adjustForWeekend(today)
        return PAYDAY_DAYS.contains(today.dayOfMonth) &&
                (today.dayOfWeek == DayOfWeek.FRIDAY ||
                        today.dayOfWeek == DayOfWeek.MONDAY ||
                        today.dayOfWeek == DayOfWeek.TUESDAY ||
                        today.dayOfWeek == DayOfWeek.WEDNESDAY ||
                        today.dayOfWeek == DayOfWeek.THURSDAY)
    }

    fun adjustForWeekend(date: LocalDate): LocalDate {
        return when (date.dayOfWeek) {
            DayOfWeek.SATURDAY -> date.minusDays(1)
            DayOfWeek.SUNDAY -> date.minusDays(2)
            else -> date
        }
    }

    private fun generateCandidates(referenceDate: LocalDate): List<LocalDate> {
        val currentMonth = referenceDate.month
        val currentYear = referenceDate.year
        val nextMonth = currentMonth.plus(1)
        val nextYear = if (nextMonth == java.time.Month.JANUARY) currentYear + 1 else currentYear

        return PAYDAY_DAYS.flatMap { day ->
            listOf(
                LocalDate.of(currentYear, currentMonth, day),
                LocalDate.of(nextYear, nextMonth, day),
            )
        }
    }

    fun formatDate(date: LocalDate): String {
        val day = date.dayOfMonth
        val month = date.month.getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale("ru"))
        val dayOfWeek = date.dayOfWeek.getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale("ru"))
        return "$day $month, $dayOfWeek"
    }

    fun getDaysDeclination(days: Long): String {
        val lastDigit = days % 10
        val lastTwoDigits = days % 100

        return when {
            lastTwoDigits in 11L..19L -> "дней"
            lastDigit == 1L -> "день"
            lastDigit in 2L..4L -> "дня"
            else -> "дней"
        }
    }
}
