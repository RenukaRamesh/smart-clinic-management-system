# Smart Clinic Management System

A full-stack clinic management system built as a capstone project: Spring Boot REST API,
MySQL (relational data) + MongoDB (prescriptions), JWT auth, HTML/CSS/JS frontend portals,
Docker, and GitHub Actions CI.

## Prerequisites
- Java 17+
- Maven
- MySQL running locally (or via Docker)
- MongoDB running locally (or via Docker)

## 1. Push this to GitHub
```bash
cd smart-clinic-management-system
git init
git add .
git commit -m "Initial commit: Smart Clinic Management System"
git branch -M main
git remote add origin https://github.com/<your-username>/smart-clinic-management-system.git
git push -u origin main
```

## 2. Create the GitHub issues (user stories) — Question 1
```bash
gh auth login
bash docs/create-issues.sh
```
Then copy the link to your repo's Issues tab (with the `user-story` label filter) for Q1.

## 3. Run the database
```bash
# MySQL
docker run --name clinic-mysql -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=cms -p 3306:3306 -d mysql:8

# MongoDB
docker run --name clinic-mongo -p 27017:27017 -d mongo:7
```
Update `src/main/resources/application.properties` if your credentials differ.

## 4. Run the backend
```bash
mvn spring-boot:run
```
The API will be live at `http://localhost:8080`.

## 5. Load the stored procedures
```bash
mysql -u root -p cms < docs/stored-procedures.sql
```

## 6. Open the frontend
Open `frontend/admin/login.html`, `frontend/doctor/login.html`, and
`frontend/patient/login.html` directly in your browser (or serve the `frontend/` folder with
any static file server). These are your screenshots for Q13–18:
- Q13: `frontend/admin/login.html`
- Q14: `frontend/doctor/login.html`
- Q15: `frontend/patient/login.html`
- Q16: `frontend/admin/dashboard.html` (add a doctor)
- Q17: `frontend/patient/search-doctor.html` (search by name)
- Q18: `frontend/doctor/appointments.html` (after logging in as a doctor)

## 7. SQL outputs — Questions 19–23
Run these in your MySQL client and screenshot/paste the output:
```sql
SHOW TABLES;                                              -- Q19
SELECT * FROM patients LIMIT 5;                           -- Q20
CALL GetDailyAppointmentReportByDoctor(1, '2026-07-25');  -- Q21
CALL GetDoctorWithMostPatientsByMonth(7, 2026);           -- Q22
CALL GetDoctorWithMostPatientsByYear(2026);               -- Q23
```

## 8. curl outputs — Questions 24–26
```bash
# Q24: GET all doctors
curl -X GET http://localhost:8080/doctor

# Q25: GET all appointments for a patient (replace {patientId} and {token}
#      with a real ID and a token from POST /patient/login)
curl -X GET "http://localhost:8080/appointment/patient/{patientId}?token={token}"

# Q26: GET all doctors for a given specialty (e.g. Cardiology)
curl -X GET http://localhost:8080/doctor/specialty/Cardiology
```

## Project layout
```
smart-clinic-management-system/
├── src/main/java/com/smartclinic/
│   ├── entity/          # Doctor, Patient, Appointment, Admin, Prescription
│   ├── repository/      # Spring Data repositories
│   ├── service/         # Business logic (booking, tokens, login)
│   └── controller/      # REST endpoints
├── src/main/resources/application.properties
├── frontend/             # admin/, doctor/, patient/ portals
├── docs/                 # user-stories.md, stored-procedures.sql, create-issues.sh
├── schema-design.md      # Q2 — MySQL + MongoDB design
├── Dockerfile             # Q11 — multi-stage build
└── .github/workflows/build.yml  # Q12 — CI
```
