# Student Management System

## About the Project

Student Management System is a Java console-based application designed to manage student information using JDBC and PostgreSQL.

The application allows users to add, view, update, and delete student records through a simple menu-driven interface.

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- PostgreSQL
- Maven
- IntelliJ IDEA

## Features

- Add a new student
- View all students
- Update student information
- Delete student records
- Input validation
- Database connectivity using JDBC
- SQL operations using PreparedStatement

## Database Structure

The application uses a PostgreSQL database named `student_db`.

**Table: `students`**

| Column | Data Type |
|---|---|
| id | SERIAL (Primary Key) |
| name | VARCHAR |
| age | INTEGER |
| email | VARCHAR |

## Project Structure

```text
student-jdbc/
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── Main.java
│               ├── Student.java
│               ├── StudentDAO.java
│               ├── NameValidator.java
│               └── EmailValidator.java
├── pom.xml
└── README.md
```

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/dauryen/Student-management-consolde.git
   ```

2. Open the project in IntelliJ IDEA.

3. Create a PostgreSQL database named `student_db`.

4. Configure your database connection in the project.

5. Run `Main.java`.

## What I Learned

Through this project, I practiced:

- Java Object-Oriented Programming (OOP)
- JDBC and PostgreSQL integration
- CRUD operations
- SQL queries
- Input validation
- Exception handling
- Maven dependency management

## Project Type

Personal Learning Project – Java Backend Development
