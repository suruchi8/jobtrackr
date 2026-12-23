package io.github.suruchi8.jobtrackr.stats;

import io.github.suruchi8.jobtrackr.application.ApplicationStatus;

import java.util.Map;

public record StatsResponse(
        long total,
        double responseRate,
        double interviewRate,
        Map<ApplicationStatus, Long> byStatus) {
}
