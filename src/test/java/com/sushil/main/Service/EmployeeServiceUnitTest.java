package com.sushil.main.Service;

import com.sushil.main.Model.Employee;
import com.sushil.main.Repository.EmployeeRepository;
import org.h2.command.dml.MergeUsing;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceUnitTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeServiceImpl;

    private static Employee employee=null;
    private static List<Employee> listEmployee = null;

    @BeforeAll
    public static void init(){
        //data preparation--->expected
        employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("sushil");
        employee.setLastName("kumar");
        employee.setEmail("sushil@gmail.com");
    }

    // testing for save eployee method
    @Test
    @DisplayName("should save employee")
    public void saveEmployeeTest(){

        //mocking your call
        Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(employee);

        //calling your actual method
        Employee addedEmployee=employeeServiceImpl.saveEmployee(employee);

        //checking
        Assertions.assertEquals(employee.getId(),addedEmployee.getId());
        Assertions.assertNotNull(addedEmployee);

    }

    @Test
    @DisplayName("should throw exception if employee with email already exists")
    public void saveEmployeeForExistingEmployeeTest(){

        // Arrange
        Mockito.when(employeeRepository.findByEmail(Mockito.anyString())).thenReturn(Optional.of(employee));

        // Assertion
        RuntimeException ex = assertThrows(RuntimeException.class,()->{
            employeeServiceImpl.saveEmployee(employee);
        });

        assertThat(ex.getMessage()).isEqualTo("Employee already exist with given email:"+employee.getEmail());

    }

    @BeforeEach
    public void intiEach(){
        listEmployee = new ArrayList<>();
        Employee e1 = new Employee();
        e1.setId(1L);
        e1.setFirstName("sushil");
        e1.setLastName("kumar");
        e1.setEmail("sushil@gmail.com");

        Employee e2 = new Employee();
        e2.setId(2L);
        e2.setFirstName("sam");
        e2.setLastName("lucky");
        e2.setEmail("sam@gmail.com");

        listEmployee.add(e1);
        listEmployee.add(e2);
    }

    // testing for getAll Employee
    @Test
    @DisplayName("should get all employee")
    public void getAllEmployeesTest(){

        // Arrange
        Mockito.when(employeeRepository.findAll()).thenReturn(listEmployee);

        // Act
        List<Employee> allEmployee=employeeServiceImpl.getAllEmployees();

        // Assert
        Assertions.assertNotNull(allEmployee);
        assertThat(allEmployee.size()).isEqualTo(2);
    }

    // test for getById
    @Test
    @DisplayName("should get employee by id")
    public void getEmployeeByIdTest(){

        // Arrange
        Mockito.when(employeeRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(employee));

        // Act
        Optional<Employee> getEmployee = employeeServiceImpl.getEmployeeById(employee.getId());

        // Assert
        Assertions.assertEquals(employee.getId(),getEmployee.get().getId());
        assertThat(getEmployee.get().getEmail()).isEqualTo(employee.getEmail());
        assertThat(getEmployee).isNotEmpty();
    }

    // test for update
    @Test
    @DisplayName("should update employee")
    public void updateEmployeeTest(){

        // Arrange
        Mockito.when(employeeRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(employee));
        Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(employee);

        // updating any value
        employee.setLastName("lucky");
        // Act
        Employee updatedEmployee = employeeServiceImpl.updateEmployee(employee,1L);

        // Assert
       assertThat(updatedEmployee).isNotNull();
       assertThat(updatedEmployee.getLastName()).isEqualTo("lucky");

    }

    // test for delete
    @Test
    @DisplayName("should delete employee")
    public void deleteEmployee(){

        // Arrange
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        Mockito.doNothing().when(employeeRepository).deleteById(Mockito.anyLong());

        // Act
        employeeServiceImpl.deleteEmployee(employee.getId());

        // Assertion
        Mockito.verify(employeeRepository,Mockito.times(1)).deleteById(Mockito.anyLong());
    }


    @AfterAll
    public static void cleanUp() {
        employee = null;
        listEmployee = null;
        System.gc(); // for delete the object
    }
}
