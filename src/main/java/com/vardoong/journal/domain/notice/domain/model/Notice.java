package com.vardoong.journal.domain.notice.domain.model;

import com.vardoong.journal.domain.common.exception.DomainStateException;
import com.vardoong.journal.global.entity.BaseAuditEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "notice")
public class Notice extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Size(min = 3, max = 100)
    @NotNull
    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @NotNull
    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "is_pinned", nullable = false)
    private boolean isPinned = false;

    @NotNull
    @Column(name = "exposure_start_at", nullable = false)
    private Instant exposureStartAt;

    @Column(name = "exposure_end_at")
    private Instant exposureEndAt;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "view_count", nullable = false)
    private int viewCount = 0;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted = false;

    @Builder.Default
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "notice", cascade = CascadeType.ALL)
    private Set<NoticeComment> comments = new HashSet<>();

    public void increaseViewCount() {
        this.viewCount++;
    }

    public void changeTitle(String title) {
        this.title = title;
    }

    public void update(
            String title,
            String content,
            Boolean isPinned,
            Instant exposureStartAt,
            Instant exposureEndAt
    ) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }

        if (content != null) {
            this.content = content;
        }

        if (isPinned != null) {
            this.isPinned = isPinned;
        }

        if (exposureStartAt != null) {
            this.exposureStartAt = exposureStartAt;
        }

        if (exposureEndAt != null) {
            this.exposureEndAt = exposureEndAt;
        }
    }

    public void delete() {
        if (this.isDeleted) {
            throw new DomainStateException("이미 삭제된 공지입니다.");
        }
        this.isDeleted = true;
    }

    public void restore() {
        if (!this.isDeleted) {
            throw new DomainStateException("삭제되지 않은 공지는 복구할 수 없습니다.");
        }
        this.isDeleted = false;
    }

    public void addNoticeComment(NoticeComment comment) {
        this.comments.add(comment);
    }
}