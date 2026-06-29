package Task1;
class Shape{
	Shape(){
		System.out.println("Shape Constructor");
	}
}

public class Rectangle extends Shape{
	Rectangle(){
		System.out.println("Rectangle constructor");
	}
	public static void main(String[] args) {
		Rectangle r = new Rectangle();
	}

}
