package com.projects.spring.spring_01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component("swift")
@Component
public class Swift implements Car
{
	//V6Engine is the name defined by Spring IOC container for V6Engine class
	//because of the @Component annotation
	
	//Engine engine;
	
//	@Autowired
//	public Swift(Engine engine)
//	{
//		this.engine = engine;
//	}
	
	@Autowired
	Engine V6Engine;
//	@Override
//	public String specs()
//	{
//		
//		return "Hatchback from Suzuki";
//	}
	
	@Override
	public String specs()
	{
		return "Swift Car with" + V6Engine.engineType();
	}
	

}
