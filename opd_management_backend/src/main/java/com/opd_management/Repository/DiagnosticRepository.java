package com.opd_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd_management.Entity.Diagnostic;

@Repository
public interface DiagnosticRepository extends JpaRepository<Diagnostic, Integer> {

}
