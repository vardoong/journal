package com.vardoong.journal.domain.auth.infra.security;

import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import com.vardoong.journal.domain.member.domain.model.MemberStatus;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.global.exception.CommonException;
import com.vardoong.journal.global.response.ResponseCode;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@NullMarked
public class LoginUserDetailsService implements UserDetailsService {

    private final MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {
        Member member = memberRepository.findByEmail(new Email(email))
                .orElseThrow(() -> new CommonException(ResponseCode.USER_NOT_FOUND));

        if (member.getStatus() == MemberStatus.WITHDRAWN) {
            throw new WithdrawnAccountException();
        }

        var authorities = member.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority("ROLE_" + r.getId().getRole().name()))
                .toList();

        return new LoginUserDetails(
                member.getId(),
                member.getEmail().getValue(),
                member.getPassword(),
                member.getStatus(),
                member.isLocked(),
                authorities
        );
    }
}