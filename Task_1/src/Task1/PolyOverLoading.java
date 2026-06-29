package Task1;

public class PolyOverLoading {
	void area(int side) {
		int squareArea = side*side;
		System.out.println("Area of square=" +squareArea);
	}
	void area(int length, int breadth) {
		int rectangleArea=length*breadth;
		System.out.println("Area of rectangle is ="+ rectangleArea);
	}
	public static void main(String[] args) {
		PolyOverLoading obj= new PolyOverLoading();
		obj.area(5);
		obj.area(10,5);
	}
}

	
