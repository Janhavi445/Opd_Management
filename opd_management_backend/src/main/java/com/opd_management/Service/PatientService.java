package com.opd_management.Service;

import java.util.List;

import com.opd_management.Entity.Patient;


public interface PatientService {

	Patient save(Patient patient);
	
	List<Patient>getall();
	
	Patient getById(int id);
	
	void delete(int id);
	
}
