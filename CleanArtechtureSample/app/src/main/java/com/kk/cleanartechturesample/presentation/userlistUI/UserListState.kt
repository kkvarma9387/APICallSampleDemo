package com.kk.cleanartechturesample.presentation.userlistUI

import com.kk.cleanartechturesample.domain.model.User

sealed class UserListState {
    object Idle : UserListState()
    object Loading : UserListState()
    data class Success(val users: List<User>) : UserListState()
    data class Error(val message: String) : UserListState()
}