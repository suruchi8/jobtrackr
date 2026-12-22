package io.github.suruchi8.jobtrackr.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    Optional<JobApplication> findByIdAndUserId(Long id, Long userId);
    List<JobApplication> findByUserId(Long userId);
    Page<JobApplication> findByUserId(Long userId, Pageable pageable);
}
