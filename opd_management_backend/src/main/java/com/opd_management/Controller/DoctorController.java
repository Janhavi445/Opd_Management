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

import com.opd_management.Dto.DoctorDto;
import com.opd_management.Entity.Doctor;
import com.opd_management.Service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
private DoctorService doctorService;

@PostMapping("/")
public ResponseEntity<Doctor> saveEntity(@RequestBody DoctorDto doctorDto){
	
	Doctor doctor=new Doctor();
	doctor.setName(doctorDto.getName());
	doctor.setEmail(doctorDto.getEmail());
	doctor.setPassword(doctorDto.getPassword());
	doctor.setSpecialization(doctorDto.getSpecialization());
	doctor.setClinic_name(doctorDto.getClinic_name());
	doctor.setAddress(doctorDto.getAddress());
	doctor.setMobileno(doctorDto.getMobileno());
	doctor.setToken(doctorDto.getToken());
	doctor.setStatus(doctorDto.getStatus());
	doctor.setCreated_at(doctorDto.getCreated_at());
	doctor.setUpdated_at(doctorDto.getUpdated_at());
	
	Doctor saveDoctor= doctorService.save(doctor);
	
	return new ResponseEntity<Doctor>(saveDoctor,HttpStatus.CREATED);
}

     @GetMapping("/")
     public ResponseEntity<List<Doctor>>findall(){
     List<Doctor>doctor= doctorService.getall();
     
     if(doctor==null) {
    	 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
     
     return new ResponseEntity<>(doctor,HttpStatus.FOUND);
   }
	
     @GetMapping("/{id}")
     public ResponseEntity<Doctor>findById(@PathVariable("id")int id){
    	 Doctor doctor= doctorService.getById(id);
    	 if(doctor==null) {
    		 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    		  }
    	   return new ResponseEntity<>(doctor,HttpStatus.FOUND);
    	 
     }

     @PutMapping("/{id}")
     public ResponseEntity<Doctor> update(@PathVariable("id") int id,@RequestBody DoctorDto doctorDto){
    	 Doctor doctor= doctorService.getById(id);
    	 
    	 if(doctor==null) {
    		 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    	 }
    	 
    	    doctor.setName(doctorDto.getName());
    		doctor.setEmail(doctorDto.getEmail());
    		doctor.setPassword(doctorDto.getPassword());
    		doctor.setSpecialization(doctorDto.getSpecialization());
    		doctor.setClinic_name(doctorDto.getClinic_name());
    		doctor.setAddress(doctorDto.getAddress());
    		doctor.setMobileno(doctorDto.getMobileno());
    		doctor.setToken(doctorDto.getToken());
    		doctor.setStatus(doctorDto.getStatus());
    		doctor.setCreated_at(doctorDto.getCreated_at());
    		doctor.setUpdated_at(doctorDto.getUpdated_at());
    		
    		Doctor updateDoctor= doctorService.save(doctor);
    		
    		return new ResponseEntity<>(updateDoctor,HttpStatus.OK);
    	  
    	 }
     
     @DeleteMapping("/{id}")
       public ResponseEntity<Void> delete(@PathVariable("id") int id){
    	 
    	 Doctor doctor= doctorService.getById(id);
    	 if(doctor==null) {
    		 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    	 }
    	    doctorService.delete(id);
    	    return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
     
     }
}
