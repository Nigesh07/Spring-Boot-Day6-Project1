# Day 6 Bug Tracker Console App

A console-based Bug Tracker application built in Java using core Week 1 concepts: object-oriented models, custom exceptions, service-layer validation, JDBC database integration, and menu-driven user interaction.

## Project structure

- `src/main/java/com/day6/main/Main.java` - console application entry point
- `src/main/java/com/day6/model/Issue.java` - abstract issue base class
- `src/main/java/com/day6/model/Bug.java` - bug model with severity and status
- `src/main/java/com/day6/model/Task.java` - task model with estimated hours
- `src/main/java/com/day6/model/User.java` - user model
- `src/main/java/com/day6/exception/EmptyTitleException.java` - validation exception for empty titles
- `src/main/java/com/day6/exception/InvalidSeverityException.java` - validation exception for invalid bug severity
- `src/main/java/com/day6/service/IssueService.java` - in-memory issue management and validation
- `src/main/java/com/day6/dao/BugDAO.java` - database CRUD operations for bugs
- `src/main/java/com/day6/util/DBUtil.java` - JDBC connection utility

## Requirements

- Java 17
- Maven
- MySQL database

## Database setup

Create the `bugtracker` database and `bugs` table in MySQL:

```sql
CREATE DATABASE bugtracker;
USE bugtracker;

CREATE TABLE bugs (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100),
    severity VARCHAR(50),
    assigned_to VARCHAR(100),
    status VARCHAR(50)
);
```

## Configuration

The database connection is configured in `src/main/java/com/day6/util/DBUtil.java`.
Update the following values if your MySQL setup differs:

- `URL`
- `USER`
- `PASSWORD`

## Run the application

From the project root, run:

```bash
mvn exec:java -Dexec.mainClass=com.day6.main.Main
```

## Usage

The console displays a menu with options to:

1. Add Bug
2. Add Task
3. View Issues
4. View Bugs From DB
5. Exit

## Notes

- Bugs are validated for non-empty title and valid severity (`Low`, `Medium`, `High`).
- Tasks are stored in memory only.
- Bugs are also persisted to the `bugs` database table.
- Database connection failures should be fixed by correcting MySQL credentials or access permissions.
