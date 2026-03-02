package com.example.kotlinprac6.ui.timer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TimerInputScreen(
    modifier: Modifier = Modifier,
    onStartTimer: (Int) -> Unit
) {
    var textState by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 16.dp),  // ✅ all = Dp
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text(
            text = "⏱️ Введите секунды",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = textState,
            onValueChange = { textState = it.filter { char -> char.isDigit() } },
            label = { Text("Секунды") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth(0.8f)  // ✅ Float для fillMaxWidth
                .padding(bottom = 16.dp),  // ✅ Dp для padding
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val seconds = textState.toIntOrNull() ?: 0
                if (seconds > 0) onStartTimer(seconds)
            },
            modifier = Modifier.fillMaxWidth(0.8f),  // ✅ Float
            enabled = textState.toIntOrNull()?.let { it > 0 } == true
        ) {
            Text("🚀 Запустить таймер")
        }
    }
}