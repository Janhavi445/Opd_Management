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
import com.opd_management.Dto.DiagnosticDto;
import com.opd_management.Entity.Diagnostic;
import com.opd_management.Entity.Doctor;
import com.opd_management.Entity.Visit;
import com.opd_management.Service.DiagnosticService;
import com.opd_management.Service.DoctorService;
import com.opd_management.Service.VisitService;

@RestController
@RequestMapping("/diagnostic")
public class DiagnosticController {
	
	@Autowired
   private DiagnosticService diagnosticService;
	
	@Autowired
	private VisitService visitService;
	
	@Autowired
	private DoctorService doctorService;
	
	
	@PostMapping("/")
	public ResponseEntity<Diagnostic> saveEntity(@RequestBody DiagnosticDto diagnosticDto){

	    Diagnostic diagnostic = new Diagnostic();

	    diagnostic.setCreated_at(diagnosticDto.getCreated_at());
	    diagnostic.setName(diagnosticDto.getName());

	  //visit id
	    Visit visit = visitService.getById(diagnosticDto.getVisitid());
	    diagnostic.setVisitid(visit);

	 //doctor id
	    Doctor doctor = doctorService.getById(diagnosticDto.getDoctorid());
	    diagnostic.setDoctorid(doctor);

	    Diagnostic savedDiagnostic = diagnosticService.save(diagnostic);

	    return new ResponseEntity<>(savedDiagnostic, HttpStatus.CREATED);
	}

	@GetMapping("/")
	public ResponseEntity<List<Diagnostic>>findall(){
		List<Diagnostic>diagnostic= diagnosticService.getall();

		if(diagnostic==null) {
			 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(diagnostic,HttpStatus.FOUND);
		}
	

@GetMapping("/{id}")
public ResponseEntity<Diagnostic>findById(@PathVariable("id") int id){
	Diagnostic diagnostic=diagnosticService.getById(id);
	
	if(diagnostic==null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	return new ResponseEntity<>(diagnostic,HttpStatus.FOUND);
}

@PutMapping("/{id}")
public ResponseEntity<Diagnostic> update(@PathVariable("id") int id,
                                         @RequestBody DiagnosticDto diagnosticDto) {

    Diagnostic diagnostic = diagnosticService.getById(id);

    if (diagnostic == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    diagnostic.setCreated_at(diagnosticDto.getCreated_at());
    diagnostic.setName(diagnosticDto.getName());

    // Update Visit reference
    Visit visit = visitService.getById(diagnosticDto.getVisitid());
    diagnostic.setVisitid(visit);

    // Update Doctor reference
    Doctor doctor = doctorService.getById(diagnosticDto.getDoctorid());
    diagnostic.setDoctorid(doctor);

    Diagnostic updatedDiagnostic = diagnosticService.save(diagnostic);

    return new ResponseEntity<>(updatedDiagnostic, HttpStatus.OK);
}


@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
	
	Diagnostic diagnostic = diagnosticService.getById(id);
	if (diagnostic == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

	diagnosticService.delete(id);

    return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
}

}