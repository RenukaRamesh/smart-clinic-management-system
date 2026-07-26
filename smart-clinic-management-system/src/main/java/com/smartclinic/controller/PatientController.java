package com.smartclinic.controller;

import com.smartclinic.entity.Patient;
import com.smartclinic.service.PatientService;
import com.smartclinic.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;
    private final TokenService tokenService;

    public PatientController(PatientService patientService, TokenService tokenService) {
        this.patientService = patientService;
        this.tokenService = tokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<Patient> register(@Valid @RequestBody Patient patient) {
        return new ResponseEntity<>(patientService.register(patient), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestParam String emailOrPhone, @RequestParam String password) {
        Map<String, Object> result = patientService.validateLogin(emailOrPhone, password);
        if (Boolean.TRUE.equals(result.get("success"))) {
            result.put("token", tokenService.generateToken(emailOrPhone));
            return ResponseEntity.ok(result);
        }
        return new ResponseEntity<>(result, HttpStatus.UNAUTHORIZED);
    }
}
