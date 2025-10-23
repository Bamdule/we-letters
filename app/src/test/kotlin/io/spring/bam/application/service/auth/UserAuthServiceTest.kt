package io.spring.bam.application.service.auth

import io.spring.bam.application.common.exception.DuplicateUserException
import io.spring.bam.application.common.exception.PasswordInvalidException
import io.spring.bam.application.common.exception.UserNotFoundException
import io.spring.bam.application.domain.user.User
import io.spring.bam.application.dto.auth.GenerateTokenCommand
import io.spring.bam.application.dto.auth.TokenResult
import io.spring.bam.application.dto.auth.UserLoginCommand
import io.spring.bam.application.dto.auth.UserSignUpCommand
import io.spring.bam.application.dto.user.CheckDuplicateUserQuery
import io.spring.bam.application.dto.user.FindUserLoginQuery
import io.spring.bam.application.port.outbound.auth.TokenProviderPort
import io.spring.bam.application.port.outbound.user.UserCommandPort
import io.spring.bam.application.port.outbound.user.UserQueryPort
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.springframework.security.crypto.password.PasswordEncoder

@ExtendWith(MockitoExtension::class) // Mockito 기능을 활성화
class UserAuthServiceTest {

    @Mock
    private lateinit var tokenProviderPort: TokenProviderPort

    @Mock
    private lateinit var userQueryPort: UserQueryPort

    @Mock
    private lateinit var userCommandPort: UserCommandPort

    @Mock
    private lateinit var passwordEncoder: PasswordEncoder

    @InjectMocks // Mock 객체들을 실제 테스트 대상인 UserAuthService에 주입
    private lateinit var userAuthService: UserAuthService


    @Test
    @DisplayName("성공: 정상적인 정보로 회원가입을 요청하면 성공한다")
    fun signup_success() {
        // given
        val command = UserSignUpCommand("testuser", "test@email.com", "password123")
        val encodedPassword = "encodedPassword"
        val savedUser = User(id = 1L, name = command.name, email = command.email, password = encodedPassword)

        // Mock 설정: 중복된 사용자가 없고, 비밀번호가 인코딩되고, 사용자가 성공적으로 저장됨
        whenever(userQueryPort.existsBy(any<CheckDuplicateUserQuery>())).thenReturn(false)
        whenever(passwordEncoder.encode(command.password)).thenReturn(encodedPassword)
        whenever(userCommandPort.create(any<User>())).thenReturn(savedUser)

        // when
        val result = userAuthService.signup(command)

        // then
        assertThat(result.id).isEqualTo(savedUser.id)
        assertThat(result.email).isEqualTo(savedUser.email)

        // Mock 객체들의 메서드가 올바르게 호출되었는지 검증
        verify(userQueryPort).existsBy(any<CheckDuplicateUserQuery>())
        verify(passwordEncoder).encode(command.password)
        verify(userCommandPort).create(any<User>())
    }

    @Test
    @DisplayName("실패: 이미 존재하는 이메일로 가입을 시도하면 DuplicateUserException이 발생한다")
    fun signup_fail_when_email_is_duplicated() {
        // given
        val command = UserSignUpCommand("testuser", "test@email.com", "password123")

        // Mock 설정: 이메일이 이미 존재한다고 가정
        whenever(userQueryPort.existsBy(any<CheckDuplicateUserQuery>())).thenReturn(true)

        // when & then
        assertThrows<DuplicateUserException> {
            userAuthService.signup(command)
        }

        // create 메서드는 절대 호출되면 안 됨을 검증
        verify(userCommandPort, never()).create(any())
    }


    @Test
    @DisplayName("성공: 올바른 이메일과 비밀번호로 로그인하면 토큰이 발급된다")
    fun login_success() {
        // given
        val command = UserLoginCommand("test@email.com", "password123")
        val foundUser = User(id = 1L, name = "testuser", email = command.email, password = "encodedPassword")
        val mockTokenResult = TokenResult("accessToken", 3600, "refreshToken", 86400)

        // Mock 설정
        whenever(userQueryPort.findLogin(any<FindUserLoginQuery>())).thenReturn(foundUser)
        whenever(passwordEncoder.matches(command.password, foundUser.password)).thenReturn(true)
        whenever(tokenProviderPort.generateToken(any<GenerateTokenCommand>())).thenReturn(mockTokenResult)

        // when
        val result = userAuthService.login(command)

        // then
        assertThat(result.accessToken).isEqualTo(mockTokenResult.accessToken)
        assertThat(result.accessTokenExpiresIn).isEqualTo(mockTokenResult.accessTokenExpiresIn)
        assertThat(result.refreshToken).isEqualTo(mockTokenResult.refreshToken)
        assertThat(result.refreshTokenExpiresIn).isEqualTo(mockTokenResult.refreshTokenExpiresIn)

        // Mock 객체들의 메서드가 올바르게 호출되었는지 검증
        verify(userQueryPort).findLogin(any<FindUserLoginQuery>())
        verify(passwordEncoder).matches(command.password, foundUser.password)
        verify(tokenProviderPort).generateToken(any<GenerateTokenCommand>())
    }

    @Test
    @DisplayName("실패: 존재하지 않는 이메일로 로그인하면 UserNotFoundException이 발생한다")
    fun login_fail_when_user_not_found() {
        // given
        val command = UserLoginCommand("nonexistent@email.com", "password123")

        // Mock 설정: 사용자를 찾을 수 없음 (null 반환)
        whenever(userQueryPort.findLogin(any<FindUserLoginQuery>())).thenReturn(null)

        // when & then
        assertThrows<UserNotFoundException> {
            userAuthService.login(command)
        }


        @Test
        @DisplayName("실패: 비밀번호가 틀리면 PasswordInvalidException이 발생한다")
        fun login_fail_when_password_is_invalid() {
            // given
            val command = UserLoginCommand("test@email.com", "wrong_password")
            val foundUser = User(id = 1L, name = "testuser", email = command.email, password = "encodedPassword")

            // Mock 설정
            whenever(userQueryPort.findLogin(any<FindUserLoginQuery>())).thenReturn(foundUser)
            whenever(passwordEncoder.matches(command.password, foundUser.password)).thenReturn(false)

            // when & then
            assertThrows<PasswordInvalidException> {
                userAuthService.login(command)
            }

            // 토큰 생성 로직은 절대 호출되면 안 됨을 검증
            verify(tokenProviderPort, never()).generateToken(any())
        }
    }
}