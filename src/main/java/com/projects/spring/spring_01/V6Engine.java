package com.projects.spring.spring_01;
import org.springframework.stereotype.Component;

@Component
public class V6Engine implements Engine
{
	@Override
	public String engineType()
	{
		return "V6 Engine";
	}
}

