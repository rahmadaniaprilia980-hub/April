package com.example.dashboardiot.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dashboardiot.model.SensorData
import com.example.dashboardiot.network.NetworkConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow import kotlinx.coroutines.launch
class SensorViewModel : ViewModel() {
    private val _sensorData = MutableStateFlow<SensorData?>(null)
    val sensorData: StateFlow<SensorData?> = _sensorData

    init {
        startPolling()
    }
    private fun startPolling() {
        viewModelScope.launch {
            try {
                val response =
                    NetworkConfig.getService().getSensorData()
                _sensorData.value = response
            } catch (e: Exception) {
            { e.printStackTrace()
                }
                delay(2000)
            }
        }
    }
}