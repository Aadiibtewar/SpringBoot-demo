package com.demo.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component

public class Upi implements PaymentService {

	@Override
	public void pay() {
		System.out.println("Pay with UPI payment");
		
	}
	
	
}
