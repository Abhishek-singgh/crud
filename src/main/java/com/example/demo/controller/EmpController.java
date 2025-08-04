package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmpServiceImpl;

@RestController
@RequestMapping("/api/crud")
public class EmpController {

	@Autowired
	EmpServiceImpl empServiceImpl;
	
	@PostMapping
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp){
		
		return new ResponseEntity<>(empServiceImpl.createEmp(emp), HttpStatus.CREATED); 
	}
}
