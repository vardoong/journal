package com.vardoong.journal.domain.member.infra;

import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@SuppressWarnings("unused")
public interface MemberJpaRepository extends JpaRepository<Member, Long>, MemberRepository {
    // Member.roles 를 같이 조회
    @Override
    @EntityGraph(attributePaths = "roles")
    Page<Member> findAllBy(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = "roles")
    Page<Member> findAllByEmail_ValueContainingOrNameContainingOrNicknameContaining(
            Pageable pageable,
            String email,
            String name,
            String nickname
    );
}
