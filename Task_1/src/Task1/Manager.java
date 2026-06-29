package Task1;
class employee1{
	String employeeName;
	int salary;

employee1(String employeeName, int salary){
	this.employeeName = employeeName;
	this.salary = salary;
}
}

public class Manager extends employee1{
	String department;
	Manager(String employeeName, int salary, String department){
		super(employeeName,salary);
	    this.department= department;
}
void display() {
	System.out.println("Employee Name:"+ employeeName);;
	System.out.println("Salary:"+salary);
	System.out.println("Department:"+ department);
}
public static void main(String[] args) {
	Manager m = new Manager("Sohil",5000,"IT");
	m.display();
}
}

