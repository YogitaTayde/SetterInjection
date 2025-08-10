package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.DoctorRepo;
import com.example.demo.entity.Doctor;
@Service
public class DoctorServiceImpl  implements DoctorService{
	@Autowired
DoctorRepo dr;
	@Override
	public String saveDoctor(Doctor d) {
		// TODO Auto-generated method stub
		dr.save(d);
		return"Doctor added";
	}

}
