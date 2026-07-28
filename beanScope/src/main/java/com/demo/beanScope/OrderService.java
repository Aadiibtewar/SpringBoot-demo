package com.demo.beanScope;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope	// by default scope is singleton
public class OrderService {

	public OrderService() {
	
		System.out.println("OrderService Object created");
	}
	
	public void orderPlace() {
		System.out.println("Order Placed!");
	}
}
