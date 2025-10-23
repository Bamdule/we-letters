package io.spring.bam.application.service.auth

import io.spring.bam.application.common.exception.DuplicateUserException
import io.spring.bam.application.common.exception.PasswordInvalidException
import io.spring.bam.application.common.exception.UserNotFoundException
import io.spring.bam.application.domain.user.User
import io.spring.bam.application.dto.auth.*
import io.spring.bam.application.dto.user.CheckDuplicateUserQuery
import io.spring.bam.application.dto.user.FindUserLoginQuery
import io.spring.bam.application.port.inbound.auth.UserAuthUseCase
import io.spring.bam.application.port.outbound.auth.TokenProviderPort
import io.spring.bam.application.port.outbound.user.UserCommandPort
import io.spring.bam.application.port.outbound.user.UserQueryPort
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserAuthService(
    private val tokenProviderPort: TokenProviderPort,
    private val userQueryPort: UserQueryPort,
    private val userCommandPort: UserCommandPort,
    private val passwordEncoder: PasswordEncoder
) : UserAuthUseCase {

    @Transactional
    override fun signup(userSignUpCommand: UserSignUpCommand): UserSignUpResult {
        val email = userSignUpCommand.email
        val name = userSignUpCommand.name

        if (userQueryPort.existsBy(CheckDuplicateUserQuery(email = email))) {
            throw DuplicateUserException(email)
        }
        val user = User.create(
            name = name,
            email = email,
            encodedPassword = passwordEncoder.encode(userSignUpCommand.password)
        )

        val savedUser = userCommandPort.create(user)
        return UserSignUpResult.from(savedUser)
    }

    override fun login(userLoginCommand: UserLoginCommand): TokenResult {
        val user: User = userQueryPort.findLogin(FindUserLoginQuery(userLoginCommand.email))
            ?: throw UserNotFoundException(userLoginCommand.email)

        if (!passwordEncoder.matches(userLoginCommand.password, user.password)) {
            throw PasswordInvalidException()
        }
        return tokenProviderPort.generateToken(GenerateTokenCommand(user.id!!))
    }
}