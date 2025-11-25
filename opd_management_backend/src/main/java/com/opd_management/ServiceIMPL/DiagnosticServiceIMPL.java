package com.opd_management.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opd_management.Entity.Diagnostic;
import com.opd_management.Repository.DiagnosticRepository;
import com.opd_management.Service.DiagnosticService;

@Service
public class DiagnosticServiceIMPL implements DiagnosticService {

	@Autowired
	private DiagnosticRepository diagnosticRepository;
	
	
	@Override
	public Diagnostic save(Diagnostic diagnostic) {
		// TODO Auto-generated method stub
		return diagnosticRepository.save(diagnostic);
	}

	@Override
	public List<Diagnostic> getall() {
		// TODO Auto-generated method stub
		return diagnosticRepository.findAll();
	}

	@Override
	public Diagnostic getById(int id) {
		// TODO Auto-generated method stub
		return diagnosticRepository.findById(id).orElse(null);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		diagnosticRepository.deleteById(id);

	}

}
