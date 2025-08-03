package com.sushil.main.Repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;


import com.sushil.main.Model.Employee;

import java.util.List;

@DataJpaTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmployeeRepositoryUnitTest {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	private Employee employee;

	@BeforeEach
	void init(){
		employee=new Employee();
		employee.setFirstName("sushil");
		employee.setLastName("kumar");
		employee.setEmail("sushil@gmail.com");
	}

	@Test
	@Order(1)
	@Rollback(false)
	public void saveTest() {

		Employee savedEmployee = employeeRepository.save(employee);
		
		assertThat(employee.getId()).isEqualTo(savedEmployee.getId());
	}

	@Test
	@Order(2)
	@Rollback(false)
	public void findByEmailTest(){

//		employeeRepository.save(employee);

		Employee isPresent = employeeRepository.findByEmail(employee.getEmail()).get();

		assertThat(isPresent.getEmail()).isEqualTo(employee.getEmail());
		assertThat(isPresent).isNotNull();
	}
}
