package com.opd_management.Service;

import java.util.List;

import com.opd_management.Entity.Diagnostic;

public interface DiagnosticService {
	
	Diagnostic save(Diagnostic diagnostic);
	List<Diagnostic>getall();
	Diagnostic getById(int id);
	void delete(int id);

}
