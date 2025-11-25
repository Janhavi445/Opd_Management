package com.opd_management.Service;

import java.util.List;

import com.opd_management.Entity.Medicine;

public interface MedicineService {

	Medicine save(Medicine medicine);
	List<Medicine>getall();
	
	Medicine getById(int id);
	
	void delete(int id);
	
}
