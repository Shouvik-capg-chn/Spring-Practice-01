package com.projects.spring.spring_01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component("corolla")
//public class Corolla implements Car
//{
////	@Autowired
////	Engine v6engine;
//
//	@Override
//	public String specs()
//	{
//		return "Sedan From Toyota";
//		//return "Corolla Car with" + v6engine.engineType();
//	}
//	
//}

@Component
public class Corolla implements Car
{
	//v8Engine is the name defined by Spring IOC container for V8Engine class
	//because of the @Component annotation
	@Autowired
	Engine v8Engine;
	@Override
	public String specs()
	{
		return "Corolla Car with " + v8Engine.engineType();
	}
}
