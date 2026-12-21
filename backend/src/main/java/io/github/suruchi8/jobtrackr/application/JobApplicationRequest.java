package io.github.suruchi8.jobtrackr.application;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record JobApplicationRequest(
   @NotBlank @Size(max = 150) String company,
   @NotBlank @Size(max = 150) String position,
   @Size(max = 150) String location,
   @Size(max = 500) String jobUrl,
   @Size(max = 100) String salaryRange,
   @NotNull ApplicationStatus status,
   @PastOrPresent LocalDate appliedDate,
   @Size(max = 5000) String notes
)
{

}
