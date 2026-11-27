# Hospital Appointment System

A beginner-friendly Java console application that stores hospital patient,
doctor, and appointment information in MySQL using JDBC.

## Features
- Register patients
- View registered patients
- View doctors and specializations
- Book appointments
- View booked appointments
- Prevent two appointments for the same doctor at the same date and time

## Technologies
- Java 17
- MySQL
- JDBC (MySQL Connector/J)
- Maven
- Git and GitHub

## Requirements
Install Java JDK 17+, MySQL Server, MySQL Workbench, and Maven.
VS Code or another Java IDE can be used.

## Database setup
1. Start MySQL Server.
2. Open MySQL Workbench and connect to your local server.
3. Open and execute `database/hospital.sql`.
4. This creates `hospital_db`, its three tables, and five sample doctors.

## Configure database login
Set these environment variables before running the application:
- `HOSPITAL_DB_USER` (defaults to `root`)
- `HOSPITAL_DB_PASSWORD` (your local MySQL password)
- `HOSPITAL_DB_URL` (optional; defaults to `jdbc:mysql://localhost:3306/hospital_db`)

Do not commit database passwords to GitHub.

### Windows PowerShell
```powershell
$env:HOSPITAL_DB_USER="root"
$env:HOSPITAL_DB_PASSWORD="your_mysql_password"
```

### Windows Command Prompt
```cmd
set HOSPITAL_DB_USER=root
set HOSPITAL_DB_PASSWORD=your_mysql_password
```

### macOS / Linux
```bash
export HOSPITAL_DB_USER=root
export HOSPITAL_DB_PASSWORD='your_mysql_password'
```

## Run the project
Open a terminal in the project folder and run:

```bash
mvn clean compile
mvn exec:java
```

## Test
1. Choose `3` to view the sample doctors.
2. Choose `1` to register a patient.
3. Choose `2` to confirm the patient was saved.
4. Choose `4` to book an appointment using the patient ID and a doctor ID.
5. Enter a future date/time in `yyyy-MM-dd HH:mm` format.
6. Choose `5` to view the appointment.

## GitHub upload
Create an empty GitHub repository, then run these commands in the project folder:

```bash
git init
git add .
git commit -m "Initial commit - Hospital Appointment System"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/Hospital-Appointment-System.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.
