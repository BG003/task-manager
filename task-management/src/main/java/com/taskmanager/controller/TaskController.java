package com.taskmanager.controller;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.ApiResponse;
import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Slf4j
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(
            @Valid @RequestBody CreateTaskRequest request) {

        log.info("POST /tasks — creating task: '{}'", request.getTitle());
        TaskResponse created = taskService.createTask(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Task created successfully", created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getAllTasks(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority) {

        // log.debug("GET /tasks — filters: status={}, priority={}", status, priority);

        List<TaskResponse> tasks;
        if (status != null || priority != null) {
            tasks = taskService.getTasksByFilter(status, priority);
        } else {
            tasks = taskService.getAllTasks();
        }

        return ResponseEntity.ok(
                ApiResponse.success("Tasks retrieved successfully", tasks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(@PathVariable Long id) {
        log.debug("GET /tasks/{}", id);
        TaskResponse task = taskService.getTaskById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task retrieved successfully", task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request) {

        log.info("PUT /tasks/{}", id);
        TaskResponse updated = taskService.updateTask(id, request);
        return ResponseEntity.ok(
                ApiResponse.success("Task updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id) {
//        log.info("DELETE /tasks/{}", id);
        taskService.deleteTask(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(ApiResponse.success("Task deleted successfully"));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<TaskResponse>> markAsCompleted(
            @PathVariable Long id) {

//        log.info("PATCH /tasks/{}/complete", id);
        TaskResponse completed = taskService.markTaskAsCompleted(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task marked as completed", completed));
    }

    @PatchMapping("/{id}/priority")
    public ResponseEntity<ApiResponse<TaskResponse>> updatePriority(
            @PathVariable Long id,
            @RequestParam TaskPriority priority) {

//        log.info("PATCH /tasks/{}/priority?priority={}", id, priority);
        TaskResponse updated = taskService.updateTaskPriority(id, priority);
        return ResponseEntity.ok(
                ApiResponse.success("Task priority updated successfully", updated));
    }
}
