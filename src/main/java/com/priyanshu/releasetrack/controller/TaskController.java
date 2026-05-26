package com.priyanshu.releasetrack.controller;

import com.priyanshu.releasetrack.dto.TaskRequest;
import com.priyanshu.releasetrack.dto.TaskResponse;
import com.priyanshu.releasetrack.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/release/{releaseId}")
    public ResponseEntity<TaskResponse> createTask(@PathVariable Long releaseId, @Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.createTask(releaseId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/release/{releaseId}")
    public ResponseEntity<List<TaskResponse>> getTasksByRelease(@PathVariable Long releaseId) {
        List<TaskResponse> tasks = taskService.getTasksByRelease(releaseId);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long taskId, @RequestParam String status) {
        TaskResponse response = taskService.updateTaskStatus(taskId, status);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.ok("Task deleted successfully with id: " + taskId);
    }
}
