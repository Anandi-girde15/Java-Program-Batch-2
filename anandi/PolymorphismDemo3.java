package com.anandi;
 //method overloading
class AreaCalculator{
	public void area(int side ) {
			System.out.println("Area of square :" + side*side);
	}
	public void area(int length, int breadth) {
		System.out.println("Area of rectangle : " + length*breadth);
	}
}

public class PolymorphismDemo3 {
public static void main(String[] args) {
	AreaCalculator a = new AreaCalculator();
	a.area(10);
	a.area(40, 10);
}
	
}
