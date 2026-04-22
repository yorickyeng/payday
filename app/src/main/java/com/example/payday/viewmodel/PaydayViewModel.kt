package com.example.payday.viewmodel

import androidx.lifecycle.ViewModel
import com.example.payday.domain.PaydayCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.time.LocalDate
import java.util.Locale

data class PaydayUiState(
    val daysLeft: Long = 0,
    val paydayDate: LocalDate = LocalDate.now(),
    val paydayDateFormatted: String = "",
    val balanceInput: String = "",
    val perDayAmount: Long = 0,
    val isPaydayToday: Boolean = false,
    val daysDeclination: String = "дней",
)

class PaydayViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PaydayUiState())
    val uiState: StateFlow<PaydayUiState> = _uiState.asStateFlow()

    init {
        loadPaydayData()
    }

    private fun loadPaydayData() {
        val today = LocalDate.now()
        val daysLeft = PaydayCalculator.daysUntilPayday(today)
        val paydayDate = PaydayCalculator.nextPayday(today)
        val isPaydayToday = daysLeft == 0L

        _uiState.update { currentState ->
            currentState.copy(
                daysLeft = daysLeft,
                paydayDate = paydayDate,
                paydayDateFormatted = PaydayCalculator.formatDate(paydayDate),
                isPaydayToday = isPaydayToday,
                daysDeclination = PaydayCalculator.getDaysDeclination(daysLeft),
            )
        }
    }

    fun updateBalance(balance: String) {
        _uiState.update { currentState ->
            val numericBalance = balance.filter { it.isDigit() || it == '.' }.toLongOrNull() ?: 0L
            val daysLeft = currentState.daysLeft
            val perDayAmount = if (daysLeft > 0) numericBalance / daysLeft else 0L

            currentState.copy(
                balanceInput = balance,
                perDayAmount = perDayAmount,
            )
        }
    }

    fun formatCurrency(amount: Long): String {
        val format = NumberFormat.getNumberInstance(Locale("ru", "RU"))
        return "${format.format(amount)} ₽"
    }
}
