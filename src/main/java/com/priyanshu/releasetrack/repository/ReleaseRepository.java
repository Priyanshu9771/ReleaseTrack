package com.priyanshu.releasetrack.repository;

import com.priyanshu.releasetrack.entity.Release;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReleaseRepository extends JpaRepository<Release, Long> {
    List<Release> findByReleaseNameContainingIgnoreCase(String releaseName);
    long countByStatus(String status);
}
