package springBeanLifeCycle;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component("userBean") // we can change bean name
public class UserService implements BeanNameAware{

	public UserService() {
		// TODO Auto-generated constructor stub
	System.out.println("User Service Constructor called !");
	}

	@Override
	public void setBeanName(String name) {
		// TODO Auto-generated method stub
		System.out.println("This bean name is "+ name);	// name = userBean
		
	}
}// callback methods

