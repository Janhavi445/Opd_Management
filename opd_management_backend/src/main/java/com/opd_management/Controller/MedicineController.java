package com.opd_management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.opd_management.Dto.MedicineDto;
import com.opd_management.Entity.Doctor;
import com.opd_management.Entity.Medicine;
import com.opd_management.Service.DoctorService;
import com.opd_management.Service.MedicineService;

@RestController
@RequestMapping("/medicine")
public class MedicineController {

@Autowired
private MedicineService medicineService;

@Autowired
private DoctorService doctorService;


@PostMapping("/")

public ResponseEntity<Medicine> saveEntity(@RequestBody MedicineDto medicineDto){
	Medicine medicine=new Medicine();
	
	medicine.setMedicine_name(medicineDto.getMedicine_name());
	medicine.setType(medicineDto.getType());
	
	 
	Doctor doctor=doctorService.getById(medicineDto.getDoctorid());
	medicine.setDoctorid(doctor);
	
	Medicine saveMedicine = medicineService.save(medicine);
	
	return new  ResponseEntity<Medicine> (saveMedicine,HttpStatus.CREATED);
	
	}


@GetMapping("/")
public ResponseEntity<List<Medicine>>findall(){
	List<Medicine>medicine= medicineService.getall();

	if(medicine==null) {
		 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	return new ResponseEntity<>(medicine,HttpStatus.FOUND);
	}


@GetMapping("/{id}")
public ResponseEntity<Medicine>findById(@PathVariable("id") int id){
	Medicine medicine=medicineService.getById(id);
	
	if(medicine==null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	return new ResponseEntity<>(medicine,HttpStatus.FOUND);
}


@PutMapping("/{id}")
public ResponseEntity<Medicine> update(@PathVariable("id") int id, @RequestBody MedicineDto medicineDto) {
    
	Medicine medicine = medicineService.getById(id);

    if (medicine== null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    medicine.setMedicine_name(medicineDto.getMedicine_name());
    medicine.setType(medicineDto.getType());
    
    Doctor doctor=doctorService.getById(medicineDto.getDoctorid());
	medicine.setDoctorid(doctor);
	
	Medicine updateMedicine=medicineService.save(medicine);
	
	return new ResponseEntity<Medicine>(updateMedicine,HttpStatus.OK);
}


@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
	
	Medicine medicine = medicineService.getById(id);
	if (medicine == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

	medicineService.delete(id);

    return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
}
}
