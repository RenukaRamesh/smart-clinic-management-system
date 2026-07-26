package com.smartclinic.service;

import com.smartclinic.entity.Patient;
import com.smartclinic.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient register(Patient patient) {
        return patientRepository.save(patient);
    }

    public Map<String, Object> validateLogin(String emailOrPhone, String password) {
        Map<String, Object> response = new HashMap<>();
        Optional<Patient> patientOpt = patientRepository.findByEmailOrPhone(emailOrPhone);

        if (patientOpt.isEmpty() || !patientOpt.get().getPassword().equals(password)) {
            response.put("success", false);
            response.put("message", "Invalid credentials");
            return response;
        }

        response.put("success", true);
        response.put("patientId", patientOpt.get().getId());
        return response;
    }

    public Optional<Patient> findByEmail(String email) {
        return patientRepository.findByEmail(email);
    }
}
