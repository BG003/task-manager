package com.taskmanager.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TaskRequestDTO {
    @NotBlank(message = "Title is required and cannot be blank")
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    private String title;

    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    @NotNull(message = "Status is required. Valid values: PENDING, IN_PROGRESS, COMPLETED")
    private TaskStatus status;

    @NotNull(message = "Priority is required. Valid values: LOW, MEDIUM, HIGH")
    private TaskPriority priority;

    @Future(message = "Due date must be a future date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;
}
