package com.vardoong.journal.domain.auth.application.service;

import com.vardoong.journal.domain.auth.api.dto.request.LoginRequest;
import com.vardoong.journal.domain.auth.api.dto.request.SignupRequest;
import com.vardoong.journal.domain.auth.infra.jwt.JwtProvider;
import com.vardoong.journal.domain.common.exception.DomainDuplicateException;
import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import com.vardoong.journal.domain.member.domain.model.Role;
import com.vardoong.journal.domain.member.domain.vo.Address;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.domain.member.domain.vo.MobileNo;
import com.vardoong.journal.global.exception.CommonException;
import com.vardoong.journal.global.response.ResponseCode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtProvider jwtProvider;
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 회원가입
     */
    @Transactional
    public String signup(SignupRequest request) {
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
        List<String> roles = savedMember.getRoles().stream()
                .map(role -> role.getId().getRole().name())
                .toList();

        return jwtProvider.generateToken(savedMember.getId(), roles);
    }

    /**
     * 로그인
     */
    @Transactional(readOnly = true)
    public String login(LoginRequest request) {
        // 1. 아이디로 회원 조회
        Member member = memberRepository.findByEmail(new Email(request.email()))
                .orElseThrow(() -> new DomainNotFoundException("회원"));

        // 2. 비밀번호 일치 여부 확인
        if (!passwordEncoder.matches(request.password(), member.getPassword())) {
            throw new CommonException(ResponseCode.PASSWORD_MISMATCH);
        }

        // 3. 토큰 발급
        List<String> roles = member.getRoles().stream()
                .map(role -> role.getId().getRole().name())
                .toList();
        return jwtProvider.generateToken(member.getId(), roles);
    }
}
