package org.jsp.employee_crud.dao;

import org.jsp.employee_crud.dto.Employee;
import org.jsp.employee_crud.repository.Employee_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
@Repository
public class Employee_Dao {
	@Autowired
	private Employee_Repository repository;
	public Employee saveEmpolyee(Employee employee) {
		return repository.save(employee);
	}

}
