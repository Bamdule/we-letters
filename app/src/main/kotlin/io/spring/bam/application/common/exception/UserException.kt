package io.spring.bam.application.common.exception

import org.springframework.http.HttpStatus


class DuplicateUserException(
    email: String
) : BusinessException(
    httpStatus = HttpStatus.CONFLICT,
    errorCode = "DUPLICATE_USER",
    message = "이미 가입된 이메일입니다: $email"
)

class UserNotFoundException(
    email: String
) : BusinessException(
    httpStatus = HttpStatus.NOT_FOUND,
    errorCode = "USER_NOT_FOUND",
    message = "사용자를 찾을 수 없습니다: $email"
)

class PasswordInvalidException() : BusinessException(
    httpStatus = HttpStatus.BAD_REQUEST,
    errorCode = "INVALID_PASSWORD",
    message = "비밀번호가 틀렸습니다."
)
