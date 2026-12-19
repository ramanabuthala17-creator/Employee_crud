package org.jsp.employee_crud.service;

import org.jsp.employee_crud.dao.Employee_Dao;
import org.jsp.employee_crud.dto.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class Employee_Service {
	@Autowired
	private Employee_Dao dao ;
	public Employee saveEmployee(Employee employee) {
		return dao.saveEmpolyee(employee);
	}

}
