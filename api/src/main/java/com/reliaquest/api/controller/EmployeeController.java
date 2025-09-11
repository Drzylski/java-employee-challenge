package com.reliaquest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.reliaquest.api.model.Entity;
import com.reliaquest.api.model.Input;
import com.reliaquest.api.service.EmployeeService;

/*
 * EmployeeController
 *
 * Description: Contains endpoints for accessing employee information.
 * 
 * @baseUrl /
 */

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class EmployeeController implements IEmployeeController<Entity, Input>
{
	
	@Autowired
    private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService)
    {
        super();
        this.employeeService = employeeService;
    }
	
	/**
     * Gets all employees
     *
     * @url /
     * @return HTTP response 200 with available data on success, HTTP 404 not found on error.
     */
	 @GetMapping()
	    public ResponseEntity<List<Entity>> getAllEmployees(){
		 
		 List <Entity> employees = employeeService.getAllEmployees();
		 
		 //http 200
		 if(employees != null) return new ResponseEntity <List<Entity>> (employees, HttpStatus.OK);
		 //http 404
		 else return new ResponseEntity <List<Entity>> (employees, HttpStatus.NOT_FOUND);	 
	 }

	 
	 	/**
	     * Gets all employees matched completely or partially by a search string
	     *
	     * @url /search/{searchString}
	     * @return HTTP response 200 with available data on success, HTTP 404 not found on error.
	     * @param searchString the name of the employee to search for
	     */
	    @GetMapping("/search/{searchString}")
	    public ResponseEntity<List<Entity>> getEmployeesByNameSearch(@PathVariable String searchString){
	    	
	    	 List <Entity> employees = employeeService.searchEmployeesByName(searchString);
			 
			 //http 200
			 if(employees != null) return new ResponseEntity <List<Entity>> (employees, HttpStatus.OK);
			 //http 404
			 else return new ResponseEntity <List<Entity>> (employees, HttpStatus.NOT_FOUND);	
	    }
	    

	    /**
	     * Get employee by id
	     *
	     * @url /{id}
	     * @return HTTP response 200 with available data on success, HTTP 404 not found on error.
	     * @param id the id of the employee to search for
	     */
	    @GetMapping("/{id}")
	    public ResponseEntity<Entity> getEmployeeById(@PathVariable String id){
	    	
	    	Entity employee = employeeService.searchEmployeeById(id);
	    	
	    	//http 200
			 if(employee != null) return new ResponseEntity <Entity> (employee, HttpStatus.OK);
			 //http 404
			 else return new ResponseEntity <Entity> (employee, HttpStatus.NOT_FOUND);
	    }

	    
	    /**
	     * Get highest employee salary
	     *
	     * @url /highestSalary
	     * @return HTTP response 200 with available data on success, HTTP 404 not found on error.
	     */
	    @GetMapping("/highestSalary")
	    public ResponseEntity<Integer> getHighestSalaryOfEmployees(){
	    	
	    	Integer salary = employeeService.getHighestEmployeeSalary();
	    	
	    	//http 200
			 if(salary != -1) return new ResponseEntity <Integer> (salary, HttpStatus.OK);
			 //http 404
			 else return new ResponseEntity <Integer> (salary, HttpStatus.NOT_FOUND);
	    }

	    /**
	     * Get top ten highest earning employee names
	     *
	     * @url /topTenHighestEarningEmployeeNames
	     * @return HTTP response 200 with available data on success, HTTP 404 not found on error.
	     */
	    @GetMapping("/topTenHighestEarningEmployeeNames")
	    public ResponseEntity<List<String>> getTopTenHighestEarningEmployeeNames(){
	    	
	    	List <String> highestEarners = employeeService.getTopTenHighestEarningEmployeeNames();
			 
			 //http 200
			 if(highestEarners != null) return new ResponseEntity <List<String>> (highestEarners, HttpStatus.OK);
			 //http 404
			 else return new ResponseEntity <List<String>> (highestEarners, HttpStatus.NOT_FOUND);	
	    }

	    /**
	     * Create new employee
	     *
	     * @url / (POST)
	     * @return HTTP response 201 with available data on success, HTTP 400 bad request on error.
	     */
	    @PostMapping()
	    public ResponseEntity<Entity> createEmployee(@RequestBody Input employeeInput){
	    	
	    	Entity newEmployee = employeeService.createEmployee(employeeInput);
	    	
	    	//http 201
			 if(newEmployee != null) return new ResponseEntity <Entity> (newEmployee, HttpStatus.CREATED);
			 //http 400
			 else return new ResponseEntity <Entity> (newEmployee, HttpStatus.BAD_REQUEST);	
	    }

	    /**
	     * delete employee
	     *
	     * @url / (Delete)
	     * @return HTTP response 200 with available data on success, HTTP 400 bad request on error.
	     * @param id The id of the employee to delete
	     */
	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteEmployeeById(@PathVariable String id){
	    	
	    	String message = employeeService.deleteEmployee(id);
	    	
	    	//http 200
			 if(message != null && !message.contains("Error")) return new ResponseEntity <String> (message, HttpStatus.OK);
			 //http 400
			 else return new ResponseEntity <String> (message, HttpStatus.BAD_REQUEST);	
	    }
}
