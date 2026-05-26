package com.priyanshu.releasetrack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

    @NotBlank(message = "Task title is required")
    private String title;

    private String description;

    @NotBlank(message = "Task status is required")
    private String status; // TODO, IN_PROGRESS, COMPLETED

    @NotBlank(message = "Task priority is required")
    private String priority; // LOW, MEDIUM, HIGH
}
