package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.TaskRequest;
import com.priyanshu.releasetrack.dto.TaskResponse;
import com.priyanshu.releasetrack.entity.Release;
import com.priyanshu.releasetrack.entity.Task;
import com.priyanshu.releasetrack.exception.ResourceNotFoundException;
import com.priyanshu.releasetrack.repository.ReleaseRepository;
import com.priyanshu.releasetrack.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ReleaseRepository releaseRepository;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository, ReleaseRepository releaseRepository) {
        this.taskRepository = taskRepository;
        this.releaseRepository = releaseRepository;
    }

    @Override
    public TaskResponse createTask(Long releaseId, TaskRequest request) {
        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new ResourceNotFoundException("Release not found with id: " + releaseId));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setRelease(release);

        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }

    @Override
    public List<TaskResponse> getTasksByRelease(Long releaseId) {
        if (!releaseRepository.existsById(releaseId)) {
            throw new ResourceNotFoundException("Release not found with id: " + releaseId);
        }
        return taskRepository.findByReleaseId(releaseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TaskResponse updateTaskStatus(Long taskId, String status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        task.setStatus(status);
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }

    @Override
    public void deleteTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        taskRepository.delete(task);
    }

    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getRelease().getId(),
                task.getRelease().getReleaseName()
        );
    }
}
