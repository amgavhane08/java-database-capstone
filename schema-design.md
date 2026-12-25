# Smart Clinic Management System - Database Schema Design

## 1. Patient Table

Stores patient information.

| Column | Data Type | Description |
|---|---|---|
| patient_id | INT PRIMARY KEY AUTO_INCREMENT | Unique patient ID |
| first_name | VARCHAR(50) | Patient first name |
| last_name | VARCHAR(50) | Patient last name |
| email | VARCHAR(100) UNIQUE | Patient email |
| password | VARCHAR(255) | Encrypted password |
| phone | VARCHAR(15) | Contact number |

## 2. Doctor Table

Stores doctor information.

| Column | Data Type | Description |
|---|---|---|
| doctor_id | INT PRIMARY KEY AUTO_INCREMENT | Unique doctor ID |
| first_name | VARCHAR(50) | Doctor first name |
| last_name | VARCHAR(50) | Doctor last name |
| email | VARCHAR(100) UNIQUE | Doctor email |
| speciality | VARCHAR(100) | Medical speciality |
| phone | VARCHAR(15) | Contact number |

## 3. Appointment Table

Stores appointment details.

| Column | Data Type | Description |
|---|---|---|
| appointment_id | INT PRIMARY KEY AUTO_INCREMENT | Unique appointment ID |
| patient_id | INT | References Patient table |
| doctor_id | INT | References Doctor table |
| appointment_date | DATE | Appointment date |
| appointment_time | TIME | Appointment time |
| status | VARCHAR(30) | Appointment status |

## 4. Prescription Table

Stores prescription information.

| Column | Data Type | Description |
|---|---|---|
| prescription_id | INT PRIMARY KEY AUTO_INCREMENT | Unique prescription ID |
| appointment_id | INT | References Appointment table |
| medication | TEXT | Prescribed medication |
| instructions | TEXT | Medication instructions |

## 5. Admin Table

Stores administrator login information.

| Column | Data Type | Description |
|---|---|---|
| admin_id | INT PRIMARY KEY AUTO_INCREMENT | Unique admin ID |
| username | VARCHAR(50) UNIQUE | Admin username |
| password | VARCHAR(255) | Encrypted password |

## Relationships

- One patient can book many appointments.
- One doctor can manage many appointments.
- One appointment can have a prescription.
- Admin manages doctors, patients, and appointments.

## Database

MySQL is used as the relational database management system.
