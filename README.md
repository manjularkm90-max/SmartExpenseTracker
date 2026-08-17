# Smart Expense Tracker

A Java-based console application for managing personal expenses using MySQL.

## Features

- Add Expense
- View Expenses
- Search Expense by Category
- Update Expense
- Delete Expense
- Category-wise Expense Summary
- Monthly Expense Calculation
- Highest Expense Detection
- Input Validation
- MySQL Database Integration

## Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- HashMap
- SQL

## Project Structure

SmartExpenseTracker
│
├── src
│   ├── Expense.java
│   ├── ExpenseDAO.java
│   ├── ExpenseTracker.java
│   └── DBConnection.java
│
├── lib
│   └── mysql-connector-j-26.7.0.jar
│
├── database.sql
├── .gitignore
└── README.md

## Database

The application uses MySQL to store expense records.

Table name:

expenses

Columns:

- id
- amount
- category
- description
- expense_date

## How to Run

Compile the project:

javac -cp "lib\mysql-connector-j-26.7.0.jar" -d bin src\*.java

Run the application:

java -cp "bin;lib\mysql-connector-j-26.7.0.jar" ExpenseTracker

## Example

===== Smart Expense Tracker =====

1. Add Expense
2. View Expenses
3. Search Expense
4. Update Expense
5. Delete Expense
6. Category-wise Summary
7. Monthly Expense
8. Highest Expense
9. Exit

## Author

Manjula