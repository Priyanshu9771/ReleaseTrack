package com.priyanshu.releasetrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "backup_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BackupLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "backup_name")
    private String backupName;

    @Column(nullable = false)
    private String status; // e.g. SUCCESS, FAILED

    @Column(nullable = false, name = "backup_date")
    private LocalDateTime backupDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "release_id", nullable = false)
    @ToString.Exclude
    private Release release;
}
