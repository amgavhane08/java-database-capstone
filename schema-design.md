# Smart Clinic Management System – Database Schema

## 1. Patient Table

| Field | Data Type | Constraints |
|---|---|---|
| patient_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| first_name | VARCHAR(50) | NOT NULL |
| last_name | VARCHAR(50) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| phone | VARCHAR(15) | UNIQUE |
| password | VARCHAR(255) | NOT NULL |

## 2. Doctor Table

| Field | Data Type | Constraints |
|---|---|---|
| doctor_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| first_name | VARCHAR(50) | NOT NULL |
| last_name | VARCHAR(50) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| phone | VARCHAR(15) | |
| speciality | VARCHAR(100) | NOT NULL |
| password | VARCHAR(255) | NOT NULL |

## 3. Appointment Table

| Field | Data Type | Constraints |
|---|---|---|
| appointment_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| patient_id | INT | FOREIGN KEY |
| doctor_id | INT | FOREIGN KEY |
| appointment_time | DATETIME | NOT NULL |
| status | VARCHAR(30) | NOT NULL |

## 4. Prescription Table

| Field | Data Type | Constraints |
|---|---|---|
| prescription_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| appointment_id | INT | FOREIGN KEY |
| patient_id | INT | FOREIGN KEY |
| doctor_id | INT | FOREIGN KEY |
| medication | TEXT | NOT NULL |
| instructions | TEXT | |

## 5. Admin Table

| Field | Data Type | Constraints |
|---|---|---|
| admin_id | INT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |

## Foreign Key Relationships

- Appointment.patient_id references Patient.patient_id.
- Appointment.doctor_id references Doctor.doctor_id.
- Prescription.appointment_id references Appointment.appointment_id.
- Prescription.patient_id references Patient.patient_id.
- Prescription.doctor_id references Doctor.doctor_id.

## Relationship Summary

- One Patient can book many Appointments.
- One Doctor can have many Appointments.
- One Appointment can have a Prescription.
- One Patient can have many Prescriptions.
- One Doctor can create many Prescriptions.
