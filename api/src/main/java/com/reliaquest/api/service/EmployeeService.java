package com.reliaquest.api.service;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.Comparator;

/*
 * EmployeeService
 *
 */

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.GsonJsonParser;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.reliaquest.api.model.DeleteInput;
import com.reliaquest.api.model.Entity;
import com.reliaquest.api.model.Input;
import com.reliaquest.api.model.ServerResponse;
import com.reliaquest.api.model.ServerResponseDelete;
import com.reliaquest.api.model.ServerResponseSingle;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeService implements IEmployeeService
{
	final static Logger logger = LoggerFactory.getLogger(EmployeeService.class); //Not sure why these annotations are not working
	
	@Autowired
	private final RestTemplate restTemplate;
	
	public EmployeeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
	
	//Gets a list of all employees
	public List<Entity> getAllEmployees()
	{
		List<Entity> employees = null;
		
		//Server url
		final String url = "http://localhost:8112/api/v1/employee";
		
		//Attempt request to get all employees
		try {
		
			ResponseEntity<ServerResponse> response = restTemplate.exchange(
				    url,
				    HttpMethod.GET,
				    null,
				    new ParameterizedTypeReference<ServerResponse>(){});
			
			
			ServerResponse serverResponse = response.getBody();
			
			//Check that status is ok. 
			if(response.getBody().getStatus() == null || !response.getBody().getStatus().contains("Successfully ")) {
				throw new RuntimeException("Employees not retreived");
			}
			
			//Get list of employees from data
			employees = serverResponse.getData();
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error retreiving list of employees", e);
		}
	    
		return employees;
	}
	
	//Gets a list of all employees whose names match a search string
	public List<Entity> searchEmployeesByName(String searchString){
		
		List<Entity> searchedEmployees = null;
		List<Entity> allEmployees = null;
		
		//get all employees
		allEmployees = getAllEmployees();
		
		try {
		
		//Filter employees based on search string
		searchedEmployees = allEmployees.stream()
			    .filter(e -> e.getEmployee_name().toLowerCase().contains(searchString.toLowerCase()))
			    .collect(Collectors.toList());
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error searching for employees by name!!", e);
		}
		
		return searchedEmployees;
	}
	
	//Returns employee by id
	public Entity searchEmployeeById(String id){
		
		Entity employee = null;
		
		//Create uuid
		UUID uuid = UUID.fromString(id);
		
		//Server url
		final String url = "http://localhost:8112/api/v1/employee/"+uuid;
		
		//Attempt request to get employee by id
		try {
		
			ResponseEntity<ServerResponseSingle> response = restTemplate.exchange(
				    url,
				    HttpMethod.GET,
				    null,
				    new ParameterizedTypeReference<ServerResponseSingle>(){});			
			
			ServerResponseSingle serverResponse = response.getBody();
			
			//Check that status is ok. 
			if(response.getBody().getStatus() == null || !response.getBody().getStatus().contains("Successfully ")) {
				throw new RuntimeException("Employee not found by id");
			}
			
			//Get employee from data
			employee = serverResponse.getData();
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Employee not found by id: " + id, e);
		}
		
		return employee;
	}
	
	//Returns highest employee salary
	public Integer getHighestEmployeeSalary() {
		
		Integer salary = -1;
		
		List<Entity> allEmployees = new ArrayList<Entity>();
		
		//get all employees
		allEmployees = getAllEmployees();
		
		try {
		
		//Filter employees based on highest salary
		Optional<Entity> highestEarner = allEmployees.stream()
			    .max(Comparator.comparingInt(Entity::getEmployee_salary));
		
		salary = highestEarner.get().getEmployee_salary();
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error finding highest salary", e);
		}
		
		return salary;
	}
	
	//Gets top 10 highest earning employee names
	public List<String> getTopTenHighestEarningEmployeeNames(){
		
		List<String> highestEarners = null;
		List<Entity> allEmployees = new ArrayList<Entity>();
		
		//get all employees
		allEmployees = getAllEmployees();
		
		try {
		
		//Filter employees based on highest salary
		highestEarners = allEmployees.stream()
			    .sorted(Comparator.comparingInt(Entity::getEmployee_salary).reversed())
			    .map(Entity::getEmployee_name)
			    .limit(10)
			    .toList();
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error retreiving top 10 highest earners", e);
		}
		
		return highestEarners;
	}
	
	//Creates new employee
	public Entity createEmployee(Input newEmployee) {
		Entity employee = null;
		
		//Server url
		final String url = "http://localhost:8112/api/v1/employee";
		
		//Check input
		//Name
		if(newEmployee.getName() == null || newEmployee.getName().isBlank()) logger.error("Name is missing or blank");
		//Salary
		if(newEmployee.getSalary() == null || newEmployee.getSalary() < 0 ) logger.error("Salary is missing or negative");
		//Age
		if(newEmployee.getAge() == null || newEmployee.getAge() > 75 || newEmployee.getAge() < 16) logger.error("Age is missing or outside the range of 16 to 75");
		//Title
		if(newEmployee.getTitle() == null || newEmployee.getTitle().isBlank()) logger.error("Title is missing or blank");
		
		//Attempt request to create employee
		try {
		
			ResponseEntity<ServerResponseSingle> response = restTemplate.postForEntity(url, newEmployee, ServerResponseSingle.class);
				
			ServerResponseSingle serverResponse = response.getBody();
			
			//Check that status is ok. 
			if(response.getBody().getStatus() == null || !response.getBody().getStatus().contains("Successfully ")) {
				throw new RuntimeException("Employee not created");
			}
			
			//Get newly created employee
			employee = serverResponse.getData();
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error creating new employee", e);
		}
		
		return employee;
	}
	
	//Deletes an employee
	public String deleteEmployee(String id) {
		String message = null;
		Boolean success = false;
		DeleteInput employeeName = new DeleteInput();
		
		//Server url
		final String url = "http://localhost:8112/api/v1/employee";
		
		//Attempt request to delete employee
		try {
			
			//We receive an id, but we need a name. 
			Entity employee = searchEmployeeById(id);
			//employeeName.setName(employee.getEmployee_name());
			
			//Create request headers
		    HttpHeaders headers = new HttpHeaders();
		    
		    headers.setContentType(MediaType.APPLICATION_JSON);
		 
		    //Manually create json body
		    String body = "{\"name\": \""+employee.getEmployee_name()+"\"}";
		   
		    // Create HttpEntity with body and headers
		    HttpEntity<String> httpEntity = new HttpEntity<String>(body, headers);
			
			ResponseEntity<ServerResponseDelete> response = restTemplate.exchange(
				    url,
				    HttpMethod.DELETE,
				    httpEntity,
				    ServerResponseDelete.class);
		
			ServerResponseDelete serverResponse = response.getBody();
			
			//Get status
			success = serverResponse.getData();
			
			//Check that status is ok. 
			if(response.getBody().getStatus() == null || !response.getBody().getStatus().contains("Successfully ") || !success) {
				throw new RuntimeException("Employee not deleted");
			}
			
			message = "Employee successfully deleted with id "+id;
			
		}
		catch(Exception e)
		{
			//Log error if it exists
			logger.error("Error deleting employee with id "+id, e);
			message = "Error deleting employee with id "+id;
		}
		
		return message;
	}
}
