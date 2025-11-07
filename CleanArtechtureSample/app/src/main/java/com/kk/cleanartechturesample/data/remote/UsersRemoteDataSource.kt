package com.kk.cleanartechturesample.data.remote

import com.kk.cleanartechturesample.data.api.UserApiService
import jakarta.inject.Inject

class UsersRemoteDataSource @Inject constructor(
    private val api: UserApiService
) {
    suspend fun fetchUsers() = api.getUsers()
}