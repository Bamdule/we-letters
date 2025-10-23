package io.spring.bam.config

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class JsonConfig {

    @Bean
    fun objectMapper(): ObjectMapper {
        val objectMapper = ObjectMapper()
        // 1. Kotlin Module 등록
        objectMapper.registerKotlinModule()

        // 2. Java 8의 날짜/시간 모듈 등록 ✨
        objectMapper.registerModule(JavaTimeModule())

        // 3. 날짜/시간을 Timestamp(숫자 배열) 대신 ISO-8601 형식의 문자열로 직렬화
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)

        // 4. 알 수 없는 프로퍼티 역직렬화 시 예외 발생 방지
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)

        // 5. null 값은 JSON에 포함하지 않음
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL)

        return objectMapper
    }
}