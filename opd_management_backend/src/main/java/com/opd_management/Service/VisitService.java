package com.opd_management.Service;

import java.util.List;

import com.opd_management.Entity.Visit;

public interface VisitService {

	Visit save(Visit visit);
	
	List<Visit>getall();
	
	Visit getById(int id);
	
	void delete(int id);
}
