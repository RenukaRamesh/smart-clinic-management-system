package com.smartclinic.controller;

import com.smartclinic.entity.Prescription;
import com.smartclinic.service.PrescriptionService;
import com.smartclinic.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final TokenService tokenService;

    public PrescriptionController(PrescriptionService prescriptionService, TokenService tokenService) {
        this.prescriptionService = prescriptionService;
        this.tokenService = tokenService;
    }

    // POST endpoint that saves a prescription, validating both the token and the request body
    @PostMapping("/{token}")
    public ResponseEntity<Map<String, Object>> savePrescription(
            @PathVariable String token,
            @Valid @RequestBody Prescription prescription) {

        Map<String, Object> body = new HashMap<>();

        if (!tokenService.validateToken(token)) {
            body.put("success", false);
            body.put("message", "Invalid or expired token");
            return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
        }

        Prescription saved = prescriptionService.save(prescription);
        body.put("success", true);
        body.put("message", "Prescription saved successfully");
        body.put("prescription", saved);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<?> getByAppointment(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(prescriptionService.getByAppointmentId(appointmentId));
    }
}
