package com.priyanshu.releasetrack.repository;

import com.priyanshu.releasetrack.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByReleaseId(Long releaseId);
    long countByStatus(String status);
}
