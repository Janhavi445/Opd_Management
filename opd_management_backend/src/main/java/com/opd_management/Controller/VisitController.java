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
import com.opd_management.Dto.VisitDto;
import com.opd_management.Entity.Doctor;
import com.opd_management.Entity.Patient;
import com.opd_management.Entity.Visit;
import com.opd_management.Service.DoctorService;
import com.opd_management.Service.PatientService;
import com.opd_management.Service.VisitService;

@RestController
@RequestMapping("/visit")
public class VisitController {
	
	@Autowired
	private VisitService visitService;
	
	@Autowired
	private PatientService  patientService;
	
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping("/")
	public ResponseEntity<Visit> saveEntity(@RequestBody VisitDto visitDto){
		Visit visit= new Visit();
		
		visit.setVisit_date(visitDto.getVisit_date());
		visit.setComplaints(visitDto.getComplaints());
		visit.setDiagnosis(visitDto.getDiagnosis());
		visit.setAdvice(visitDto.getAdvice());
		visit.setBp(visitDto.getBp());
		visit.setPulse(visitDto.getPulse());
		visit.setSaturation(visitDto.getSaturation());
		visit.setTemperature(visitDto.getTemperature());
		visit.setRespiration_rate(visitDto.getRespiration_rate());
		visit.setSugar(visitDto.getSugar());
		visit.setFasting_suger(visitDto.getFasting_suger());
		visit.setPp_suger(visitDto.getPp_suger());
		visit.setRandom_suger(visitDto.getRandom_suger());
		visit.setUrea_creatinine(visitDto.getUrea_creatinine());
		visit.setPast_history(visitDto.getPast_history());
		visit.setCurrent_medication(visitDto.getCurrent_medication());
		visit.setAdditional_notes(visitDto.getAdditional_notes());
		visit.setWeight(visitDto.getWeight());
		visit.setEdema(visitDto.getEdema());
		visit.setPallor(visitDto.getPallor());
		visit.setJaundice(visitDto.getJaundice());
		visit.setCvs(visitDto.getCvs());
		visit.setRs(visitDto.getRs());
		visit.setPa(visitDto.getPa());
		visit.setCns(visitDto.getCns());
		visit.setHb(visitDto.getHb());
		visit.setEcg(visitDto.getEcg());
		visit.setFollowup_date(visitDto.getFollowup_date());
		visit.setCreated_at(visitDto.getCreated_at());
		visit.setUpdated_at(visitDto.getUpdated_at());
		
		Patient patient = patientService.getById(visitDto.getPatientid());
		visit.setPatientid(patient);

		Doctor doctor = doctorService.getById(visitDto.getDoctorid());
		visit.setDoctorid(doctor);
		
		 Visit saveVisit = visitService.save(visit);
		 
		 return new ResponseEntity<Visit>(saveVisit,HttpStatus.CREATED);
		 
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Visit>>findall(){
		List<Visit>visit= visitService.getall();

		if(visit==null) {
			 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(visit,HttpStatus.FOUND);
		}
	

@GetMapping("/{id}")
public ResponseEntity<Visit>findById(@PathVariable("id") int id){
	Visit visit=visitService.getById(id);
	
	if(visit==null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	return new ResponseEntity<>(visit,HttpStatus.FOUND);
}

@PutMapping("/{id}")
public ResponseEntity<Visit> update(@PathVariable("id") int id, @RequestBody VisitDto visitDto) {
    
    Visit visit = visitService.getById(id);

    if (visit == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    visit.setVisit_date(visitDto.getVisit_date());
    visit.setComplaints(visitDto.getComplaints());
    visit.setDiagnosis(visitDto.getDiagnosis());
    visit.setAdvice(visitDto.getAdvice());
    visit.setBp(visitDto.getBp());
    visit.setPulse(visitDto.getPulse());
    visit.setSaturation(visitDto.getSaturation());
    visit.setTemperature(visitDto.getTemperature());
    visit.setRespiration_rate(visitDto.getRespiration_rate());
    visit.setSugar(visitDto.getSugar());
    visit.setFasting_suger(visitDto.getFasting_suger());
    visit.setPp_suger(visitDto.getPp_suger());
    visit.setRandom_suger(visitDto.getRandom_suger());
    visit.setUrea_creatinine(visitDto.getUrea_creatinine());
    visit.setPast_history(visitDto.getPast_history());
    visit.setCurrent_medication(visitDto.getCurrent_medication());
    visit.setAdditional_notes(visitDto.getAdditional_notes());
    visit.setWeight(visitDto.getWeight());
    visit.setEdema(visitDto.getEdema());
    visit.setPallor(visitDto.getPallor());
    visit.setJaundice(visitDto.getJaundice());
    visit.setCvs(visitDto.getCvs());
    visit.setRs(visitDto.getRs());
    visit.setPa(visitDto.getPa());
    visit.setCns(visitDto.getCns());
    visit.setHb(visitDto.getHb());
    visit.setEcg(visitDto.getEcg());
    visit.setFollowup_date(visitDto.getFollowup_date());
    visit.setCreated_at(visitDto.getCreated_at());
    visit.setUpdated_at(visitDto.getUpdated_at());

    // Update Patient reference
    Patient patient = patientService.getById(visitDto.getPatientid());
    visit.setPatientid(patient);

    // Update Doctor reference
    Doctor doctor = doctorService.getById(visitDto.getDoctorid());
    visit.setDoctorid(doctor);

    Visit updatedVisit = visitService.save(visit);

    return new ResponseEntity<>(updatedVisit, HttpStatus.OK);
    
}


@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
	
	Visit visit = visitService.getById(id);
	if (visit == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

	visitService.delete(id);

    return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
}
}