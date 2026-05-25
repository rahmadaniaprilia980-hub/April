package com.example.dashboardiot.network

import com.example.dashboardiot.model.SensorData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("api/sensor")
    suspend fun getSensorData(): SensorData
}

object NetworkConfig { // Sesuaikan dengan IP laptop
     private const val BASE_URL = "http://10.72.232.35:4000/"
    fun getService(): ApiService
    { return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java) } }