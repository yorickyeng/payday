package com.example.payday.ui.preview

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.payday.ui.screen.PaydayScreen
import com.example.payday.ui.theme.PaydayTheme

@Preview(
    name = "Light Theme",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
)
@Composable
fun PaydayScreenLightPreview() {
    PaydayTheme(
        darkTheme = false,
        dynamicColor = false,
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            PaydayScreen()
        }
    }
}

@Preview(
    name = "Dark Theme",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
)
@Composable
fun PaydayScreenDarkPreview() {
    PaydayTheme(
        darkTheme = true,
        dynamicColor = false,
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            PaydayScreen()
        }
    }
}

@Preview(
    name = "Dynamic Colors",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
)
@Composable
fun PaydayScreenDynamicPreview() {
    PaydayTheme(
        darkTheme = false,
        dynamicColor = true,
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            PaydayScreen()
        }
    }
}
