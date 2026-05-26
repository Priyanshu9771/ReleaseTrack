package com.priyanshu.releasetrack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseRequest {

    @NotBlank(message = "Release name is required")
    private String releaseName;

    @NotBlank(message = "Version is required")
    private String version;

    private String description;

    @NotBlank(message = "Status is required")
    private String status; // PLANNING, ACTIVE, COMPLETED, CANCELLED

    private LocalDate targetDate;
}
