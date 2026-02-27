package tkoy.practice.springbootpractice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tkoy.practice.springbootpractice.entity.CronJob;


@Repository
public interface CronJobRepository extends JpaRepository<CronJob, Long> {
    Page<CronJob> findAllByOrderByCreatedOnDesc(Pageable pageable);
}