package io.spring.bam.adapter.outbound.persistence.user

import io.spring.bam.adapter.outbound.persistence.common.BaseEntity
import jakarta.persistence.*

@Table(name = "users")
@Entity
data class UserEntity constructor(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    val id: Long?,
    @Column(name = "email", unique = true, nullable = false)
    var email: String,
    @Column(name = "password", nullable = false)
    var password: String,
    @Column(name = "name", nullable = false)
    val name: String
) : BaseEntity()