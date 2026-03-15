package com.primalpioneer.counter

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("counter_prefs", Context.MODE_PRIVATE)
    
    private val _count = MutableStateFlow(prefs.getInt("count", 0))
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value++
        save()
    }

    fun decrement() {
        _count.value--
        save()
    }

    fun reset() {
        _count.value = 0
        save()
    }

    private fun save() {
        prefs.edit().putInt("count", _count.value).apply()
    }
}
