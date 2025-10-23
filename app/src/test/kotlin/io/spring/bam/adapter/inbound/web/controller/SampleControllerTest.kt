package io.spring.bam.adapter.inbound.web.controller


import io.spring.bam.adapter.inbound.web.controller.config.RestDocsTestSupport
import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import org.junit.jupiter.api.Test
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.restdocs.payload.JsonFieldType
import org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath
import org.springframework.restdocs.request.RequestDocumentation.parameterWithName
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.util.LinkedMultiValueMap

@WebMvcTest(SampleController::class)
class SampleControllerTest : RestDocsTestSupport() {

    @Test
    fun `GET - Path Parameters 테스트`() {
        val sampleId = 123L
        getPerform(
            PerformPayload(
                path = "/api/samples/{sampleId}",
                pathVariables = listOf(sampleId),
                documentId = "샘플 조회",
                summary = "샘플 정보 조회",
                pathParameterDescriptors = listOf(
                    parameterWithName("sampleId").description("조회할 샘플 ID")
                ),
                matchers = listOf(
                    jsonPath("$.data.id").value(sampleId),
                    jsonPath("$.data.name").value("sample"),
                    jsonPath("$.data.email").value("${sampleId}@email.com"),
                    jsonPath("$.result").value(ApiResponse.Result.SUCCESS.name),
                    status().isOk
                ),
                responseFields = listOf(
                    fieldWithPath("data.id").type(JsonFieldType.NUMBER).description("샘플 ID"),
                    fieldWithPath("data.name").type(JsonFieldType.STRING).description("샘플 이름"),
                    fieldWithPath("data.email").type(JsonFieldType.STRING).description("샘플 이메일"),
                    fieldWithPath("result").type(JsonFieldType.STRING).description("API 응답 결과")
                )
            )
        )
    }

    @Test
    fun `GET - Query Parameters 테스트`() {
        val multiValueMap = LinkedMultiValueMap<String, String>()
        val email = "test@email.com"
        multiValueMap.add("email", email)

        getPerform(
            PerformPayload(
                path = "/api/samples",
                queryParams = multiValueMap,
                documentId = "샘플 목록 조회",
                summary = "샘플 이메일 검색",
                parameterDescriptors = listOf(
                    parameterWithName("email").description("검색할 샘플 이메일")
                ),
                matchers = listOf(
                    jsonPath("$.data.sampleList[0].id").value(1L),
                    jsonPath("$.data.sampleList[0].name").value("Found Sample"),
                    jsonPath("$.data.sampleList[0].email").value(email),
                    jsonPath("$.result").value(ApiResponse.Result.SUCCESS.name),
                    status().isOk
                ),
                responseFields = listOf(
                    fieldWithPath("data.sampleList[].id").type(JsonFieldType.NUMBER).description("샘플 ID"),
                    fieldWithPath("data.sampleList[].name").type(JsonFieldType.STRING).description("샘플 이름"),
                    fieldWithPath("data.sampleList[].email").type(JsonFieldType.STRING).description("샘플 이메일"),
                    fieldWithPath("result").type(JsonFieldType.STRING).description("API 응답 결과")
                )
            )
        )
    }

    @Test
    fun `POST - Request Body 테스트`() {
        val request = CreateSampleRequest("New sample", "new.sample@email.com")

        postPerform(
            PerformPayload(
                path = "/api/samples",
                requestBody = request,
                documentId = "샘플 생성",
                summary = "신규 샘플 생성",
                requestFields = listOf(
                    fieldWithPath("name").type(JsonFieldType.STRING).description("신규 샘플 이름"),
                    fieldWithPath("email").type(JsonFieldType.STRING).description("신규 샘플 이메일")
                ),
                matchers = listOf(
                    jsonPath("$.data.id").value(1L),
                    jsonPath("$.data.name").value(request.name),
                    jsonPath("$.data.email").value(request.email),
                    jsonPath("$.result").value(ApiResponse.Result.SUCCESS.name),
                    status().isOk
                ),
                responseFields = listOf(
                    fieldWithPath("data.id").type(JsonFieldType.NUMBER).description("생성된 샘플 ID"),
                    fieldWithPath("data.name").type(JsonFieldType.STRING).description("샘플 이름"),
                    fieldWithPath("data.email").type(JsonFieldType.STRING).description("샘플 이메일"),
                    fieldWithPath("result").type(JsonFieldType.STRING).description("API 응답 결과")
                )
            )
        )
    }

    @Test
    fun `DELETE - 응답 본문이 없는 경우 테스트`() {
        deletePerform(
            PerformPayload(
                path = "/api/samples/{sampleId}",
                pathVariables = listOf(123L),
                matchers = listOf(status().isOk),
                documentId = "샘플 삭제",
                summary = "샘플 정보 삭제",
                pathParameterDescriptors = listOf(
                    parameterWithName("sampleId").description("삭제할 샘플 ID")
                )
            )
        )
    }
}
