package com.opd_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd_management.Entity.Medicine;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Integer> {

}
