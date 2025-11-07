package com.kk.cleanartechturesample.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.kk.cleanartechturesample.domain.model.User
import com.kk.cleanartechturesample.domain.usecase.GetUsersUseCase
import com.kk.cleanartechturesample.presentation.userlistUI.UserListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UserListState>(UserListState.Idle)
    val state = _state.asStateFlow()

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        _state.value = UserListState.Loading
        viewModelScope.launch {
            val result = try {
                getUsersUseCase()
            } catch (t: Throwable) {
                Result.failure(t)
            }

          
            
        if (result.isSuccess) {
            val users = result.getOrNull() ?: emptyList()
            _state.value = UserListState.Success(users)
        } else {
            val error = result.exceptionOrNull()?.message ?: "Unknown error"
            _state.value = UserListState.Error(error)
        }
        }
    }

}
