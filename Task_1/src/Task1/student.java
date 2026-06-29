package Task1;
class Person{
	String name;
	Person(String name){
		this.name=name;
	}
}
public class student extends Person{
	String Course;
	student(String name,String course){
		super(name);
		this.Course = course;
	}
	void display() {
		System.out.println("Name:"+ name);
		System.out.println("Course:"+ Course);
	}
	public static void main(String[] args) {
		student s = new student("sohil","Java");
		s.display();
	}

}
