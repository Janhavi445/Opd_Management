package com.opd_management.Service;

import java.util.List;

import com.opd_management.Entity.Doctor;

public interface DoctorService {

	 Doctor save(Doctor doctor);
	 List<Doctor> getall();
	 
	Doctor getById(int id);
	 
	 void delete(int id);
   
}
