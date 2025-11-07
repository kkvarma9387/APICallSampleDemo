package com.kk.cleanartechturesample.domain.repository

import com.kk.cleanartechturesample.domain.model.User

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}