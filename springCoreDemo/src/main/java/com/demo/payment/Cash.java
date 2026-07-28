package com.demo.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

@Primary
public class Cash implements PaymentService{

	@Override
	public void pay() {
		System.out.println("Pay with Cash");
		
	}
}

