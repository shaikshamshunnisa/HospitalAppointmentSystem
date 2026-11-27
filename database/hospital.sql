CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

CREATE TABLE IF NOT EXISTS patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(20) NOT NULL,
    phone VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_datetime DATETIME NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'BOOKED',
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id)
        REFERENCES patients(patient_id),
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id)
        REFERENCES doctors(doctor_id),
    CONSTRAINT uq_doctor_datetime UNIQUE (doctor_id, appointment_datetime)
);

INSERT INTO doctors (name, specialization)
SELECT 'Dr. Ravi', 'Cardiologist'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name = 'Dr. Ravi');

INSERT INTO doctors (name, specialization)
SELECT 'Dr. Priya', 'Dermatologist'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name = 'Dr. Priya');

INSERT INTO doctors (name, specialization)
SELECT 'Dr. Kumar', 'General Physician'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name = 'Dr. Kumar');

INSERT INTO doctors (name, specialization)
SELECT 'Dr. Suresh', 'Neurologist'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name = 'Dr. Suresh');

INSERT INTO doctors (name, specialization)
SELECT 'Dr. Anitha', 'Pediatrician'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name = 'Dr. Anitha');
