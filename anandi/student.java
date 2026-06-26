package com.anandi;

class person{
	String name;
	
	person(String name){
		this.name = name;
		System.out.println("Name: "+ name);
	}
}
public class student extends person{
	String course;
	student(String name, String course){
		super(name);//calling parent constructor
		this.course = course;
		System.out.println("Course: " + course);
	}
public static void main(String[] args) {
	student obj = new student("Sohil", "Java");
	
}
}
