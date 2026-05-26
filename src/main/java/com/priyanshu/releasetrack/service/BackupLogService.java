package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.BackupLogRequest;
import com.priyanshu.releasetrack.dto.BackupLogResponse;

import java.util.List;

public interface BackupLogService {
    BackupLogResponse createBackupLog(Long releaseId, BackupLogRequest request);
    List<BackupLogResponse> getBackupLogsByRelease(Long releaseId);
}
