USE academy_db;

ALTER TABLE courses
ADD COLUMN descript VARCHAR(200),
ADD COLUMN classname VARCHAR(200);

ALTER TABLE students
ADD COLUMN intrestedSubject VARCHAR(100);