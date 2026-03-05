package com.taskmanager.mapper;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ================================================================
 *  TaskMapper — Manual Entity ↔ DTO Mapper
 * ================================================================
 *
 *  Converts between Task (entity) and TaskRequest/TaskResponse (DTOs).
 *
 *  Why manual mapping instead of MapStruct auto-generation?
 *  ─────────────────────────────────────────────────────────
 *  This file shows the explicit conversion logic so you can see
 *  exactly what data flows where. In a real large project you would
 *  use MapStruct annotations and let the compiler generate this
 *  boilerplate — but for learning, explicit is better.
 *
 *  @Component → Spring manages this as a bean; inject via constructor.
 */
@Component
public class TaskMapper {

    public Task toEntity(CreateTaskRequest request) {
        return Task.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription())
                .priority(request.getPriority() != null
                        ? request.getPriority()
                        : TaskPriority.MEDIUM)           // sensible default
                .dueDate(request.getDueDate())
                .build();
    }

    public TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }

    public List<TaskResponse> toResponseList(List<Task> tasks) {
        return tasks.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void updateEntityFromRequest(UpdateTaskRequest request, Task task) {
        if (request.getTitle() != null) {
            task.setTitle(request.getTitle().trim());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }
    }
}
