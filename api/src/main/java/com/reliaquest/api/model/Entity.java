package com.reliaquest.api.model;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Component
public class Entity
{
	private UUID id;
    private String employee_name;
    private Integer employee_salary;
    private Integer employee_age;
    private String employee_title;
    private String employee_email;
    
	public UUID getId()
	{
		return id;
	}
	public void setId(UUID id)
	{
		this.id = id;
	}
	public String getEmployee_name()
	{
		return employee_name;
	}
	public void setEmployee_name(String employee_name)
	{
		this.employee_name = employee_name;
	}
	public Integer getEmployee_salary()
	{
		return employee_salary;
	}
	public void setEmployee_salary(Integer employee_salary)
	{
		this.employee_salary = employee_salary;
	}
	public Integer getEmployee_age()
	{
		return employee_age;
	}
	public void setEmployee_age(Integer employee_age)
	{
		this.employee_age = employee_age;
	}
	public String getEmployee_title()
	{
		return employee_title;
	}
	public void setEmployee_title(String employee_title)
	{
		this.employee_title = employee_title;
	}
	public String getEmployee_email()
	{
		return employee_email;
	}
	public void setEmployee_email(String employee_email)
	{
		this.employee_email = employee_email;
	}
    
	
    
    
    
}
