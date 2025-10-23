package io.spring.bam.application.service.cafe

import io.spring.bam.application.domain.cafe.Cafe
import io.spring.bam.application.dto.cafe.CreateCafeCommand
import io.spring.bam.application.port.inbound.cafe.CreateCafeUseCase
import io.spring.bam.application.port.outbound.cafe.CafeCommandPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CreateCafeService(
    private val cafeCommandPort: CafeCommandPort
) : CreateCafeUseCase {

    @Transactional
    override fun create(createCafeCommand: CreateCafeCommand): Long {
        val cafe = Cafe(
//            profile = CafeProfile(
//                name = createCafeCommand.name,
//                contact = createCafeCommand.contact,
//                mainImageUrl = createCafeCommand.mainImageUrl,
//            )
        )

        val createdCafe = cafeCommandPort.create(cafe)
        return 1L
//        return createdCafe.id!!
    }
}