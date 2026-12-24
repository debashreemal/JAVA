USE academy_db;

ALTER TABLE students RENAME COLUMN stud_id TO student_id;

ALTER TABLE students ADD phone VARCHAR(15);

SELECT * FROM students;