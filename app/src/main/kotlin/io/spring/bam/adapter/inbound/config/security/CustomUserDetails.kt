package io.spring.bam.adapter.inbound.config.security

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

data class CustomUserDetails(
    val userId: Long = 0,
    val role: String = ""
) : UserDetails {

    // 사용자의 권한 목록을 반환합니다. (예: "ROLE_USER", "ROLE_ADMIN")
    override fun getAuthorities(): Collection<GrantedAuthority> {
        return listOf(SimpleGrantedAuthority("ROLE_${role}"))
    }

    // 사용자의 비밀번호를 반환합니다. JWT 인증에서는 사용되지 않으므로 빈 문자열이나 null을 반환합니다.
    override fun getPassword(): String = ""

    // 사용자를 식별할 수 있는 고유한 값을 반환합니다. (Primary Key인 ID 사용)
    override fun getUsername(): String = userId.toString()

    //  계정이 만료되지 않았는지를 반환합니다. (true: 만료되지 않음)
    override fun isAccountNonExpired(): Boolean = true

    // 계정이 잠겨있지 않은지를 반환합니다. (true: 잠기지 않음)
    override fun isAccountNonLocked(): Boolean = true

    //  자격 증명(비밀번호)이 만료되지 않았는지를 반환합니다. (true: 만료되지 않음)
    override fun isCredentialsNonExpired(): Boolean = true

    // 계정이 활성화 상태인지를 반환합니다. (true: 활성화됨)
    override fun isEnabled(): Boolean = true
}