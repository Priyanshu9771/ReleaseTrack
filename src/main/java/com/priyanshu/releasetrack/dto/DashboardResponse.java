package com.priyanshu.releasetrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {
    private long totalReleases;
    private long activeReleases;
    private long completedReleases;
    private long totalTasks;
    private long completedTasks;
    private long pendingTasks;
    private long successBackupCount;
    private long failedBackupCount;
    private List<BackupLogResponse> recentBackups;
}
