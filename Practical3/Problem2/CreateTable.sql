DROP DATABASE IF EXISTS academy_db;
CREATE DATABASE academy_db;
USE academy_db;

CREATE TABLE courses(
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(50)
);

CREATE TABLE students(
    stud_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT,
    course_id INT,
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);