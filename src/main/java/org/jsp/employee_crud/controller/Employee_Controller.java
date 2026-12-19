package org.jsp.employee_crud.controller;

import org.jsp.employee_crud.dto.Employee;
import org.jsp.employee_crud.service.Employee_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Employee_Controller {
	@Autowired
	private Employee_Service service;
	
	@PutMapping("/saveEmployee")
	private Employee saveEmpolyee(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
	}
}
