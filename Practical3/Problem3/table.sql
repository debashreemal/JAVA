CREATE TABLE fee_pay (
    pay_id INT AUTO_INCREMENT PRIMARY KEY,
    stud_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    pay_date DATE NOT NULL,
    pay_mode VARCHAR(20) NOT NULL,
    FOREIGN KEY (stud_id) REFERENCES students(stud_id)
);

