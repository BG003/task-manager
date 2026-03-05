package com.taskmanager.service;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;

import java.util.List;

public interface TaskService {

    /** Create a brand-new task from the given request. Returns the saved task. */

    TaskResponse createTask(CreateTaskRequest request);

    /** Update an existing task (partial update — null fields are ignored). */

    TaskResponse updateTask(Long id, UpdateTaskRequest request);

    /** Permanently remove a task by ID. */

    void deleteTask(Long id);

    /** Retrieve a single task by ID, or throw TaskNotFoundException. */

    TaskResponse getTaskById(Long id);

    /** Retrieve all tasks, ordered by creation date descending. */

    List<TaskResponse> getAllTasks();

    List<TaskResponse> getTasksByFilter(TaskStatus status, TaskPriority priority);

    /** Set a task's status to COMPLETED. */

    TaskResponse markTaskAsCompleted(Long id);

    /** Change the priority of a task. */

    TaskResponse updateTaskPriority(Long id, TaskPriority priority);
}
