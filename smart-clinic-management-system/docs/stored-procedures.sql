-- Run this after the app has created the tables via Hibernate (ddl-auto=update),
-- or run it standalone to create the stored procedures for reporting.

USE cms;

DELIMITER $$

-- Q21: Daily appointment report for a given doctor and date
DROP PROCEDURE IF EXISTS GetDailyAppointmentReportByDoctor $$
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN p_doctor_id BIGINT, IN p_date DATE)
BEGIN
    SELECT a.id, p.name AS patient_name, a.appointment_time, a.status
    FROM appointments a
    JOIN patients p ON a.patient_id = p.id
    WHERE a.doctor_id = p_doctor_id
      AND DATE(a.appointment_time) = p_date
    ORDER BY a.appointment_time;
END $$

-- Q22: Doctor with the most patients in a given month
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByMonth $$
CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN p_month INT, IN p_year INT)
BEGIN
    SELECT d.id AS doctor_id, d.name AS doctor_name, COUNT(DISTINCT a.patient_id) AS patient_count
    FROM appointments a
    JOIN doctors d ON a.doctor_id = d.id
    WHERE MONTH(a.appointment_time) = p_month
      AND YEAR(a.appointment_time) = p_year
    GROUP BY d.id, d.name
    ORDER BY patient_count DESC
    LIMIT 1;
END $$

-- Q23: Doctor with the most patients in a given year
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByYear $$
CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN p_year INT)
BEGIN
    SELECT d.id AS doctor_id, d.name AS doctor_name, COUNT(DISTINCT a.patient_id) AS patient_count
    FROM appointments a
    JOIN doctors d ON a.doctor_id = d.id
    WHERE YEAR(a.appointment_time) = p_year
    GROUP BY d.id, d.name
    ORDER BY patient_count DESC
    LIMIT 1;
END $$

DELIMITER ;

-- Example calls (used for Q21-23 output):
-- CALL GetDailyAppointmentReportByDoctor(1, '2026-07-25');
-- CALL GetDoctorWithMostPatientsByMonth(7, 2026);
-- CALL GetDoctorWithMostPatientsByYear(2026);
