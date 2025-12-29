package com.vardoong.journal.global.security;

import com.vardoong.journal.domain.member.domain.model.Member;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public record MemberPrincipal(
        Long memberId,
        String email,
        Collection<? extends GrantedAuthority> authorities
) {
    public static MemberPrincipal from(Member member, Collection<? extends GrantedAuthority> authorities) {
        return new MemberPrincipal(
                member.getId(),
                member.getEmail().getValue(),
                authorities
        );
    }
}