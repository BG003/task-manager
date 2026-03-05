package com.taskmanager.repository;

import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /** SELECT * FROM tasks WHERE status = ? */

    List<Task> findByStatus(TaskStatus status);

    /** SELECT * FROM tasks WHERE priority = ? */

    List<Task> findByPriority(TaskPriority priority);

    /** SELECT * FROM tasks WHERE status = ? AND priority = ? */

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);

    /** SELECT * FROM tasks WHERE due_date = ? */

    List<Task> findByDueDate(LocalDate dueDate);

    /** SELECT * FROM tasks WHERE due_date < ? (overdue tasks) */

    List<Task> findByDueDateBefore(LocalDate date);

    /** SELECT * FROM tasks WHERE due_date BETWEEN ? AND ? */

    List<Task> findByDueDateBetween(LocalDate startDate, LocalDate endDate);

    /** SELECT * FROM tasks WHERE title LIKE %keyword% (case-insensitive) */

    List<Task> findByTitleContainingIgnoreCase(String keyword);

}
