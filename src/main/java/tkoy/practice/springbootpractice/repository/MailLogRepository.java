package tkoy.practice.springbootpractice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tkoy.practice.springbootpractice.dto.UserStatsDto;
import tkoy.practice.springbootpractice.entity.MailLog;

@Repository
public interface MailLogRepository extends JpaRepository<MailLog, Long> {

    @Query("""
    SELECT new tkoy.practice.springbootpractice.dto.UserStatsDto(
        user.username,
        user.email,
        SUM(CASE WHEN log.type = 'REST' THEN 1 ELSE 0 END),
        SUM(CASE WHEN log.type = 'CRON' THEN 1 ELSE 0 END),
        MIN(log.createdOn),
        MAX(log.createdOn)
    )
    FROM MailLog log
    JOIN log.user user
    GROUP BY user.id, user.username, user.email
    ORDER BY COUNT(log.id) DESC
    """)
    Page<UserStatsDto> findUserStats(Pageable pageable);
}