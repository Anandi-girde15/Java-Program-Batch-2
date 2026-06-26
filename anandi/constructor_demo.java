package com.anandi;

public class constructor_demo {

	constructor_demo(){
		System.out.println("Hello im student");
	}
	constructor_demo(String name){
		System.out.println("Hello :" + name);
	}
	constructor_demo(int age){
		System.out.println("Age :"+ age);
	}
	public static void main(String[] args) {
		constructor_demo obj1 = new constructor_demo();
		constructor_demo obj2 = new constructor_demo("Anandi");
		constructor_demo obj3 = new constructor_demo(21);
		
		constructor_demo obj4 = new constructor_demo("Sanu");
		constructor_demo obj5 = new constructor_demo(16);
	}
}
