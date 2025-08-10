package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.DoctorService;

import com.example.demo.entity.Doctor;

@RestController
public class DoctorController {
	
	DoctorService doctorService;

	@Autowired
	public void setDoctorService(DoctorService doctorService) {
		this.doctorService =doctorService;
		
	}
	@PostMapping("Doctor")
	String addDoctor(@RequestBody Doctor d) {
		
	
		return"Doctor added";
		
	}

}
