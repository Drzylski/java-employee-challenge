package com.reliaquest.api.model;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Component
public class ServerResponse //Should probably use some generic type for these responses data, but had issues with data trying that
{
	private List<Entity> data;
	private String status;
	
	public List<Entity> getData()
	{
		return data;
	}
	
	public void setData(List<Entity> data)
	{
		this.data = data;
	}
	
	public String getStatus()
	{
		return status;
	}
	
	public void setStatus(String status)
	{
		this.status = status;
	}
	
	
}
