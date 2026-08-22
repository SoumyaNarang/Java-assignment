# Employee Management System

A console based Employee Management System developed using Java, JDBC and MySQL. The application allows users to perform CRUD operations and search employee records and store them persistently in a MySQL database.

 ## Features

- **Add Employee** – Insert a new employee record (ID, name, department, salary)
- **View Employees** – List all employees stored in the database
- **Update Employee** – Modify an existing employee's details by ID
- **Delete Employee** – Remove an employee record by ID
- **Search Employee** – Look up a single employee by ID
- Persistent storage via **MySQL**, so data survives between program runs
- Uses `PreparedStatement` throughout to prevent SQL injection

## Technologies Used

- Java
- JDBC
- MySQL

## Database

The project uses a MySQL database named `EMPLOYEE_DB` with an `EMPLOYEES` table.

The database setup script is available in:

`database/employee_management.sql`

Run the SQL script in MySQL before running the Java application.

## Database Configuration

Update the MySQL credentials in `EmployeeDAO.java` according to your local MySQL configuration.

```java
private static final String URL = "jdbc:mysql://localhost:3306/EMPLOYEE_DB";
private static final String USER = "root";
private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";
```
## Setup and How to Run

1. Install MySQL and make sure the MySQL server is running.
2. Run `database/employee_management.sql` to create the `EMPLOYEE_DB` database and `EMPLOYEES` table.
3. Update the MySQL credentials in `EmployeeDAO.java` according to your local MySQL configuration.
4. Make sure the MySQL JDBC driver is configured.
5. Run `Main.java`.
6. Use the console menu to add, view, update, delete, or search for employees.

## Project Structure

```text
Employee-Management-System/
├── src/
│   ├── Main.java
│   ├── Employee.java
│   └── EmployeeDAO.java
├── database/
│   └── employee_management.sql
├── lib/
│   └── mysql-connector-j-26.7.0.jar
├── .vscode/
│   └── settings.json
├── .gitignore
└── README.md
```
