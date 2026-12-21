package io.github.suruchi8.jobtrackr.application;

import java.time.Instant;
import java.time.LocalDate;

public record JobApplicationResponse(
     Long id,
     String company,
     String position,
     String location,
     String jobUrl,
     String salaryRange,
     ApplicationStatus status,
     LocalDate appliedDate,
     String notes,
     Instant createdAt,
     Instant updatedAt
) {
     static JobApplicationResponse from(JobApplication a){
        return new JobApplicationResponse(
                a.getId(),
                a.getCompany(),
                a.getPosition(),
                a.getLocation(),
                a.getJobUrl(),
                a.getSalaryRange(),
                a.getStatus(),
                a.getAppliedDate(),
                a.getNotes(),
                a.getCreatedAt(),
                a.getUpdatedAt()
        );
    }
}
