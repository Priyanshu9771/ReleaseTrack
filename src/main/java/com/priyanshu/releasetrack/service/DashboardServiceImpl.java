package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.BackupLogResponse;
import com.priyanshu.releasetrack.dto.DashboardResponse;
import com.priyanshu.releasetrack.entity.BackupLog;
import com.priyanshu.releasetrack.repository.BackupLogRepository;
import com.priyanshu.releasetrack.repository.ReleaseRepository;
import com.priyanshu.releasetrack.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final ReleaseRepository releaseRepository;
    private final TaskRepository taskRepository;
    private final BackupLogRepository backupLogRepository;

    @Autowired
    public DashboardServiceImpl(ReleaseRepository releaseRepository,
                                TaskRepository taskRepository,
                                BackupLogRepository backupLogRepository) {
        this.releaseRepository = releaseRepository;
        this.taskRepository = taskRepository;
        this.backupLogRepository = backupLogRepository;
    }

    @Override
    public DashboardResponse getDashboardData() {
        long totalReleases = releaseRepository.count();
        long activeReleases = releaseRepository.countByStatus("ACTIVE");
        long completedReleases = releaseRepository.countByStatus("COMPLETED");

        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus("COMPLETED");
        long pendingTasks = totalTasks - completedTasks;

        long successBackupCount = backupLogRepository.countByStatus("SUCCESS");
        long failedBackupCount = backupLogRepository.countByStatus("FAILED");

        List<BackupLogResponse> recentBackups = backupLogRepository.findTop5ByOrderByBackupDateDesc().stream()
                .map(this::mapBackupToResponse)
                .collect(Collectors.toList());

        return new DashboardResponse(
                totalReleases,
                activeReleases,
                completedReleases,
                totalTasks,
                completedTasks,
                pendingTasks,
                successBackupCount,
                failedBackupCount,
                recentBackups
        );
    }

    private BackupLogResponse mapBackupToResponse(BackupLog log) {
        return new BackupLogResponse(
                log.getId(),
                log.getBackupName(),
                log.getStatus(),
                log.getBackupDate(),
                log.getRelease().getId(),
                log.getRelease().getReleaseName()
        );
    }
}
