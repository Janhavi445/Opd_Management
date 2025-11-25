package com.opd_management.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opd_management.Entity.Doctor;
import com.opd_management.Repository.DoctorRepository;
import com.opd_management.Service.DoctorService;

@Service
public class DoctorServiceIMPL implements DoctorService {
	
	@Autowired
	private DoctorRepository doctorRepository;

	@Override
	public Doctor save(Doctor doctor) {
		// TODO Auto-generated method stub
		return doctorRepository.save(doctor);
	}

	@Override
	public List<Doctor> getall() {
		// TODO Auto-generated method stub
		return doctorRepository.findAll() ;
	}

	@Override
	public Doctor getById(int id) {
		// TODO Auto-generated method stub
		return doctorRepository.findById(id).orElse(null);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		doctorRepository.deleteById(id);
	}

}
