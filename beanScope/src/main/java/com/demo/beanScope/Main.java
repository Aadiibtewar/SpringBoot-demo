package com.demo.beanScope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		OrderService orderService = context.getBean(OrderService.class);
		orderService.orderPlace();
		
		OrderService orderService2 =context.getBean(OrderService.class);
		orderService2.orderPlace();
		
		System.out.println("Ref of orderService : "+orderService+"\nRef of orderService2 : "+orderService2);
		
		//Ref of orderService : com.demo.beanScope.OrderService@72cde7cc
		//Ref of orderService2 : com.demo.beanScope.OrderService@72cde7cc
		
		System.out.println(orderService==orderService2); 		// true
		
		// what if we created object with new keyword
		
		OrderService orderService3 = new OrderService();
		
		System.out.print("object comparision with new keyword and IOC conatainer: ");
		System.out.println(  orderService==orderService3); // false becouse new keyword always create new object every timeS
		
		// spring IOC not created 2 differrent object it just create reference we know == compare reference
	
	
		Car car = context.getBean(Car.class);
		car.start();
		
		
		Car car2 = context.getBean(Car.class);
		
		car2.start();
		
		System.out.println(car==car2); 	// false
		System.out.println(car +" : car &  "+car2); 	//com.demo.beanScope.Car@5fd4f8f5 : car &  com.demo.beanScope.Car@696da30b
	
		
		
		
	}
}
