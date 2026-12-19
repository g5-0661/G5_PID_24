# Student Management System

Simple terminal-based Java + JDBC + MySQL project.

## Java files
- `Student.java`: student data and display method.
- `StudentDAO.java`: SQL operations for student records.
- `Main.java`: menu and program flow.
- `DBConnection.java`: MySQL connection.
- `Input.java`: reads user input.

## Setup
1. Put your MySQL Connector/J `.jar` file inside `lib`.
2. Run `database/schema.sql` in MySQL Workbench.
3. In `src/DBConnection.java`, replace `YOUR_MYSQL_PASSWORD` with your MySQL root password.
4. Open the terminal in this project root folder.

## Compile (Windows)
```bash
javac -cp "lib/*" -d bin src\*.java
```

## Run (Windows)
```bash
java -cp "bin;lib/*" Main
```

Dates must use `YYYY-MM-DD`, for example `2026-11-23`.
