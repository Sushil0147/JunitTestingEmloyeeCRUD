package com.sushil.main.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sushil.main.Model.Employee;
import com.sushil.main.Repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	private EmployeeRepository employeeRepository;
	
	//constructor method injection
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmployee(Employee employee) {
		Optional<Employee> existingEmployee = employeeRepository.findByEmail(employee.getEmail());

		if (existingEmployee.isPresent()) {
			throw new RuntimeException("Employee already exist with given email:" + employee.getEmail());
		}

		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Optional<Employee> getEmployeeById(long id) {
		return employeeRepository.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee, long id) {
		
		Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException());

        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());

        employeeRepository.save(existingEmployee);
        return existingEmployee;
	}

	@Override
	public void deleteEmployee(long id) {
		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(()->new RuntimeException("employee not found"));
		employeeRepository.deleteById(id);
	}

}
