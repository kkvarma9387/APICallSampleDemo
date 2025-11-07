package com.kk.cleanartechturesample.data.api

import com.kk.cleanartechturesample.data.model.UserDto
import com.kk.cleanartechturesample.domain.model.User
import retrofit2.http.GET

interface UserApiService {

    @GET("/users")
    suspend fun getUsers(): List<UserDto>
}