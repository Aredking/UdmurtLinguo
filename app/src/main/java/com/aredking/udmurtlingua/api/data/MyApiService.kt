package com.aredking.udmurtlingua.api.data

import com.aredking.udmurtlingua.api.models.User
import retrofit2.http.GET

interface MyApiService {
    @GET("/users") // Путь на вашем Flask сервере
    suspend fun getUsers(): List<User>
}