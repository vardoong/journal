package com.vardoong.journal.domain.member.domain.model;

import com.vardoong.journal.global.entity.BaseAuditEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "member_role")
public class MemberRole extends BaseAuditEntity {

    @EmbeddedId
    private MemberRoleId id;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    @MapsId("memberId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", insertable = false, updatable = false)
    private Member member;
}