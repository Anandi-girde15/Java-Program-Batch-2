package Task1;

public class StudentConstructor {
	String name;
	int age;
	StudentConstructor(String name,int age){
		this.name=name;
		this.age=age;
	}
	void display() {
		System.out.println("Name:" + name);
		System.out.println("Age:" + age);
	}
	public static void main(String[] args) {
		StudentConstructor s1= new StudentConstructor("Sohil",25);
		StudentConstructor s2= new StudentConstructor("Ali", 20);
		s1.display();
		System.out.println();
		s2.display();
	}

}
