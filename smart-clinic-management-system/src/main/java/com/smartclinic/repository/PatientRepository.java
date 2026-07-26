package com.smartclinic.repository;

import com.smartclinic.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Retrieve patient by email (derived query)
    Optional<Patient> findByEmail(String email);

    // Retrieve patient using either email or phone number (custom query)
    @Query("SELECT p FROM Patient p WHERE p.email = :emailOrPhone OR p.phone = :emailOrPhone")
    Optional<Patient> findByEmailOrPhone(@Param("emailOrPhone") String emailOrPhone);
}
