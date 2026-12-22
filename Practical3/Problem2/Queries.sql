USE academy_db;

SELECT * from students;

SELECT * FROM students WHERE email = 'diya@example.com';

SELECT * FROM students WHERE course_id = 1;

SELECT * FROM students ORDER BY age ASC;

SELECT c.course_name, COUNT(s.stud_id) AS total_students
FROM courses c LEFT JOIN students s 
ON c.course_id = s.course_id
GROUP BY c.course_id, c.course_name;