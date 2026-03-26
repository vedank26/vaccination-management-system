# Vaccination Management System (JavaFX + MySQL)

A simple Java desktop application to manage vaccine, patient, health center, visit, and vaccination schedule records.

- JavaFX GUI interface with navigation buttons
- MySQL persistence via JDBC
- CRUD-style forms for patients, vaccines, visits, and take records
- Includes Add/View functionality for key tables

## Project Structure

- `src/` - Java source code
  - `MainApp.java` - Main JavaFX app and layout
  - `DBConnection.java` - MySQL connection utility
  - `AddPatientView.java` / `AddVaccineView.java` / `AddHealthCentreView.java` / `AddVisitView.java` / `AddTakesView.java` - input forms
  - `DisplayTablesView.java` - table display for all entities
  - `DashboardView.java` - top-level stats dashboard
  - model classes: `Patient.java`, `Vaccine.java`, `HealthCentre.java`, `Visits.java`, `Takes.java`
- `lib/` - external dependencies (JDBC driver jar)
- `.gitignore` - ignored build/IDE files
- `README.md` - project documentation

## Prerequisites

- Java 21+ JDK installed
- JavaFX 25 SDK installed (or use a dependency manager)
- MySQL 8+ running locally
- `mysql-connector-java` (JAR in `lib/`)

## Database Setup

1. Create the database:

```sql
CREATE DATABASE IF NOT EXISTS vaxrecord;
USE vaxrecord;
```

2. Create tables (example schema):

```sql
CREATE TABLE IF NOT EXISTS patient (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  age INT,
  gender VARCHAR(10),
  history TEXT
);

CREATE TABLE IF NOT EXISTS vaccine (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  manufacturer VARCHAR(100),
  dose VARCHAR(100),
  side_effects TEXT
);

CREATE TABLE IF NOT EXISTS healthcentre (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  address VARCHAR(255),
  city VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS visits (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT,
  healthcentre_id INT,
  visit_date DATE,
  reason TEXT,
  FOREIGN KEY (patient_id) REFERENCES patient(id),
  FOREIGN KEY (healthcentre_id) REFERENCES healthcentre(id)
);

CREATE TABLE IF NOT EXISTS takes (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT,
  vaccine_id INT,
  dose_date DATE,
  next_dose_date DATE,
  FOREIGN KEY (patient_id) REFERENCES patient(id),
  FOREIGN KEY (vaccine_id) REFERENCES vaccine(id)
);
```

3. Update database credentials in `DBConnection.java` if needed:

- URL: `jdbc:mysql://localhost:3306/vaxrecord`
- User: `root` or your username
- Password: your MySQL password

## Running the Application (Windows)

Open a terminal in `src` and execute:

```powershell
javac --module-path "C:\javafx-sdk-25.0.1\lib" --add-modules javafx.controls,javafx.fxml -cp ".;..\lib\*" *.java
java --module-path "C:\javafx-sdk-25.0.1\lib" --add-modules javafx.controls,javafx.fxml -cp ".;..\lib\*" MainApp
```

If you use Maven/Gradle, configure JavaFX and JDBC dependencies accordingly.

## Features

- Dashboard counts from all tables
- Add patient, vaccine, health centre, visit, takes records
- View table data with auto-refresh on insert
- Input validation for required fields

## GitHub

- Repository: `https://github.com/vedank26/vaccination-management-system`
- Branch: `main`

## Troubleshooting

- JavaFX errors: verify `--module-path` and `--add-modules`
- DB errors: verify MySQL service, username/password, and `vaxrecord` database exists
- JDBC driver: include `mysql-connector-java` jar in `lib` and classpath

## Improvements (future)

- Add update/delete operations
- Add field validation and error popups
- Add reports and filter/search
- Switch to a build tool (Maven/Gradle) and avoid manual classpath

