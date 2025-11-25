package com.opd_management.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Medicines")
public class Medicine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String medicine_name;
	private String type;
	

	@ManyToOne
	@JoinColumn(name="doctorid")      //foreign key column
	@JsonIgnoreProperties(value  = {"doctorid"}, allowSetters  = true)
	private Doctor doctorid;

	//getter Setter

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getMedicine_name() {
		return medicine_name;
	}


	public void setMedicine_name(String medicine_name) {
		this.medicine_name = medicine_name;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public Doctor getDoctorid() {
		return doctorid;
	}


	public void setDoctorid(Doctor doctorid) {
		this.doctorid = doctorid;
	}

 //to String 
	@Override
	public String toString() {
		return "Medicine [id=" + id + ", medicine_name=" + medicine_name + ", type=" + type + ", doctorid=" + doctorid
				+ "]";
	}

	//parameterized constructor

	public Medicine(int id, String medicine_name, String type, Doctor doctorid) {
		super();
		this.id = id;
		this.medicine_name = medicine_name;
		this.type = type;
		this.doctorid = doctorid;
	}

  // defalut constructor 
	public Medicine() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
}
