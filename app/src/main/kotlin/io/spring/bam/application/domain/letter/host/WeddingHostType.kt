package io.spring.bam.application.domain.letter.host

enum class WeddingHostType(val value: String) {
    GROOM("신랑"),
    BRIDE("신부"),
    GROOM_MATHER("신랑측 어머니"),
    GROOM_FATHER("신랑측 아버지"),
    BRIDE_MATHER("신부측 어머니"),
    BRIDE_FATHER("신부측 아버지"),
}