package edu.iesam.loginplayground.feature.login.domain

interface UserRepository {
    fun getUser(username: String): User
}