package com.anandi;

//Single Inheritance
class Dad{
	public void car() {
		System.out.println("BMW");
	}
}
public class Child extends Dad{
	public static void main(String[] args) {
		Child Anandi = new Child();
		Anandi.car();
	}

}
