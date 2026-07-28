package xmlBaseSpring;

public class OrderService {
	
	private PaymentService paymentService;
	
	
	public OrderService(PaymentService paymentService) {		//constructor injection
		this.paymentService= paymentService;
	}
	public void placeOrder() {
		paymentService.pay();
		System.out.println("Order placed!");
	}
}
