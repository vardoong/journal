package com.vardoong.journal.domain.member.domain.model;

import com.vardoong.journal.domain.member.domain.exception.MemberNotFoundException;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.domain.member.domain.vo.MobileNo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface MemberRepository {
    boolean existsByEmail(Email email);

    Optional<Member> findByEmail(Email email);

    boolean existsByMobileNo(MobileNo mobileNo);

    Optional<Member> findById(Long id);

    // roles까지 한 번에 가져오는 버전
    Page<Member> findAllBy(Pageable pageable);

    @SuppressWarnings("java:S100")
    Page<Member> findAllByEmail_ValueContainingOrNameContainingOrNicknameContaining(
            Pageable pageable,
            String email,
            String name,
            String nickname
    );

    default Page<Member> findAllByEmailOrNameOrNickname(
            Pageable pageable,
            String email,
            String name,
            String nickname
    ) {
        return findAllByEmail_ValueContainingOrNameContainingOrNicknameContaining(
                pageable,
                email,
                name,
                nickname
        );
    }

    Member save(Member member);

    default Member findOrThrow(Long id) {
        return findById(id).orElseThrow(() -> new MemberNotFoundException(id));
    }
}