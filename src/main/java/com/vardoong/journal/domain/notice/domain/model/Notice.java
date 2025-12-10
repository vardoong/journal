package com.vardoong.journal.domain.notice.domain.model;

import com.vardoong.journal.domain.notice.api.dto.request.NoticeUpdateRequest;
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
import java.util.function.Consumer;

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


    public void increaseViewCount() {
        this.viewCount++;
    }

    public void changeTitle(String title) {
        this.title = title;
    }

    public void update(NoticeUpdateRequest request) {
        applyIfHasText(request.title(), this::changeTitle);

        if (request.content() != null) {
            this.content = request.content();
        }

        if (request.isPinned() != null) {
            this.isPinned = request.isPinned();
        }

        if (request.exposureStartAt() != null) {
            this.exposureStartAt = request.exposureStartAt();
        }

        if (request.exposureEndAt() != null) {
            this.exposureEndAt = request.exposureEndAt();
        }
    }

    public void delete() {
        this.isDeleted = true;
    }

    private void applyIfHasText(String value, Consumer<String> setter) {
        if (value != null && !value.isBlank()) {
            setter.accept(value);
        }
    }
}