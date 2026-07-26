# Smart Clinic Management System — Database Schema Design

## 1. MySQL (Relational Data)

Relational data is used for structured, relationship-heavy entities: doctors, patients,
appointments, and admins.

### Table: `doctors`
| Column      | Type          | Constraints                  |
|-------------|---------------|-------------------------------|
| id          | BIGINT        | PRIMARY KEY, AUTO_INCREMENT   |
| name        | VARCHAR(100)  | NOT NULL                      |
| specialty   | VARCHAR(100)  | NOT NULL                      |
| email       | VARCHAR(150)  | NOT NULL, UNIQUE               |
| password    | VARCHAR(255)  | NOT NULL (hashed)              |
| phone       | VARCHAR(20)   | NOT NULL                      |

### Table: `doctor_available_times`
| Column         | Type          | Constraints                                      |
|----------------|---------------|---------------------------------------------------|
| doctor_id      | BIGINT        | FOREIGN KEY → doctors(id)                          |
| available_time | VARCHAR(20)   | NOT NULL (e.g. "09:00-10:00")                      |

### Table: `patients`
| Column   | Type          | Constraints                |
|----------|---------------|------------------------------|
| id       | BIGINT        | PRIMARY KEY, AUTO_INCREMENT |
| name     | VARCHAR(100)  | NOT NULL                    |
| email    | VARCHAR(150)  | NOT NULL, UNIQUE              |
| password | VARCHAR(255)  | NOT NULL (hashed)             |
| phone    | VARCHAR(20)   | NOT NULL, UNIQUE              |
| address  | VARCHAR(255)  | NOT NULL                    |

### Table: `appointments`
| Column           | Type          | Constraints                          |
|------------------|---------------|----------------------------------------|
| id               | BIGINT        | PRIMARY KEY, AUTO_INCREMENT           |
| doctor_id        | BIGINT        | FOREIGN KEY → doctors(id), NOT NULL     |
| patient_id       | BIGINT        | FOREIGN KEY → patients(id), NOT NULL    |
| appointment_time | DATETIME      | NOT NULL                              |
| status           | TINYINT       | NOT NULL (0=Scheduled,1=Completed,2=Cancelled) |

### Table: `admins`
| Column   | Type          | Constraints                  |
|----------|---------------|--------------------------------|
| id       | BIGINT        | PRIMARY KEY, AUTO_INCREMENT    |
| username | VARCHAR(50)   | NOT NULL, UNIQUE                |
| password | VARCHAR(255)  | NOT NULL (hashed)               |

**Relationships**
- `appointments.doctor_id` → `doctors.id` (Many appointments to one doctor)
- `appointments.patient_id` → `patients.id` (Many appointments to one patient)
- `doctor_available_times.doctor_id` → `doctors.id` (One doctor to many time slots)

---

## 2. MongoDB (NoSQL Data)

Prescriptions are stored in MongoDB because their structure varies (optional fields like
`doctorNotes` and `refillTimes`) and they don't need strict relational integrity.

### Collection: `prescriptions`
```json
{
  "_id": "ObjectId",
  "patientName": "string",
  "appointmentId": "number (references MySQL appointments.id)",
  "medication": "string",
  "dosage": "string",
  "doctorNotes": "string (optional)",
  "refillTimes": ["string", "..."]
}
```

This hybrid approach follows a polyglot-persistence pattern: structured, relationship-heavy
data lives in MySQL; flexible, document-shaped data lives in MongoDB.
