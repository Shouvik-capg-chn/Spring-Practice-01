package com.projects.spring.spring_01;

import org.springframework.stereotype.Component;

@Component
public class V8Engine implements Engine
{
	@Override
	public String engineType()
	{
		return "V8 Engine";
	}
	

}
