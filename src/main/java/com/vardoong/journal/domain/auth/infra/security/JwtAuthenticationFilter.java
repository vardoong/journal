package com.vardoong.journal.domain.auth.infra.security;

import com.vardoong.journal.domain.auth.infra.jwt.JwtAuthException;
import com.vardoong.journal.domain.auth.infra.jwt.JwtProvider;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import com.vardoong.journal.global.response.ResponseCode;
import com.vardoong.journal.global.security.MemberPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final MemberRepository memberRepository;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        String token = jwtProvider.resolveToken(request);

        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!jwtProvider.validateToken(token)) {
            throw new JwtAuthException(ResponseCode.INVALID_TOKEN);
        }

        Long memberId = jwtProvider.getMemberId(token);

        // 권한 기반 인증 처리
        List<String> roles = jwtProvider.getRoles(token);
        List<GrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new JwtAuthException(ResponseCode.INVALID_TOKEN));

        // principal 을 MemberPrincipal 로 생성
        MemberPrincipal memberPrincipal = MemberPrincipal.from(member, authorities);

        Authentication auth = new UsernamePasswordAuthenticationToken(
                memberPrincipal, // principal
                null, // credentials (JWT 쓰니까 null)
                authorities
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        filterChain.doFilter(request, response);
    }
}