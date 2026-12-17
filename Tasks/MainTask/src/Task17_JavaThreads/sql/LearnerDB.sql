CREATE DATABASE learner_db;
USE learner_db;

CREATE TABLE learners (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE learner_progress (
    learner_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    completion_pct INT NOT NULL,
    FOREIGN KEY (learner_id) REFERENCES learners(id)
);

CREATE VIEW vw_learner_progress AS
SELECT l.id, l.name, p.course_name, p.completion_pct
FROM learners l
JOIN learner_progress p ON l.id = p.learner_id;

