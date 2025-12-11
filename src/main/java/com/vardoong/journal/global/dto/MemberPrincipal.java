package com.vardoong.journal.global.dto;

import com.vardoong.journal.domain.member.domain.model.Member;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@NullMarked
public class MemberPrincipal implements UserDetails {

    @Getter
    private final Long memberId;
    private final String email;
    private final String password;
    private final Collection<? extends GrantedAuthority> authorities;

    public MemberPrincipal(
            Long memberId,
            String email,
            String password,
            Collection<? extends GrantedAuthority> authorities
    ) {
        this.memberId = memberId;
        this.email = email;
        this.password = password;
        this.authorities = authorities;
    }

    public static MemberPrincipal from(Member member, Collection<? extends GrantedAuthority> authorities) {
        return new MemberPrincipal(
                member.getId(),
                member.getEmail().value(),
                member.getPassword(),
                authorities
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    // username 은 보통 email 사용
    @Override
    public String getUsername() {
        return email;
    }
}