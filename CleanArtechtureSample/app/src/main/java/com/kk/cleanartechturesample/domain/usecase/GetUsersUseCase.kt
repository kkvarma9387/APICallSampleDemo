package com.kk.cleanartechturesample.domain.usecase

import com.kk.cleanartechturesample.domain.model.User
import com.kk.cleanartechturesample.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(): Result<List<User>> {
        return repository.getUsers()
    }
}