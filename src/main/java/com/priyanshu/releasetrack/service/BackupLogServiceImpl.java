package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.BackupLogRequest;
import com.priyanshu.releasetrack.dto.BackupLogResponse;
import com.priyanshu.releasetrack.entity.BackupLog;
import com.priyanshu.releasetrack.entity.Release;
import com.priyanshu.releasetrack.exception.ResourceNotFoundException;
import com.priyanshu.releasetrack.repository.BackupLogRepository;
import com.priyanshu.releasetrack.repository.ReleaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BackupLogServiceImpl implements BackupLogService {

    private final BackupLogRepository backupLogRepository;
    private final ReleaseRepository releaseRepository;

    @Autowired
    public BackupLogServiceImpl(BackupLogRepository backupLogRepository, ReleaseRepository releaseRepository) {
        this.backupLogRepository = backupLogRepository;
        this.releaseRepository = releaseRepository;
    }

    @Override
    public BackupLogResponse createBackupLog(Long releaseId, BackupLogRequest request) {
        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Release not found with id: " + releaseId));

        BackupLog log = new BackupLog();
        log.setBackupName(request.getBackupName());
        log.setStatus(request.getStatus());
        log.setBackupDate(LocalDateTime.now());
        log.setRelease(release);

        BackupLog savedLog = backupLogRepository.save(log);
        return mapToResponse(savedLog);
    }

    @Override
    public List<BackupLogResponse> getBackupLogsByRelease(Long releaseId) {
        if (!releaseRepository.existsById(releaseId)) {
            throw new ResourceNotFoundException("Release not found with id: " + releaseId);
        }
        return backupLogRepository.findByReleaseId(releaseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private BackupLogResponse mapToResponse(BackupLog log) {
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
