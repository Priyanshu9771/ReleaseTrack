package com.priyanshu.releasetrack.repository;

import com.priyanshu.releasetrack.entity.BackupLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BackupLogRepository extends JpaRepository<BackupLog, Long> {
    List<BackupLog> findByReleaseId(Long releaseId);
    long countByStatus(String status);
    List<BackupLog> findTop5ByOrderByBackupDateDesc();
}
