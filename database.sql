CREATE DATABASE smart_expense_tracker;

USE smart_expense_tracker;

CREATE TABLE expenses (
    id INT PRIMARY KEY,
    amount DOUBLE NOT NULL,
    category VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    expense_date DATE NOT NULL
);

SELECT * FROM expenses;