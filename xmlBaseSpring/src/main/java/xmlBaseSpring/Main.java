package xmlBaseSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.xml.sax.helpers.XMLReaderAdapter;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		
//		OrderService orderService = context.getBean(OrderService.class);	// get bean by type
//		
		
//		OrderService orderService = (OrderService) context.getBean("orderService"); 	//get bean by id
//		
//		OrderService orderService = context.getBean("orderService", OrderService.class); // we can use both also
//		
//		OrderService orderService1 = context.getBean("orderService", OrderService.class); // we can use both also
//		
//		// by default bean scope is singleton so it creates only one bean for a class
//		
//		PaymentService paymentService = (PaymentService) context.getBean("paymentWalaClass");  // we can also get bean by name 
//		PaymentService paymentService2 = (PaymentService) context.getBean("payWalaClass");  // we can give multiple name to beans 
//		
//		paymentService.pay();
//		orderService1.placeOrder();
//		orderService.placeOrder();
		
//		-------------------------------------dependency injection by constructor---------------------------------------------------
		
		OrderService orderService = context.getBean("orderService", OrderService.class);
		
		orderService.placeOrder();
		
//		
		
		Employee employee = context.getBean("employee",Employee.class);
		System.out.println(employee);
		
		
		Student student = context.getBean("student", Student.class);
		
		System.out.println(student);
		student.getPaymentService().pay();
	}
}
