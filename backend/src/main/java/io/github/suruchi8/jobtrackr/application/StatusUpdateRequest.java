package io.github.suruchi8.jobtrackr.application;

import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(@NotNull ApplicationStatus status) {

}
