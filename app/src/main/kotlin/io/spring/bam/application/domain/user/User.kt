package io.spring.bam.application.domain.user

import java.time.LocalDateTime

data class User constructor(
    val id: Long? = null,
    var email: String,
    val name: String,
    val password: String,
    val updatedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime? = null,
) {

    init {
        if (email.isBlank()) throw IllegalArgumentException("Email cannot be blank")
        if (name.isBlank()) throw IllegalArgumentException("Email cannot be blank")
        if (password.isBlank()) throw IllegalArgumentException("Email cannot be blank")
    }

    companion object {
        fun create(
            name: String,
            email: String,
            encodedPassword: String
        ) = User(null, email, name, encodedPassword)
    }
}