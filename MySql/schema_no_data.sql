-- ============================================
-- Incident / Bug Tracker (mini Jira)
-- Tables only, no data
-- ============================================

CREATE DATABASE IF NOT EXISTS bug_tracker;
USE bug_tracker;

DROP TABLE IF EXISTS status_history;
DROP TABLE IF EXISTS tickets;
DROP TABLE IF EXISTS users;

-- 1. users: who uses the system
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name    VARCHAR(50) NOT NULL,
    email   VARCHAR(80) NOT NULL UNIQUE,
    role    ENUM('REPORTER','DEVELOPER','QA','ADMIN') NOT NULL
);

-- 2. tickets: the bugs / incidents
CREATE TABLE tickets (
    ticket_id   INT PRIMARY KEY AUTO_INCREMENT,
    title       VARCHAR(100) NOT NULL,
    description TEXT,
    severity    ENUM('LOW','MEDIUM','HIGH','CRITICAL') NOT NULL,
    status      ENUM('OPEN','IN_PROGRESS','RESOLVED','CLOSED') NOT NULL DEFAULT 'OPEN',
    reported_by INT NOT NULL,
    assigned_to INT NULL,
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    resolved_at DATETIME NULL,
    CONSTRAINT fk_ticket_reporter FOREIGN KEY (reported_by) REFERENCES users(user_id),
    CONSTRAINT fk_ticket_assignee FOREIGN KEY (assigned_to) REFERENCES users(user_id)
);

-- 3. status_history: diary of every status change
CREATE TABLE status_history (
    history_id INT PRIMARY KEY AUTO_INCREMENT,
    ticket_id  INT NOT NULL,
    old_status VARCHAR(20) NULL,
    new_status VARCHAR(20) NOT NULL,
    changed_by INT NOT NULL,
    changed_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_history_ticket FOREIGN KEY (ticket_id) REFERENCES tickets(ticket_id),
    CONSTRAINT fk_history_user   FOREIGN KEY (changed_by) REFERENCES users(user_id)
);
