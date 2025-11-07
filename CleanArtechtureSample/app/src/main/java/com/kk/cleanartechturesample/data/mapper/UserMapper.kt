package com.kk.cleanartechturesample.data.mapper

import com.kk.cleanartechturesample.data.model.UserDto
import com.kk.cleanartechturesample.domain.model.User

object UserMapper {
    fun fromDto(dto: UserDto): User = User(
        id = dto.id,
        name = dto.name,
        company = dto.company,
        username = dto.username,
        email = dto.email,
        address = dto.address,
        zip = dto.zip,
        state = dto.state,
        country = dto.country,
        phone = dto.phone,
        photoUrl = dto.photo
    )
    
    fun fromDtoList(dtos: List<UserDto> ): List<User> =  dtos.map {
        fromDto(it)
    }
}