package xmlBaseSpring;

public class Employee {

	private String name;
	private int age; 
	private char gender;
	
	public Employee(String name, int age, char gender) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", gender=" + gender + "]";
	}
	
}
