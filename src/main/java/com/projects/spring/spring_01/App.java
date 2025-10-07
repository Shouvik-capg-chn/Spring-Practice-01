package com.projects.spring.spring_01;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	//First Way
		
//		Car swift =  new Swift();
//		Car corolla = new Corolla();
//		
//		System.out.println(swift.specs());
//		System.out.println(corolla.specs());
//		
//		//Second Way
//		
//		Car myCar = new Swift();
//		System.out.println(myCar.specs());
		
		//Third Way
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Car myCar1 = context.getBean("corolla" , Car.class);
		
		System.out.println(myCar1.specs());context.close();
    }
}
