package com.demo.springCoreDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//    	PaymentService paymentService = new PaymentService();
//    	OrderService orderService = new OrderService(paymentService);
//    	orderService.orderPlace();
    	
    	ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
    	
    	OrderService orderService = context.getBean(OrderService.class);
    	orderService.orderPlace();
    	
//    	PaymentService paymentService = context.getBean(PaymentService.class);
//    	paymentService.pay();//instead of using this we can use @Autowire to inject object where we need
    	
    	
    	
    }
}
