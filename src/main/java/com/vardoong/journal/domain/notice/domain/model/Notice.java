package com.vardoong.journal.domain.notice.domain.model;

import com.vardoong.journal.domain.common.exception.DomainStateException;
import com.vardoong.journal.domain.notice.domain.vo.ExposurePeriod;
import com.vardoong.journal.domain.notice.domain.vo.NoticeTitle;
import com.vardoong.journal.global.entity.BaseAuditEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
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

    @Embedded
    private NoticeTitle title;

    @NotNull
    @Column(name = "content", nullable = false, columnDefinition = "text")
    private String content;

    @NotNull
    @Builder.Default
    @ColumnDefault("0")
    @Column(name = "pinned", nullable = false)
    private boolean pinned = false;

    @Embedded
    private ExposurePeriod exposurePeriod;

    @NotNull
    @Builder.Default
    @ColumnDefault("0")
    @Column(name = "view_count", nullable = false)
    private int viewCount = 0;

    @NotNull
    @Builder.Default
    @ColumnDefault("0")
    @Column(name = "deleted", nullable = false)
    private boolean deleted = false;

    @Builder.Default
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "notice", cascade = CascadeType.ALL)
    private Set<NoticeComment> comments = new HashSet<>();

    @Builder
    public Notice(
            NoticeTitle title,
            String content,
            Boolean pinned,
            ExposurePeriod exposurePeriod
    ) {
        this.title = title;
        this.content = content;
        this.pinned = Boolean.TRUE.equals(pinned);
        this.exposurePeriod = exposurePeriod;
        this.deleted = false;
    }

    public void increaseViewCount() {
        this.viewCount++;
    }

    public void changeTitle(String title) {
        this.title = new NoticeTitle(title); // 검증은 VO 생성자에서
    }

    public void update(
            String title,
            String content,
            Boolean pinned,
            Instant exposureStartAt,
            Instant exposureEndAt
    ) {
        if (title != null) {
            changeTitle(title);
        }

        if (content != null) {
            this.content = content;
        }

        if (pinned != null) {
            this.pinned = pinned;
        }

        if (exposureStartAt != null || exposureEndAt != null) {
            if (this.exposurePeriod == null) {
                this.exposurePeriod = new ExposurePeriod(exposureStartAt, exposureEndAt);
            } else {
                this.exposurePeriod = this.exposurePeriod.change(exposureStartAt, exposureEndAt);
            }
        }
    }

    public void delete() {
        if (this.deleted) {
            throw new DomainStateException("이미 삭제된 공지입니다.");
        }
        this.deleted = true;
    }

    public void restore() {
        if (!this.deleted) {
            throw new DomainStateException("삭제되지 않은 공지는 복구할 수 없습니다.");
        }
        this.deleted = false;
    }

    public void addNoticeComment(NoticeComment comment) {
        this.comments.add(comment);
    }
}