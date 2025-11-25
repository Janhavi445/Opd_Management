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
import com.opd_management.Dto.PatientDto;
import com.opd_management.Entity.Doctor;
import com.opd_management.Entity.Patient;
import com.opd_management.Service.DoctorService;
import com.opd_management.Service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {

@Autowired
private PatientService patientService;

@Autowired
private DoctorService doctorService;

@PostMapping("/")
public ResponseEntity<Patient> saveEntity(@RequestBody PatientDto patientDto){
	Patient patient=new Patient();
	
    patient.setPatient_name(patientDto.getPatient_name());
    patient.setAge(patientDto.getAge());
    patient.setGender(patientDto.getGender());
    patient.setMobileno(patientDto.getMobileno());
    patient.setAddress(patientDto.getAddress());
    patient.setBlood_group(patient.getBlood_group());
    patient.setHeight(patientDto.getHeight());
    patient.setSmoking(patientDto.getSmoking());
    patient.setAlcohol(patientDto.getAlcohol());
    patient.setTobacco(patientDto.getTobacco());
    patient.setCreated_at(patientDto.getCreated_at());
    
    Doctor doctor=doctorService.getById(patientDto.getDoctorid());
    patient.setDoctorid(doctor);
     Patient savePatient=patientService.save(patient);
    
    return new ResponseEntity<Patient>(savePatient,HttpStatus.CREATED);
	}


@GetMapping("/")
public ResponseEntity<List<Patient>>findall(){
List<Patient>patient= patientService.getall();

if(patient==null) {
	 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

return new ResponseEntity<>(patient,HttpStatus.FOUND);
}


@GetMapping("/{id}")
public ResponseEntity<Patient>findById(@PathVariable("id") int id){
	Patient patient=patientService.getById(id);
	
	if(patient==null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	return new ResponseEntity<>(patient,HttpStatus.FOUND);
}

@PutMapping("/{id}")
public ResponseEntity<Patient> update (@PathVariable("id") int id, @RequestBody PatientDto patientDto){
	
Patient patient = patientService.getById(id);

    if(patient==null) {
    	return new ResponseEntity<>(HttpStatus.NOT_FOUND); // doctor does not exist
}
    patient.setPatient_name(patientDto.getPatient_name());
    patient.setAge(patientDto.getAge());
    patient.setGender(patientDto.getGender());
    patient.setMobileno(patientDto.getMobileno());
    patient.setAddress(patientDto.getAddress());
    patient.setBlood_group(patient.getBlood_group());
    patient.setHeight(patientDto.getHeight());
    patient.setSmoking(patientDto.getSmoking());
    patient.setAlcohol(patientDto.getAlcohol());
    patient.setTobacco(patientDto.getTobacco());
    patient.setCreated_at(patientDto.getCreated_at());
    
    //update many to one 
    
    Doctor doctor = doctorService.getById(patientDto.getDoctorid());
   
    patient.setDoctorid(doctor);

    Patient updatedPatient = patientService.save(patient);

    return new ResponseEntity<>(updatedPatient, HttpStatus.OK);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
	
	Patient patient = patientService.getById(id);
	if (patient == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    patientService.delete(id);

    return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
}
}























