package com.opd_management.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opd_management.Entity.Visit;
import com.opd_management.Repository.VisitRepository;
import com.opd_management.Service.VisitService;

@Service
public class VisitServiceIMPL implements VisitService {
	
	@Autowired
	private VisitRepository visitRepository;

	@Override
	public Visit save(Visit visit) {
		// TODO Auto-generated method stub
		return visitRepository.save(visit);
	}

	@Override
	public List<Visit> getall() {
		// TODO Auto-generated method stub
		return visitRepository.findAll();
	}

	@Override
	public Visit getById(int id) {
		// TODO Auto-generated method stub
		return visitRepository.findById(id).orElse(null);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		visitRepository.deleteById(id);
	}

}
