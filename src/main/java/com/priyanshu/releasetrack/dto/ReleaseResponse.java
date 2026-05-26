package com.priyanshu.releasetrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseResponse {
    private Long id;
    private String releaseName;
    private String version;
    private String description;
    private String status;
    private LocalDate createdDate;
    private LocalDate targetDate;
}
