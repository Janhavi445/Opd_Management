package com.opd_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd_management.Entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
