# Student Management System
 
A console-based application built with Core Java, JDBC and MySQL to manage student records.
 
## Features
- Add a student (name, phone, city)
- Update a student's phone and city by ID
- Delete a student by ID
- View all students
 
## Tech Stack
Java, JDBC, MySQL, MySQL Connector/J, IntelliJ IDEA
 
## Project Structure
```
src/com/student/manage/
├── Start.java               # Menu and user input (entry point)
├── Student.java             # Student model
├── StudentDao.java          # Database operations
└── ConnectionProvider.java  # Database connection
```
 
## Setup
1. Install a JDK and MySQL, then clone the repository:
   ```bash
   git clone https://github.com/atharvaXgarg/JDBC-project.git
   ```
2. Create the database and table:
   ```sql
   CREATE DATABASE student_manage;
   USE student_manage;
   CREATE TABLE students (
       sid INT PRIMARY KEY AUTO_INCREMENT,
       sname VARCHAR(100) NOT NULL,
       phone VARCHAR(15),
       scity VARCHAR(100)
   );
   ```
3. Add MySQL Connector/J to the project libraries.
4. Set your MySQL username and password in `ConnectionProvider.java`.
5. Run `Start.java`.
 
## Menu
```
PRESS 1 TO ADD STUDENT
PRESS 2 TO UPDATE STUDENT
PRESS 3 TO DELETE STUDENT
PRESS 4 TO see all STUDENTs
PRESS 5 TO EXIT
```
 
## Future Improvements
- Input validation for menu choices, IDs and phone numbers
- Show "student not found" for unknown IDs
- Close database resources using try-with-resources
- Search students by name or city
