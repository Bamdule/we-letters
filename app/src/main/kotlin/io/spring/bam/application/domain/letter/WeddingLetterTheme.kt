package io.spring.bam.application.domain.letter

import io.spring.bam.application.domain.common.ColorType
import io.spring.bam.application.domain.common.FontType
import io.spring.bam.application.domain.common.PaperPattern

class WeddingLetterTheme(
    val fontType: FontType,
    val paperColor: ColorType,
    val paperPattern: PaperPattern,
    val accentColor: ColorType
) {
}