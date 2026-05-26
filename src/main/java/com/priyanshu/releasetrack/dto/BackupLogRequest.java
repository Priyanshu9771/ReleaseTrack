package com.priyanshu.releasetrack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BackupLogRequest {

    @NotBlank(message = "Backup name is required")
    private String backupName;

    @NotBlank(message = "Backup status is required")
    private String status; // SUCCESS, FAILED
}
