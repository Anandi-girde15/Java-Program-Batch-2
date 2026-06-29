package Task1;

public class Employee {
	String name;
	int salary;
	Employee(){
		System.out.println("Default employee");
	}
	Employee(String name){
		this.name = name;
		System.out.println("Employee Name:" + name);
	}
	Employee(String name, int salary){
		this.name= name;
		this.salary=salary;
		System.out.println("Employee name:"+ name);
		System.out.println("Salary:"+ salary);	
	}
	public static void main(String[] args) {
	Employee e1=new Employee();
	System.out.println();
	Employee e2=new Employee("sohil");
	System.out.println();
	Employee e3= new Employee("sohil",50000);
	}

}
