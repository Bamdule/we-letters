package io.spring.bam.adapter.inbound.web.controller

import io.spring.bam.adapter.inbound.web.controller.config.RestDocsTestSupport
import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import io.spring.bam.application.dto.user.UserDetailResult
import io.spring.bam.application.port.inbound.user.UserUseCase
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.given
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.restdocs.payload.JsonFieldType
import org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath
import org.springframework.restdocs.request.RequestDocumentation.parameterWithName
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.time.LocalDateTime

@WebMvcTest(UserController::class)
class UserControllerTest : RestDocsTestSupport() {
    @MockitoBean
    private lateinit var userUseCase: UserUseCase

    @Test
    fun `GET - 회원 조회 테스트`() {
        val result = UserDetailResult(1L, "tester", "test@test.com", LocalDateTime.now(), LocalDateTime.now())
        given { userUseCase.find(any()) }.willReturn(result)

        getPerform(
            PerformPayload(
                path = "/api/v1/users/me",
                documentId = "회원 상세 조회",
                summary = "회원 정보 상세 조회",
                matchers = listOf(
                    jsonPath("$.data.id").value(result.id),
                    jsonPath("$.data.email").value(result.email),
                    jsonPath("$.data.name").value(result.name),
                    jsonPath("$.data.updatedAt").value(result.updatedAt.toString()),
                    jsonPath("$.data.createdAt").value(result.createdAt.toString()),
                    jsonPath("$.result").value(ApiResponse.Result.SUCCESS.name),
                    status().isOk
                ),
                responseFields = listOf(
                    fieldWithPath("data.id").type(JsonFieldType.NUMBER).description("회원 고유 SEQ"),
                    fieldWithPath("data.email").type(JsonFieldType.STRING).description("회원 아이디 (이메일)"),
                    fieldWithPath("data.name").type(JsonFieldType.STRING).description("회원 이름"),
                    fieldWithPath("data.updatedAt").type(JsonFieldType.STRING).description("회원 수정일"),
                    fieldWithPath("data.createdAt").type(JsonFieldType.STRING).description("회원 등록일"),
                    fieldWithPath("result").type(JsonFieldType.STRING).description("API 응답 결과")
                )
            )
        )
    }
}