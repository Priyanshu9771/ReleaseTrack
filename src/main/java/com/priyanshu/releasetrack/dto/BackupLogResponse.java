package com.priyanshu.releasetrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BackupLogResponse {
    private Long id;
    private String backupName;
    private String status;
    private LocalDateTime backupDate;
    private Long releaseId;
    private String releaseName;
}
