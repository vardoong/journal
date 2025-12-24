package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface JpaNoticeRepository extends JpaRepository<Notice, Long> {

    Page<Notice> findAllByTitle_ValueContaining(Pageable pageable, String title);

    @Query("""
            select n
            from Notice n
            where n.deleted = false
              and n.exposurePeriod.start <= :now
              and (n.exposurePeriod.end is null or n.exposurePeriod.end >= :now)
            """)
    List<Notice> findVisible(@Param("now") Instant now);

    @Query(
            value = """
                    select n
                    from Notice n
                    where n.deleted = false
                      and n.exposurePeriod.start <= :now
                      and (n.exposurePeriod.end is null or n.exposurePeriod.end >= :now)
                    """,
            countQuery = """
                    select count(n)
                    from Notice n
                    where n.deleted = false
                      and n.exposurePeriod.start <= :now
                      and (n.exposurePeriod.end is null or n.exposurePeriod.end >= :now)
                    """
    )
    Page<Notice> findVisible(@Param("now") Instant now, Pageable pageable);
}
