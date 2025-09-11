package com.reliaquest.api.service;

import java.util.List;

import com.reliaquest.api.model.Entity;
import com.reliaquest.api.model.Input;

public interface IEmployeeService
{
	List<Entity> getAllEmployees();
	
	List<Entity> searchEmployeesByName(String searchString);
	
	Entity searchEmployeeById(String id);
	
	Integer getHighestEmployeeSalary();
	
	List<String> getTopTenHighestEarningEmployeeNames();
	
	Entity createEmployee(Input newEmployee);
	
	String deleteEmployee(String id);
}
