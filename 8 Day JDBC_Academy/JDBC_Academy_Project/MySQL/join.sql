use academy_db;

SELECT s.student_id, s.full_name, s.email, s.age, s.course, c.fee
FROM students s JOIN courses c
ON s.course = c.course_name
WHERE fee > 5000
ORDER BY student_id;