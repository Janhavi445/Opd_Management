package com.opd_management.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opd_management.Entity.Medicine;
import com.opd_management.Repository.MedicineRepository;
import com.opd_management.Service.MedicineService;

@Service
public class MedicineServiceIMPL implements MedicineService {
	
	@Autowired
	private MedicineRepository medicineRepository;

	@Override
	public Medicine save(Medicine medicine) {
		// TODO Auto-generated method stub
		return medicineRepository.save(medicine);
	}

	@Override
	public List<Medicine> getall() {
		// TODO Auto-generated method stub
		return medicineRepository.findAll();
	}

	@Override
	public Medicine getById(int id) {
		// TODO Auto-generated method stub
		return medicineRepository.findById(id).orElse(null);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		medicineRepository.deleteById(id);
	}

}
