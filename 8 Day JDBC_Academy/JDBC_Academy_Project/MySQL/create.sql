CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

CREATE TABLE courses (
    course_id   INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    fee DECIMAL(10,2) NOT NULL
);

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    full_name  VARCHAR(100) NOT NULL,
    email      VARCHAR(100) UNIQUE NOT NULL,
    age        INT,
    course     VARCHAR(100)
);

SELECT * FROM Students;
SELECT * FROM Courses;