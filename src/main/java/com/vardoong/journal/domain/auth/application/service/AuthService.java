package com.vardoong.journal.domain.auth.application.service;

import com.vardoong.journal.domain.auth.api.dto.request.LoginRequest;
import com.vardoong.journal.domain.auth.api.dto.request.SignupRequest;
import com.vardoong.journal.domain.auth.api.dto.response.TokenResponse;
import com.vardoong.journal.domain.auth.infra.RedisRefreshTokenRepository;
import com.vardoong.journal.domain.auth.infra.RefreshTokenRepository;
import com.vardoong.journal.domain.auth.infra.jwt.JwtAuthException;
import com.vardoong.journal.domain.auth.infra.jwt.JwtProvider;
import com.vardoong.journal.domain.auth.infra.security.LoginUserDetails;
import com.vardoong.journal.domain.common.exception.DomainDuplicateException;
import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import com.vardoong.journal.domain.member.domain.model.MemberStatus;
import com.vardoong.journal.domain.member.domain.model.Role;
import com.vardoong.journal.domain.member.domain.vo.Address;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.domain.member.domain.vo.MobileNo;
import com.vardoong.journal.global.response.ResponseCode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtProvider jwtProvider;
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenRepository refreshTokenRepository;
    private final RedisRefreshTokenRepository redisRefreshTokenRepository;
    private final AuthenticationManager authenticationManager;

    /**
     * 회원가입
     */
    @Transactional
    public TokenResponse signup(SignupRequest request) {
        //  1. 중복체크
        //  1-1. 아이디(이메일) 중복 체크
        if (memberRepository.existsByEmail(new Email(request.email()))) {
            throw new DomainDuplicateException("이메일");
        }

        // 1-2. 폰번호 중복 체크
        if (memberRepository.existsByMobileNo(new MobileNo(request.mobileNo()))) {
            throw new DomainDuplicateException("핸드폰 번호");
        }

        // 2. 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(request.password());

        // 3. Member 도메인 생성
        Member member = Member.builder()
                .email(new Email(request.email()))
                .password(encodedPassword)
                .name(request.name())
                .mobileNo(new MobileNo(request.mobileNo()))
                .nickname(request.nickname())
                .status(MemberStatus.ACTIVE)
                .locked(false)
                .address(new Address(
                        request.roadNameAddr(),
                        request.dtlAddr(),
                        request.postcode()
                ))
                .build();

        // 4. 기본 권한 부여
        member.addRole(Role.USER);

        // 5. 저장
        Member savedMember = memberRepository.save(member);

        // 6. 토큰 생성
        return getTokenResponse(savedMember);
    }

    /**
     * 로그인
     */
    public TokenResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        LoginUserDetails loginUserDetails = (LoginUserDetails)
                Objects.requireNonNull(authentication.getPrincipal(), "principal is null");

        Member member = memberRepository.findById(loginUserDetails.getMemberId())
                .orElseThrow(() -> new DomainNotFoundException("회원"));

        return getTokenResponse(member);
    }

    private TokenResponse getTokenResponse(Member member) {

        String accessToken = jwtProvider.createAccessToken(member.getId(), member.getRoleNames());
        String refreshToken = jwtProvider.createRefreshToken(member.getId());

        redisRefreshTokenRepository.save(
                member.getId(),
                refreshToken,
                jwtProvider.getRefreshTokenTtl()
        );
        return new TokenResponse(accessToken, refreshToken);
    }

    public TokenResponse refresh(String refreshToken) {

        if (!jwtProvider.validateToken(refreshToken)) {
            throw new JwtAuthException(ResponseCode.INVALID_TOKEN);
        }

        Long memberId = jwtProvider.getMemberId(refreshToken);

        String savedToken = refreshTokenRepository.find(memberId)
                .orElseThrow(() -> new JwtAuthException(ResponseCode.INVALID_TOKEN));

        if (!savedToken.equals(refreshToken)) {
            throw new JwtAuthException(ResponseCode.INVALID_TOKEN);
        }

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new JwtAuthException(ResponseCode.INVALID_TOKEN));

        String newAccessToken = jwtProvider.createAccessToken(member.getId(), member.getRoleNames());

        return new TokenResponse(newAccessToken, refreshToken);
    }

    public void logout(Long memberId) {
        refreshTokenRepository.delete(memberId);
    }
}
