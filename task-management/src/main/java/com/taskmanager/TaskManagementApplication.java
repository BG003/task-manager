package com.taskmanager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication @Slf4j
public class TaskManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskManagementApplication.class, args);
        /* log.info("==============================================");
        log.info("   Task Management System started!");
        log.info("   API: http://localhost:8080/api/tasks");
        log.info("==============================================");  */
    }
}
