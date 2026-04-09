package com.aredking.udmurtlingua.api.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Если тестируете на эмуляторе, 10.0.2.2 — это адрес вашего ПК (localhost)
    private const val BASE_URL = "https://m81d7r-85-140-86-128.ru.tuna.am"

    val instance: MyApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(MyApiService::class.java)
    }
}