package com.kk.cleanartechturesample.data.repository

import android.util.Log.e
import com.kk.cleanartechturesample.data.api.UserApiService
import com.kk.cleanartechturesample.data.mapper.UserMapper
import com.kk.cleanartechturesample.data.remote.UsersRemoteDataSource
import com.kk.cleanartechturesample.domain.model.User
import com.kk.cleanartechturesample.domain.repository.UserRepository
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class UserRepositoryImpl  @Inject  constructor(
    private val remote: UsersRemoteDataSource
): UserRepository{
    override suspend fun getUsers(): Result<List<User>> {
        return try {
            val dtoList  = remote.fetchUsers()
            val users = UserMapper.fromDtoList(dtoList)
            Result.success(users)
        } catch (e: CancellationException) {
            throw e
        } catch (t: Throwable) {
            Result.failure(t)
        }
    }
}