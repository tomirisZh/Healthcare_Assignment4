package org.example.healthcare_assignment4.repository;

import org.example.healthcare_assignment4.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
}
