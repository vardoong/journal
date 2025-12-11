package com.vardoong.journal.domain.notice.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.vardoong.journal.domain.common.exception.DomainStateException;
import com.vardoong.journal.global.entity.BaseAuditEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "notice_comment")
public class NoticeComment extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "notice_id", nullable = false)
    private Notice notice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnore
    private NoticeComment parent;

    @Builder.Default
    @OneToMany(mappedBy = "parent")
    private List<NoticeComment> children = new ArrayList<>();

    @NotNull
    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;

    @NotNull
    @Builder.Default
    @ColumnDefault("0")
    @Column(name = "deleted", nullable = false)
    private boolean deleted = false;


    public void update(
            String content
    ) {
        this.content = content;
    }

    public void delete() {
        if (this.deleted) {
            throw new DomainStateException("이미 삭제된 댓글입니다.");
        }
        this.deleted = true;
    }
}