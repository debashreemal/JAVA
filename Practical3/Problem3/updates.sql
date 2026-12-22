ALTER TABLE courses ADD course_fee DECIMAL(10,2);

UPDATE courses SET course_fee = 15000 WHERE course_id = 1;
UPDATE courses SET course_fee = 12000 WHERE course_id = 2;
UPDATE courses SET course_fee = 18000 WHERE course_id = 3;

INSERT INTO fee_payments (stud_id, amount, payment_date, payment_mode) VALUES
(1,  5000, '2026-12-01', 'UPI'),
(1, 10000, '2026-12-05', 'Card'),
(2,  4000, '2026-12-01', 'Cash'),
(2,  4000, '2026-12-10', 'UPI'),
(3,  6000, '2026-12-05', 'Card'),
(3,  6000, '2026-12-10', 'UPI'),
(4,  5000, '2026-12-01', 'Cash'),
(4,  3000, '2026-12-15', 'UPI'),
(5,  6000, '2026-12-10', 'Cash'),
(5,  6000, '2026-12-15', 'Card');