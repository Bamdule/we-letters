package io.spring.bam.adapter.inbound.web.controller.config

import com.epages.restdocs.apispec.MockMvcRestDocumentationWrapper
import com.fasterxml.jackson.databind.ObjectMapper
import io.spring.bam.adapter.inbound.config.security.CustomUserDetails
import io.spring.bam.adapter.inbound.config.security.SecurityConfig
import io.spring.bam.adapter.outbound.security.JwtTokenProvider
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs
import org.springframework.context.annotation.Import
import org.springframework.http.HttpMethod
import org.springframework.http.MediaType
import org.springframework.restdocs.headers.HeaderDocumentation.headerWithName
import org.springframework.restdocs.headers.HeaderDocumentation.requestHeaders
import org.springframework.restdocs.operation.preprocess.Preprocessors
import org.springframework.restdocs.payload.FieldDescriptor
import org.springframework.restdocs.payload.PayloadDocumentation
import org.springframework.restdocs.request.ParameterDescriptor
import org.springframework.restdocs.request.RequestDocumentation
import org.springframework.restdocs.snippet.Snippet
import org.springframework.security.test.context.support.WithMockUser
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.ResultMatcher
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.util.LinkedMultiValueMap
import org.springframework.util.MultiValueMap

@WithMockUser
@Import(SecurityConfig::class)
@ActiveProfiles("test")
@AutoConfigureRestDocs(outputDir = "build/generated-snippets")
abstract class RestDocsTestSupport() {

    @Autowired
    protected lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var jwtTokenProvider: JwtTokenProvider


    @Autowired
    protected lateinit var objectMapper: ObjectMapper

    private fun performApiTest(method: HttpMethod, payload: PerformPayload) {
        val mockUser = CustomUserDetails(
            userId = 1L,
            role = "USER"
        )
        val requestBuilder = MockMvcRequestBuilders.request(method, payload.path, *payload.pathVariables.toTypedArray())
            .with(user(mockUser))
            .header(
                "Authorization",
                "Bearer TOKEN_DATA"
            )
            .params(payload.queryParams)

        if (method in listOf(HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH)) {
            requestBuilder.content(objectMapper.writeValueAsBytes(payload.requestBody ?: "{}"))
                .contentType(MediaType.APPLICATION_JSON)
        } else {
            requestBuilder.contentType(MediaType.TEXT_HTML)
        }

        mockMvc.perform(requestBuilder)
            .andExpectAll(*payload.matchers.toTypedArray())
            .andDo {
                val snippets = mutableListOf<Snippet>(
                    requestHeaders(headerWithName("Authorization").description("Access Token"))
                )

                if (payload.parameterDescriptors.isNotEmpty()) {
                    snippets.add(RequestDocumentation.queryParameters(payload.parameterDescriptors))
                }
                if (payload.pathParameterDescriptors.isNotEmpty()) {
                    snippets.add(RequestDocumentation.pathParameters(payload.pathParameterDescriptors))
                }

                if (payload.requestFields.isNotEmpty()) {
                    snippets.add(PayloadDocumentation.requestFields(payload.requestFields))
                }

                if (payload.responseFields.isNotEmpty()) {
                    snippets.add(PayloadDocumentation.responseFields(payload.responseFields))
                }

                MockMvcRestDocumentationWrapper.document(
                    identifier = payload.documentId,
                    MockMvcRestDocumentationWrapper.resourceDetails().summary(payload.summary)
                        .description(payload.description),
                    responsePreprocessor = Preprocessors.preprocessResponse(Preprocessors.prettyPrint()),
                    snippets = snippets.toTypedArray()
                ).handle(it)
            }
    }

    protected fun getPerform(payload: PerformPayload) = performApiTest(HttpMethod.GET, payload)
    protected fun postPerform(payload: PerformPayload) = performApiTest(HttpMethod.POST, payload)
    protected fun putPerform(payload: PerformPayload) = performApiTest(HttpMethod.PUT, payload)
    protected fun patchPerform(payload: PerformPayload) = performApiTest(HttpMethod.PATCH, payload)
    protected fun deletePerform(payload: PerformPayload) = performApiTest(HttpMethod.DELETE, payload)

    data class PerformPayload(
        val path: String,
        val pathVariables: List<Any> = emptyList(),
        val queryParams: MultiValueMap<String, String> = LinkedMultiValueMap(),
        val requestBody: Any? = null,
        val matchers: List<ResultMatcher> = emptyList(),
        val documentId: String,
        val pathParameterDescriptors: List<ParameterDescriptor> = emptyList(),
        val parameterDescriptors: List<ParameterDescriptor> = emptyList(),
        val requestFields: List<FieldDescriptor> = emptyList(),
        val responseFields: List<FieldDescriptor> = emptyList(),

        val summary: String, // API 요약 (한 줄 설명)
        val description: String = "", // API 상세 설명 (생략 가능)
    )
}