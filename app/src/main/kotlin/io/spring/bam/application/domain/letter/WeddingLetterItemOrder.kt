package io.spring.bam.application.domain.letter

class WeddingLetterItemOrder(
    val id: Long? = null,
    val itemType: WeddingLetterItemType,
    val order: Int,
) {
}