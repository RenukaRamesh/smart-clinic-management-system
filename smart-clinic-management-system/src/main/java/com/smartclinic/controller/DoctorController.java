package com.smartclinic.controller;

import com.smartclinic.entity.Doctor;
import com.smartclinic.service.DoctorService;
import com.smartclinic.service.TokenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService doctorService;
    private final TokenService tokenService;

    public DoctorController(DoctorService doctorService, TokenService tokenService) {
        this.doctorService = doctorService;
        this.tokenService = tokenService;
    }

    // GET endpoint for doctor availability using dynamic parameters (doctorId, date)
    @GetMapping("/availability/{doctorId}/{date}")
    public ResponseEntity<Map<String, Object>> getAvailability(
            @PathVariable Long doctorId,
            @PathVariable String date,
            @RequestParam String token) {

        Map<String, Object> body = new HashMap<>();

        if (!tokenService.validateToken(token)) {
            body.put("success", false);
            body.put("message", "Invalid or expired token");
            return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
        }

        List<String> availableSlots = doctorService.getAvailableTimes(doctorId, LocalDate.parse(date));
        body.put("success", true);
        body.put("doctorId", doctorId);
        body.put("date", date);
        body.put("availableTimes", availableSlots);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/specialty/{specialty}")
    public ResponseEntity<List<Doctor>> getBySpecialty(@PathVariable String specialty) {
        return ResponseEntity.ok(doctorService.findBySpecialty(specialty));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestParam String email, @RequestParam String password) {
        Map<String, Object> result = doctorService.validateLogin(email, password);
        if (Boolean.TRUE.equals(result.get("success"))) {
            result.put("token", tokenService.generateToken(email));
            return ResponseEntity.ok(result);
        }
        return new ResponseEntity<>(result, HttpStatus.UNAUTHORIZED);
    }
}
