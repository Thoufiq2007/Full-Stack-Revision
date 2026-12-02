CREATE DATABASE company_db;

USE company_db;

CREATE TABLE employees (
    employee_id INT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DOUBLE
);

INSERT INTO employees VALUES (105, 'Thoufiq', 'Developer', 'CSE', 35000);

SELECT * FROM employees;

SELECT * FROM employees WHERE salary > 30000;

DELETE FROM employees WHERE employee_id = 105;

SELECT * FROM employees;