package com.smartclinic.service;

import com.smartclinic.entity.Appointment;
import com.smartclinic.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // Books (saves) a new appointment
    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus(0); // 0 = Scheduled
        return appointmentRepository.save(appointment);
    }

    // Retrieves all appointments for a doctor on a specific date
    public List<Appointment> getAppointmentsForDoctorOnDate(Long doctorId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);
        return appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(doctorId, startOfDay, endOfDay);
    }

    public List<Appointment> getAppointmentsForPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public Appointment updateAppointment(Long id, Appointment updated) {
        updated.setId(id);
        return appointmentRepository.save(updated);
    }

    public void cancelAppointment(Long id) {
        appointmentRepository.findById(id).ifPresent(a -> {
            a.setStatus(2); // 2 = Cancelled
            appointmentRepository.save(a);
        });
    }
}
