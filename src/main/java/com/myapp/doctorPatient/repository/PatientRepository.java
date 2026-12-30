package com.myapp.doctorPatient.repository;

import com.myapp.doctorPatient.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Long> {

  boolean existsByEmail(String email);

  Optional<Patient> findByEmail(String email);

  boolean existsByEmailAndIdNot(String email, Long id);

  Optional<Patient> findByUser_Email(String email);
}
