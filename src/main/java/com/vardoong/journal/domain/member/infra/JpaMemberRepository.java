package com.vardoong.journal.domain.member.infra;

import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMemberRepository extends JpaRepository<Member, Long>, MemberRepository {
}
