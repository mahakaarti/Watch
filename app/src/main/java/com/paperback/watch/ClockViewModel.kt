package com.paperback.watch

import android.os.Handler
import android.os.Looper
import androidx.collection.emptyLongSet
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.time.Clock

class ClockViewModel : ViewModel() {


    private val _time = MutableLiveData("00:00:00:00")
    val time: LiveData<String> get() = _time


    var pausedElapsed: Long = 0L
    var startTime: Long = 0L

    private val _isRunning = MutableLiveData(false)
    val isRunning: LiveData<Boolean> get() = _isRunning

    fun start() {
        if (_isRunning.value != true)  {
            startTime = System.currentTimeMillis()
            _isRunning.value = true
            updateTime()

        }

    }

    fun stop() {
        _isRunning.value = false
        pausedElapsed = System.currentTimeMillis() - startTime

    }

    fun resume() {
        if (_isRunning.value != true)  {
            startTime = System.currentTimeMillis() - pausedElapsed
            _isRunning.value = true
            updateTime()
        }
    }
    fun reset() {
        _isRunning.value = false
        pausedElapsed = 0L
        _time.value = "00:00:00:00"

    }


    fun updateTime() {

        if (_isRunning.value == true)  {
            val now = System.currentTimeMillis()
            val elapsed = now - startTime


            val hours = elapsed / (1000 * 60 * 60) % 24
            val seconds = (elapsed / 1000) % 60
            val minutes = (elapsed / (1000 * 60)) % 60
            val millis = (elapsed % 1000) / 10

            _time.value = String.format("%02d:%02d:%02d:%02d", hours, minutes, seconds, millis)

            // Schedule next update
            Handler(Looper.getMainLooper()).postDelayed({ updateTime() }, 50)
        }
    }
}