package com.example.go_capai

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    // SEMENTARA: Pakai IP contoh dulu. Nanti wajib diganti dengan IP asli laptop Anda
    private const val BASE_URL = "http://10.195.219.187:8000/api/"

    val instance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}