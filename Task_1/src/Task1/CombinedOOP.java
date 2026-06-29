package Task1;

public class CombinedOOP {
	private int Rollno;
	private String Name;
	private String Course;
	public int getRollno() {
		return Rollno;
	}
	public void setRollno(int rollno) {
		Rollno = rollno;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getCourse() {
		return Course;
	}
	public void setCourse(String course) {
		Course = course;
	}
	public static void main(String[] args) {
		CombinedOOP c = new CombinedOOP();
		c.setRollno(101);
		c.setName("sohil");
		c.setCourse("Java");
		System.out.println("Roll no:"+c.getRollno());
		System.out.println("Name:"+ c.getName());
		System.out.println("Course:"+c.getCourse());
	}
	
	

}
