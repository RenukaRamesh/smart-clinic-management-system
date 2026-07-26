package com.smartclinic.controller;

import com.smartclinic.entity.Admin;
import com.smartclinic.entity.Doctor;
import com.smartclinic.repository.AdminRepository;
import com.smartclinic.repository.DoctorRepository;
import com.smartclinic.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminRepository adminRepository;
    private final DoctorRepository doctorRepository;
    private final TokenService tokenService;

    public AdminController(AdminRepository adminRepository, DoctorRepository doctorRepository, TokenService tokenService) {
        this.adminRepository = adminRepository;
        this.doctorRepository = doctorRepository;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestParam String username, @RequestParam String password) {
        Map<String, Object> body = new HashMap<>();
        Optional<Admin> adminOpt = adminRepository.findByUsername(username);

        if (adminOpt.isEmpty() || !adminOpt.get().getPassword().equals(password)) {
            body.put("success", false);
            body.put("message", "Invalid credentials");
            return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
        }

        body.put("success", true);
        body.put("token", tokenService.generateToken(username));
        return ResponseEntity.ok(body);
    }

    @PostMapping("/doctor")
    public ResponseEntity<Doctor> addDoctor(@Valid @RequestBody Doctor doctor) {
        return new ResponseEntity<>(doctorRepository.save(doctor), HttpStatus.CREATED);
    }
}
