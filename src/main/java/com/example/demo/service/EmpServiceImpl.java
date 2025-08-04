package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmpRepo;

@Service
public class EmpServiceImpl implements EmpService{

	@Autowired
	EmpRepo empRepo;
	
	@Override
	public Employee createEmp(Employee emp) {
		
		return empRepo.save(emp);
	}

}
