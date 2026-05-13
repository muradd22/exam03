package com.example.countdowntimer

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.*

class TimerViewModel : ViewModel() {
    private var timerJob: Job? = null

    fun startCountdown(
        totalSeconds: Int,
        onTick: (Int) -> Unit,
        onFinished: () -> Unit
    ) {
        timerJob?.cancel()
        timerJob = CoroutineScope(Dispatchers.Main).launch {
            for (i in totalSeconds downTo 0) {
                onTick(i)
                if (i > 0) {
                    delay(1000L)
                }
            }
            onFinished()
        }
    }

    fun cancelTimer() {
        timerJob?.cancel()
    }

    override fun onCleared() {
        super.onCleared()
        cancelTimer()
    }
}