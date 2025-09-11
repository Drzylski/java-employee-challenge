package com.reliaquest.api;

import com.reliaquest.api.model.*;
import com.reliaquest.api.service.EmployeeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployees_Success() {
        Entity employee = new Entity();
        employee.setEmployee_name("Ted");
        employee.setEmployee_salary(50000);

        ServerResponse serverResponse = new ServerResponse();
        serverResponse.setStatus("Successfully retrieved");
        serverResponse.setData(List.of(employee));

        ResponseEntity<ServerResponse> response = new ResponseEntity<>(serverResponse, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                isNull(),
                any(ParameterizedTypeReference.class))
        ).thenReturn(response);

        List<Entity> result = employeeService.getAllEmployees();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Ted", result.get(0).getEmployee_name());
    }

    @Test
    void testGetAllEmployees_Failure() {
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                isNull(),
                any(ParameterizedTypeReference.class))
        ).thenThrow(new RuntimeException("Server down"));

        List<Entity> result = employeeService.getAllEmployees();
        assertNull(result);
    }

    @Test
    void testSearchEmployeesByName() {
        Entity e1 = new Entity();
        e1.setEmployee_name("Nancy");
        e1.setEmployee_salary(60000);

        Entity e2 = new Entity();
        e2.setEmployee_name("Bob");
        e2.setEmployee_salary(70000);

        EmployeeService spyService = spy(employeeService);
        doReturn(List.of(e1, e2)).when(spyService).getAllEmployees();

        List<Entity> result = spyService.searchEmployeesByName("Nan");
        assertEquals(1, result.size());
        assertEquals("Nancy", result.get(0).getEmployee_name());
    }

    @Test
    void testGetHighestEmployeeSalary() {
        Entity e1 = new Entity();
        e1.setEmployee_name("Nancy");
        e1.setEmployee_salary(60000);

        Entity e2 = new Entity();
        e2.setEmployee_name("Bob");
        e2.setEmployee_salary(80000);

        EmployeeService spyService = spy(employeeService);
        doReturn(List.of(e1, e2)).when(spyService).getAllEmployees();

        Integer salary = spyService.getHighestEmployeeSalary();
        assertEquals(80000, salary);
    }

    @Test
    void testGetTopTenHighestEarningEmployeeNames() {
        Entity e1 = new Entity();
        e1.setEmployee_name("Nancy");
        e1.setEmployee_salary(90000);

        Entity e2 = new Entity();
        e2.setEmployee_name("Bob");
        e2.setEmployee_salary(80000);

        EmployeeService spyService = spy(employeeService);
        doReturn(List.of(e1, e2)).when(spyService).getAllEmployees();

        List<String> names = spyService.getTopTenHighestEarningEmployeeNames();
        assertEquals(List.of("Nancy", "Bob"), names);
    }

    @Test
    void testCreateEmployee_Success() {
        Input input = new Input();
        input.setName("Brian");
        input.setAge(30);
        input.setSalary(50000);
        input.setTitle("Janitor");

        Entity savedEntity = new Entity();
        savedEntity.setEmployee_name("Brian");

        ServerResponseSingle serverResponse = new ServerResponseSingle();
        serverResponse.setStatus("Successfully created");
        serverResponse.setData(savedEntity);

        ResponseEntity<ServerResponseSingle> response = new ResponseEntity<>(serverResponse, HttpStatus.OK);

        when(restTemplate.postForEntity(anyString(), eq(input), eq(ServerResponseSingle.class)))
                .thenReturn(response);

        Entity result = employeeService.createEmployee(input);
        assertNotNull(result);
        assertEquals("Brian", result.getEmployee_name());
    }

    @Test
    void testDeleteEmployee_Success() {
        String id = UUID.randomUUID().toString();
        Entity employee = new Entity();
        employee.setEmployee_name("Solid Snake");

        EmployeeService spyService = spy(employeeService);
        doReturn(employee).when(spyService).searchEmployeeById(id);

        ServerResponseDelete deleteResponse = new ServerResponseDelete();
        deleteResponse.setStatus("Successfully deleted");
        deleteResponse.setData(true);

        ResponseEntity<ServerResponseDelete> response = new ResponseEntity<>(deleteResponse, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.DELETE),
                any(HttpEntity.class),
                eq(ServerResponseDelete.class))
        ).thenReturn(response);

        String result = spyService.deleteEmployee(id);
        assertTrue(result.contains("successfully deleted"));
    }
}