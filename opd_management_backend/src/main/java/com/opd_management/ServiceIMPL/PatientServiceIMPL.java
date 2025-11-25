package com.opd_management.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opd_management.Entity.Patient;
import com.opd_management.Repository.PatientRepository;
import com.opd_management.Service.PatientService;

@Service
public class PatientServiceIMPL implements PatientService {
	
	@Autowired
	private PatientRepository patientRepository;

	@Override
	public Patient save(Patient patient) {
		// TODO Auto-generated method stub
		return patientRepository.save(patient);
	}

	@Override
	public List<Patient> getall() {
		// TODO Auto-generated method stub
		return patientRepository.findAll();
	}

	@Override
	public Patient getById(int id) {
		// TODO Auto-generated method stub
		return patientRepository.findById(id).orElse(null);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		patientRepository.deleteById(id);
	}

}
