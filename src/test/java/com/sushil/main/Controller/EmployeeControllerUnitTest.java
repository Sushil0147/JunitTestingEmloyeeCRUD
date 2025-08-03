package com.sushil.main.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sushil.main.Model.Employee;
import com.sushil.main.Service.EmployeeService;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.http.MediaType;

@WebMvcTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmployeeControllerUnitTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;


    @Autowired
    private ObjectMapper objectMapper;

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


    @BeforeEach
    public void intiEach(){
        listEmployee = new ArrayList<>();
        Employee e1 = new Employee();
        e1.setId(2L);
        e1.setFirstName("sushil");
        e1.setLastName("kumar");
        e1.setEmail("sushil@gmail.com");

        Employee e2 = new Employee();
        e2.setId(3L);
        e2.setFirstName("sam");
        e2.setLastName("lucky");
        e2.setEmail("sam@gmail.com");

        listEmployee.add(e1);
        listEmployee.add(e2);

    }

    @Test
    @Order(1)
    public void shouldCreateEmployee() throws Exception {

        Mockito.when(employeeService.saveEmployee(Mockito.any(Employee.class))).thenReturn(employee);

        this.mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("sushil"))
                .andExpect(jsonPath("$.email").value("sushil@gmail.com"));
    }

    @Test
    @Order(2)
    public void shouldGetAllEmployees() throws Exception {

        Mockito.when(employeeService.getAllEmployees()).thenReturn(listEmployee);

        this.mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(listEmployee.size()));
    }

    @Test
    @Order(3)
    public void shouldGetSingleEmployee() throws Exception {

        Mockito.when(employeeService.getEmployeeById(Mockito.anyLong())).thenReturn(Optional.of(employee));

        this.mockMvc.perform(get("/api/employees/{id}",1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("sushil"))
                .andExpect(jsonPath("$.email").value("sushil@gmail.com"));
    }

    // testing for update
    @Test
    @Order(4)
    public void shouldUpdateEmployee() throws Exception {

        Mockito.when(employeeService.updateEmployee(Mockito.any(Employee.class),Mockito.anyLong())).thenReturn(employee);

        employee.setEmail("lucky@mgial.com");

        this.mockMvc.perform(put("/api/employees/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("lucky@mgial.com"));

    }
    // testing for delete
    @Test
    @Order(5)
    public void shouldDeleteEmployee() throws Exception {

       Mockito.doNothing().when(employeeService).deleteEmployee(Mockito.anyLong());

       this.mockMvc.perform(delete("/api/employees/{id}",1L))
                       .andExpect(status().isNoContent());
    }
}
