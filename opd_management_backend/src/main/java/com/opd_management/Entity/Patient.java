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
@Table(name="Patients")
public class Patient {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String patient_name;
	private int age;
	private String gender;
	private String mobileno;
	private String address;
	private String blood_group;
	private String height;
	private String smoking;
	private String alcohol;
	private String tobacco;
	private String created_at;
	
	// Many patients → One doctor
	
	@ManyToOne
	@JoinColumn(name="doctorid")      //foreign key column
	@JsonIgnoreProperties(value  = {"doctorid"}, allowSetters  = true)
	private Doctor doctorid;

	//set getter setter 
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	

	public String getPatient_name() {
		return patient_name;
	}

	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMobileno() {
		return mobileno;
	}

	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBlood_group() {
		return blood_group;
	}

	public void setBlood_group(String blood_group) {
		this.blood_group = blood_group;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getSmoking() {
		return smoking;
	}

	public void setSmoking(String smoking) {
		this.smoking = smoking;
	}

	public String getAlcohol() {
		return alcohol;
	}

	public void setAlcohol(String alcohol) {
		this.alcohol = alcohol;
	}

	public String getTobacco() {
		return tobacco;
	}

	public void setTobacco(String tobacco) {
		this.tobacco = tobacco;
	}

	public String getCreated_at() {
		return created_at;
	}

	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}

	public Doctor getDoctorid() {
		return doctorid;
	}

	public void setDoctorid(Doctor doctorid) {
		this.doctorid = doctorid;
	}

	//set to string  
	
	@Override
	public String toString() {
		return "Patient [id=" + id + ", doctor_id="  + ", patient_name=" + patient_name + ", age=" + age
				+ ", gender=" + gender + ", mobileno=" + mobileno + ", address=" + address + ", blood_group="
				+ blood_group + ", height=" + height + ", smoking=" + smoking + ", alcohol=" + alcohol + ", tobacco="
				+ tobacco + ", created_at=" + created_at + ", doctorid=" + doctorid + "]";
	}

	//set parameterized constructor
	
	public Patient(int id, int doctor_id, String patient_name, int age, String gender, String mobileno, String address,
			String blood_group, String height, String smoking, String alcohol, String tobacco, String created_at,
			Doctor doctorid) {
		super();
		this.id = id;
	
		this.patient_name = patient_name;
		this.age = age;
		this.gender = gender;
		this.mobileno = mobileno;
		this.address = address;
		this.blood_group = blood_group;
		this.height = height;
		this.smoking = smoking;
		this.alcohol = alcohol;
		this.tobacco = tobacco;
		this.created_at = created_at;
		this.doctorid = doctorid;
	}

	// default constructor
	
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}


