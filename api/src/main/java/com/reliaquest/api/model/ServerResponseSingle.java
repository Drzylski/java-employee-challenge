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
public class ServerResponseSingle
{
	private Entity data;
	private String status;
	
	public Entity getData()
	{
		return data;
	}
	
	public void setData(Entity data)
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
