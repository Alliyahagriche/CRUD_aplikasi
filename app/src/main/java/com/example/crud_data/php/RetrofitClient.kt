package com.example.crud_data.php

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2/DataApiAplikasi/" // Gunakan 10.0.2.2 untuk emulator mengakses localhost laptop

    val instance: ApiService by lazy {
        val gson = GsonBuilder()
            .setLenient() // Tambahkan ini
            .create()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
        retrofit.create(ApiService::class.java)
    }
}
