package com.smartclinic.controller;

import com.smartclinic.entity.Appointment;
import com.smartclinic.service.AppointmentService;
import com.smartclinic.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final TokenService tokenService;

    public AppointmentController(AppointmentService appointmentService, TokenService tokenService) {
        this.appointmentService = appointmentService;
        this.tokenService = tokenService;
    }

    @PostMapping("/{token}")
    public ResponseEntity<Map<String, Object>> book(@PathVariable String token, @Valid @RequestBody Appointment appointment) {
        Map<String, Object> body = new HashMap<>();
        if (!tokenService.validateToken(token)) {
            body.put("success", false);
            body.put("message", "Invalid or expired token");
            return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
        }
        Appointment saved = appointmentService.bookAppointment(appointment);
        body.put("success", true);
        body.put("appointment", saved);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    @GetMapping("/doctor/{doctorId}/{date}")
    public ResponseEntity<List<Appointment>> getForDoctor(@PathVariable Long doctorId, @PathVariable String date) {
        return ResponseEntity.ok(appointmentService.getAppointmentsForDoctorOnDate(doctorId, LocalDate.parse(date)));
    }

    // Used by the patient portal to fetch all appointments booked by a patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getForPatient(@PathVariable Long patientId, @RequestParam String token) {
        if (!tokenService.validateToken(token)) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        return ResponseEntity.ok(appointmentService.getAppointmentsForPatient(patientId));
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
