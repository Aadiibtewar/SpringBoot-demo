package com.demo.beanScope;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

	@Bean
	public OrderService orderService() {
		return new OrderService();	// differnt object creates
	}
	
	@Bean
	public OrderService orderService2() {
		return new OrderService();	// different object
	}
}
