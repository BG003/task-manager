package com.taskmanager.service.impl;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.exception.InvalidTaskOperationException;
import com.taskmanager.exception.TaskNotFoundException;
import com.taskmanager.mapper.TaskMapper;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * ================================================================
 *  TaskServiceImpl — Business Logic Implementation
 * ================================================================
 *
 *  This is where all the rules live:
 *  • What happens when a task is created?
 *  • What are the constraints on completing a task?
 *  • How is filtering applied?
 *
 *  Key annotations:
 *  ─────────────────
 *  @Service          → Marks as a service bean; Spring manages lifecycle.
 *  @Transactional    → Wraps methods in DB transactions automatically.
 *                      readOnly=true on queries = performance optimisation
 *                      (Hibernate skips dirty-checking).
 *  @RequiredArgsConstructor → Lombok generates a constructor for all
 *                             `final` fields — enables constructor injection.
 *  @Slf4j            → Injects a `log` field backed by SLF4J / Logback.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;


    @Override
    @Transactional
    public TaskResponse createTask(CreateTaskRequest request) {
        log.info("Creating new task with title: '{}'", request.getTitle());

        Task task = taskMapper.toEntity(request);
        Task savedTask = taskRepository.save(task);

//        log.info("Task created successfully with id: {}", savedTask.getId());
        return taskMapper.toResponse(savedTask);
    }

    @Override
    @Transactional
    public TaskResponse updateTask(Long id, UpdateTaskRequest request) {
//        log.info("Updating task with id: {}", id);

        Task task = findTaskOrThrow(id);

        // Business rule: cannot update a COMPLETED task
        if (task.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidTaskOperationException(
                "Cannot update a completed task. Task id: " + id);
        }

        taskMapper.updateEntityFromRequest(request, task);
        Task updatedTask = taskRepository.save(task);

        log.info("Task id: {} updated successfully", id);
        return taskMapper.toResponse(updatedTask);
    }

    @Override
    @Transactional
    public void deleteTask(Long id) {
        log.info("Deleting task with id: {}", id);

        // Verify existence before deleting (throws 404 if not found)
        findTaskOrThrow(id);
        taskRepository.deleteById(id);

        log.info("Task id: {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id) {
        log.debug("Fetching task with id: {}", id);
        Task task = findTaskOrThrow(id);
        return taskMapper.toResponse(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {
        log.debug("Fetching all tasks");
        List<Task> tasks = taskRepository.findAll();
        return taskMapper.toResponseList(tasks);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByFilter(TaskStatus status, TaskPriority priority) {
        log.debug("Fetching tasks with filter — status: {}, priority: {}", status, priority);

        List<Task> tasks;

        if (status != null && priority != null) {
            // Both filters provided
            tasks = taskRepository.findByStatusAndPriority(status, priority);
        } else if (status != null) {
            tasks = taskRepository.findByStatus(status);
        } else if (priority != null) {
            tasks = taskRepository.findByPriority(priority);
        } else {
            // No filters → return everything
            tasks = taskRepository.findAll();
        }

        return taskMapper.toResponseList(tasks);
    }

    @Override
    @Transactional
    public TaskResponse markTaskAsCompleted(Long id) {
        log.info("Marking task id: {} as COMPLETED", id);

        Task task = findTaskOrThrow(id);

        // Business rule: already completed tasks cannot be re-completed
        if (task.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidTaskOperationException(
                "Task is already completed. Task id: " + id);
        }

        task.setStatus(TaskStatus.COMPLETED);
        Task savedTask = taskRepository.save(task);

        log.info("Task id: {} marked as COMPLETED", id);
        return taskMapper.toResponse(savedTask);
    }

    @Override
    @Transactional
    public TaskResponse updateTaskPriority(Long id, TaskPriority priority) {
        log.info("Updating priority of task id: {} to {}", id, priority);

        Task task = findTaskOrThrow(id);
        task.setPriority(priority);
        Task savedTask = taskRepository.save(task);

        log.info("Priority of task id: {} updated to {}", id, priority);
        return taskMapper.toResponse(savedTask);
    }

}
