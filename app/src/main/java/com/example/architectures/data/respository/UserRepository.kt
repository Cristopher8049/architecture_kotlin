package com.example.architectures.data.respository

import com.example.architectures.data.api.ApiService
import com.example.architectures.data.api.toDomain
import com.example.architectures.data.model.User

class UserRepository(
    private val apiService: ApiService
) {

    private val localUsersCache = mutableListOf<User>()


    suspend fun getUsers(): List<User> {
        val networkUsers = apiService.getUsers().map { it.toDomain() }

        localUsersCache.clear()
        localUsersCache.addAll(networkUsers)
        return localUsersCache.toList()
    }

    suspend fun addUser(name: String): User {

        val newId = (localUsersCache.maxOfOrNull { it.id } ?: 0) + 1
        val newUser = User(newId, "$name (Agregado)")

        localUsersCache.add(newUser)
        return newUser
    }
}