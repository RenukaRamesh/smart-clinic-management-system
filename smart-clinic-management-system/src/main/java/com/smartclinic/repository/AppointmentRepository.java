package com.smartclinic.repository;

import com.smartclinic.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // All appointments for a given doctor within a time window (i.e. a specific day)
    List<Appointment> findByDoctorIdAndAppointmentTimeBetween(Long doctorId, LocalDateTime start, LocalDateTime end);

    // All appointments booked by a specific patient
    List<Appointment> findByPatientId(Long patientId);

    // All appointments for a patient with a given doctor (by doctor name, case-insensitive)
    List<Appointment> findByPatientIdAndDoctor_NameContainingIgnoreCase(Long patientId, String doctorName);
}
