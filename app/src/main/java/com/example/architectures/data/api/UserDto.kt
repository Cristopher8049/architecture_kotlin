package com.example.architectures.data.api

import com.example.architectures.data.model.User

data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)

fun UserDto.toDomain(): User {
    return User(id = this.id, name = this.name)
}