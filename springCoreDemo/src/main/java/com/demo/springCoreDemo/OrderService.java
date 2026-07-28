package com.demo.springCoreDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.demo.payment.PaymentService;

@Component
public class OrderService {

			// field injection
	private PaymentService paymentService;
	

	@Autowired					//Construction Injection
	public OrderService(@Qualifier("upi")
			PaymentService paymentService ) {
		this.paymentService = paymentService;
	}
	
//	@Autowired			//setter injection
//	public void setPaymentService(PaymentService paymentService) {
//		
//		this.paymentService= paymentService;
//	}
	
		public void orderPlace() {
		paymentService.pay();
		System.out.println("order placed!");
	}
}
