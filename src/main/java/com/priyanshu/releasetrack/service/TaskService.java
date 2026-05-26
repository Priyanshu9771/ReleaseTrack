package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.TaskRequest;
import com.priyanshu.releasetrack.dto.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(Long releaseId, TaskRequest request);
    List<TaskResponse> getTasksByRelease(Long releaseId);
    TaskResponse updateTaskStatus(Long taskId, String status);
    void deleteTask(Long taskId);
}
