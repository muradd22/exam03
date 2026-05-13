# МДК 01.03 Разработка мобильных приложений
# Экзамен 12.05
Специальность: ИП  
Выполнил: Курпеев Мурад

## Вариант 9. «Таймер обратного отсчёта»

Поле ввода для количества секунд и кнопка «Старт». После нажатия запускается обратный отсчёт, текущее значение отображается крупным текстом. При достижении 0 выводится «Время вышло!». Использовать `LaunchedEffect` с `delay`. Кнопка «Старт» во время отсчёта неактивна.

Решение 
```kotlin
package com.example.countdowntimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CountdownTimerScreen()
                }
            }
        }
    }
}

@Composable
fun CountdownTimerScreen(viewModel: TimerViewModel = viewModel()) {
    var inputSeconds by remember { mutableStateOf("") }
    var remainingSeconds by remember { mutableIntStateOf(0) }
    var isTimerRunning by remember { mutableStateOf(false) }
    var timerFinished by remember { mutableStateOf(false) }

    LaunchedEffect(isTimerRunning) {
        if (isTimerRunning) {
            timerFinished = false
            viewModel.startCountdown(
                totalSeconds = remainingSeconds,
                onTick = { seconds ->
                    remainingSeconds = seconds
                },
                onFinished = {
                    isTimerRunning = false
                    timerFinished = true
                }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Таймер обратного отсчёта",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = inputSeconds,
            onValueChange = { newValue ->
                if (newValue.isEmpty() || newValue.all { it.isDigit() }) {
                    inputSeconds = newValue
                    if (newValue.isNotEmpty()) {
                        remainingSeconds = newValue.toInt()
                    }
                }
            },
            label = { Text("Введите количество секунд") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            enabled = !isTimerRunning,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        if (timerFinished) {
            Text(
                text = "Время вышло!",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        } else if (isTimerRunning || remainingSeconds > 0) {
            Text(
                text = "$remainingSeconds",
                fontSize = 72.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        Button(
            onClick = {
                if (inputSeconds.isNotEmpty()) {
                    remainingSeconds = inputSeconds.toInt()
                    isTimerRunning = true
                }
            },
            enabled = !isTimerRunning && inputSeconds.isNotEmpty() &&
                    (inputSeconds.toIntOrNull() ?: 0) > 0,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = if (isTimerRunning) "Отсчёт..." else "Старт",
                fontSize = 18.sp
            )
        }
    }
}
```

<img src="kotlin.png">"# examen03" 
