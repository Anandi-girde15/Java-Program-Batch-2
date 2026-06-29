package Task1;

class Employee2{
	void work() {
		System.out.println("EMployee is Working");
	}
}

public class Developer extends Employee2{
	//override
	void work() {
		System.out.println("Developer is writing code");
	}
	public static void main(String[] args) {
		Employee2 e =new Employee2();
		e.work();
		Developer d = new Developer();
		d.work();
	}

}
