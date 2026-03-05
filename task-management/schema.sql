-- Task Management System — MySQL Schema
CREATE DATABASE IF NOT EXISTS task_management_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE task_management_db;

CREATE TABLE IF NOT EXISTS tasks (
    id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    title       VARCHAR(200)    NOT NULL,
    description TEXT            NULL,
    status      VARCHAR(20)     NOT NULL DEFAULT 'PENDING'
                                CHECK (status IN ('PENDING', 'IN_PROGRESS', 'COMPLETED')),
    priority    VARCHAR(10)     NOT NULL DEFAULT 'MEDIUM'
                                CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH')),
    due_date    DATE            NULL,
    created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_tasks_status          ON tasks (status);
CREATE INDEX idx_tasks_priority        ON tasks (priority);
CREATE INDEX idx_tasks_due_date        ON tasks (due_date);
CREATE INDEX idx_tasks_status_priority ON tasks (status, priority);

-- Sample data
INSERT INTO tasks (title, description, status, priority, due_date) VALUES
('Set up project repository',    'Initialize Git repo and create initial commit',          'COMPLETED',   'HIGH',   DATE_SUB(CURDATE(), INTERVAL 5 DAY)),
('Design database schema',       'Create ER diagram and write schema.sql for MySQL',       'COMPLETED',   'HIGH',   DATE_SUB(CURDATE(), INTERVAL 3 DAY)),
('Implement REST API endpoints', 'Build CRUD endpoints for Task entity using Spring Boot', 'IN_PROGRESS', 'HIGH',   DATE_ADD(CURDATE(), INTERVAL 2 DAY)),
('Write unit tests',             'Add JUnit 5 tests for all service layer methods',        'PENDING',     'MEDIUM', DATE_ADD(CURDATE(), INTERVAL 7 DAY)),
('Add input validation',         'Use @Valid and Bean Validation annotations on DTOs',     'IN_PROGRESS', 'MEDIUM', DATE_ADD(CURDATE(), INTERVAL 3 DAY)),
('Set up CI/CD pipeline',        'Configure GitHub Actions for automated testing',         'PENDING',     'LOW',    DATE_ADD(CURDATE(), INTERVAL 14 DAY)),
('Write API documentation',      'Document all endpoints with example requests/responses', 'PENDING',     'MEDIUM', DATE_ADD(CURDATE(), INTERVAL 10 DAY)),
('Review code and submit PR',    'Self review, check edge cases, submit pull request',     'PENDING',     'HIGH',   DATE_ADD(CURDATE(), INTERVAL 1 DAY));
