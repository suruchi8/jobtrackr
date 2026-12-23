package io.github.suruchi8.jobtrackr.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long>,
        JpaSpecificationExecutor<JobApplication> {
    Optional<JobApplication> findByIdAndUserId(Long id, Long userId);
    List<JobApplication> findByUserId(Long userId);
    Page<JobApplication> findByUserId(Long userId, Pageable pageable);

    @Query("""
        select a.status as status, count(a) as count
        from JobApplication a
        where a.user.id = :userId
        group by a.status
        """)
    List<StatusCount> countByStatus(Long userId);

    interface StatusCount {
        ApplicationStatus getStatus();
        long getCount();
    }
}
