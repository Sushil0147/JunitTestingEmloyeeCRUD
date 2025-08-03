package com.sushil.main.Service;

import java.util.List;
import java.util.Optional;

import com.sushil.main.Model.Employee;

public interface EmployeeService {

	//save
	Employee saveEmployee(Employee employee);
	
	//getAll
    List<Employee> getAllEmployees();
    
    //getById
    Optional<Employee> getEmployeeById(long id);
    
    //updateEmployee
    Employee updateEmployee(Employee employee,long id);
    
    //deleteById
    void deleteEmployee(long id);
}
