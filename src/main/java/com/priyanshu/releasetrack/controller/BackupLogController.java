package com.priyanshu.releasetrack.controller;

import com.priyanshu.releasetrack.dto.BackupLogRequest;
import com.priyanshu.releasetrack.dto.BackupLogResponse;
import com.priyanshu.releasetrack.service.BackupLogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/backups")
@CrossOrigin(origins = "*")
public class BackupLogController {

    private final BackupLogService backupLogService;

    @Autowired
    public BackupLogController(BackupLogService backupLogService) {
        this.backupLogService = backupLogService;
    }

    @PostMapping("/release/{releaseId}")
    public ResponseEntity<BackupLogResponse> createBackupLog(@PathVariable Long releaseId, @Valid @RequestBody BackupLogRequest request) {
        BackupLogResponse response = backupLogService.createBackupLog(releaseId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/release/{releaseId}")
    public ResponseEntity<List<BackupLogResponse>> getBackupLogsByRelease(@PathVariable Long releaseId) {
        List<BackupLogResponse> logs = backupLogService.getBackupLogsByRelease(releaseId);
        return ResponseEntity.ok(logs);
    }
}
