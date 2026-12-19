package org.jsp.employee_crud.repository;

import org.jsp.employee_crud.dto.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Employee_Repository extends JpaRepository<Employee, String> {
	
}
