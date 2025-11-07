package com.kk.cleanartechturesample.data.model



data class UserDto(
    val id: Int,
    val name: String,
    val company: String? = null,
    val username: String? = null,
    val email: String? = null,
    val address: String? = null,
    val zip: String? = null,
    val state: String? = null,
    val country: String? = null,
    val phone: String? = null,
    val photo: String? = null
)