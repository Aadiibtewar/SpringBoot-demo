package com.demo.circularDependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

	@Autowired
	private PaymentService paymentService ;
	
//	public OrderService(PaymentService paymentService) {	//Constructor injection
//		this.paymentService = paymentService;
//	}
	
	
	public void orderPlace() {
		
		paymentService.pay();
		
		System.out.println("Order placed!");
	}


	public void orderDetails() {

		System.out.println("Order details");
	}
}
