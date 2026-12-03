# 🎓 LERNOVAX — Digital Learning Companion

LERNOVAX is a Java console-based digital learning application designed to provide students with a personalized learning dashboard, quiz practice, and learning resources based on their academic level, stream, and exam preference.

> **Project type:** Java SE + MySQL Console Application  
> **Build system:** Maven  
> **Database:** MySQL  
> **Primary language:** Java

---

## 📌 Project Overview

LERNOVAX is designed around a student learning flow:

```text
Registration
     ↓
Login
     ↓
Student Dashboard
     ↓
 ┌───────────────┬──────────────────┐
 │               │                  │
Quiz         Learning          Dashboard
 │               │
 │        ┌──────┼──────┐
 │        │      │      │
 │      Videos  Notes  Mind Maps
 │
 ↓
Quiz Result / XP
```

The application stores user information and quiz results in a MySQL database.

---

## ✨ Main Features

### 👤 Student Registration

Students can register with information including:

- Username
- Password
- Academic level
- Stream
- Exam preference
- Institute
- City

The selected academic information is later used to personalize the learning experience.

### 🔐 Login

Registered users can log in using:

- Username
- Password

The application verifies credentials against the MySQL `users` table.

### 📊 Student Dashboard

After login, the dashboard displays:

- Username
- Class / academic level
- Stream
- Exam
- Institute
- City
- XP points
- XP progress

### 🧠 Quiz Module

The `Quiz` module provides quiz functionality and stores quiz-related results in the database.

Quiz results contain:

- User
- Exam type
- Score
- Total marks
- Attempt timestamp

### 📚 Learning Module

The learning section provides three resource categories:

1. **Videos**
2. **Notes**
3. **Mind Maps**

Content is selected according to the student's academic profile.

### 🎯 Personalized Content

The application uses combinations of:

- Class / level
- Stream
- Exam

to determine which learning resources are displayed.

Examples supported in the current implementation include:

- Class 11 + Science + JEE
- Class 11 + Science + NEET
- Class 12 + Science
- Science / Commerce / Arts notes
- JEE / NEET mind maps

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Maven | Project/build management |
| MySQL | Data persistence |
| JDBC | Java–MySQL connectivity |
| MySQL Connector/J | JDBC driver |
| IntelliJ IDEA | Development environment |

The supplied Maven project targets **Java 24**.

---

## 📂 Project Structure

```text
LERNOVAX/
│
├── .gitignore
├── pom.xml
├── table.sql
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── MainApp.java
│   │   │   ├── DBConnection.java
│   │   │   ├── InputValidator.java
│   │   │   ├── Registration.java
│   │   │   ├── Login.java
│   │   │   ├── Dashboard.java
│   │   │   ├── LearningModule.java
│   │   │   ├── Quiz.java
│   │   │   └── User.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│
└── target/
```

---

## 🧱 Application Architecture

The project uses a simple Java console architecture.

### MainApp

Acts as the application entry point and controls the initial application flow.

### Registration

Handles new student registration and persistence of user information.

### Login

Authenticates users through JDBC using a prepared SQL statement.

### Dashboard

Displays the student's profile and provides the main application menu.

### LearningModule

Provides:

- Videos
- Notes
- Mind Maps

### Quiz

Handles quiz interaction and quiz-result persistence.

### User

Acts as the model/entity containing student information.

### InputValidator

Provides input validation for menu choices and text input.

### DBConnection

Creates JDBC connections to the MySQL database.

---

## 🗄️ Database

The supplied project includes:

```text
table.sql
```

The schema creates the database:

```sql
CREATE DATABASE learnovax_db;
```

and two tables:

### `users`

Stores student information:

```text
id
username
password
level
stream
exam
institute
city
xp
created_at
```

### `quiz_results`

Stores quiz performance:

```text
id
user_id
exam_type
score
total
taken_at
```

Relationship:

```text
users
  │
  └──────< quiz_results
```

One user can have multiple quiz results.

---

## ⚙️ Database Configuration

The current source contains:

```text
Host: localhost
Port: 3306
Database: learnovax_db
Username: root
```

The current `DBConnection.java` also contains a MySQL password directly in source code.

For local development, update the connection configuration to match your MySQL installation.

### ⚠️ Security

Do **not** publish a real database password in a public GitHub repository.

Use environment variables or an external configuration file for production/public deployments.

---

## 🚀 Installation

### 1. Install Requirements

Install:

- JDK 24 or a compatible Java version supported by the project
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE

### 2. Create Database

Open MySQL and execute:

```sql
source table.sql;
```

or paste the SQL from `table.sql` into MySQL Workbench.

### 3. Configure Database Credentials

Open:

```text
src/main/java/DBConnection.java
```

and update:

```java
URL
USER
PASS
```

### 4. Build with Maven

From the project directory:

```bash
mvn clean package
```

### 5. Run

Run:

```text
MainApp.java
```

from IntelliJ IDEA or your Java IDE.

---

## 🧪 Input Validation

`InputValidator` validates:

### Menu choices

- Empty input
- Numeric input
- Allowed range

### Text input

- Empty input
- Alphabetic characters
- Spaces
- Numbers

Invalid input is rejected and the user is asked to enter it again.

---

## 🔄 Typical User Flow

```text
START
  │
  ▼
MainApp
  │
  ├── Register
  │      │
  │      └── Save user → MySQL
  │
  └── Login
         │
         └── Verify user → MySQL
                    │
                    ▼
               Dashboard
                    │
          ┌─────────┼─────────┐
          ▼         ▼         ▼
        Quiz     Learning   Dashboard
                    │
             ┌──────┼──────┐
             ▼      ▼      ▼
           Videos Notes Mind Maps
```

---

## 🎮 XP System

The dashboard displays XP points associated with the user.

XP is loaded from the database during login and displayed as a visual progress bar using block characters.

Example:

```text
XP Progress: ███████ (70 XP)
```

---

## 📚 Current Learning Resource Logic

### Videos

The current implementation provides different video links based on the student's profile.

### Notes

Notes are selected by stream:

```text
Science
Commerce
Arts
```

### Mind Maps

Mind maps are selected by exam preference:

```text
JEE
NEET
```

If content is not available for a selected combination, the application displays a "coming soon" message.

---

## ⚠️ Current Scope / Limitations

This README describes the supplied source code as it exists.

The current project is a **console application**, not a web application.

The supplied source also uses example/external resource URLs for learning content rather than a complete content-management system.

The database schema is intentionally small and currently covers users and quiz results.

---

## 🔒 Security Considerations

For a production-ready version, consider:

- Password hashing instead of plaintext password storage
- Environment-based database credentials
- Stronger input validation
- Session/authentication management
- Proper resource/content management
- Centralized logging
- Automated tests

---

## 📄 License

No explicit license file was included with the supplied project.

If this project will be published publicly, add an appropriate open-source or educational license.

---

## 👨‍💻 Project Information

**Project:** LERNOVAX  
**Type:** Digital Learning Companion  
**Language:** Java  
**Database:** MySQL  
**Connectivity:** JDBC  
**Build:** Maven  
**Interface:** Console
