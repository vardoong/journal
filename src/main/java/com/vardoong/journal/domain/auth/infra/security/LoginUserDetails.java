package com.vardoong.journal.domain.auth.infra.security;

import com.vardoong.journal.domain.member.domain.model.MemberStatus;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Getter
@NullMarked
public class LoginUserDetails implements UserDetails {

    private final Long memberId;
    private final String email;
    private final String password;
    private final MemberStatus status;
    private final boolean locked;
    private final Collection<? extends GrantedAuthority> authorities;

    public LoginUserDetails(
            Long memberId,
            String email,
            String password,
            MemberStatus status,
            boolean locked,
            Collection<? extends GrantedAuthority> authorities
    ) {
        this.memberId = memberId;
        this.email = email;
        this.password = password;
        this.status = status;
        this.locked = locked;
        this.authorities = authorities;
    }

    @Override
    public String getUsername() {return email;}

    @Override
    public String getPassword() {return password;}

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !locked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return status == MemberStatus.ACTIVE;
    }
}