package com.example.payday.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.payday.ui.components.AnimatedBackground
import com.example.payday.ui.components.BalanceCard
import com.example.payday.ui.components.CountdownDisplay
import com.example.payday.viewmodel.PaydayViewModel

@Composable
fun PaydayScreen(
    viewModel: PaydayViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    AnimatedBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                CountdownDisplay(
                    daysLeft = uiState.daysLeft,
                    paydayDateFormatted = uiState.paydayDateFormatted,
                    isPaydayToday = uiState.isPaydayToday,
                    modifier = Modifier.weight(1f),
                )

                BalanceCard(
                    balanceInput = uiState.balanceInput,
                    perDayAmount = uiState.perDayAmount,
                    daysLeft = uiState.daysLeft,
                    isPaydayToday = uiState.isPaydayToday,
                    onBalanceChange = { viewModel.updateBalance(it) },
                    formatCurrency = { viewModel.formatCurrency(it) },
                    modifier = Modifier.padding(bottom = 48.dp),
                )
            }
        }
    }
}
