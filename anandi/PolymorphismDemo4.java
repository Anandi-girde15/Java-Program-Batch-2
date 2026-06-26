package com.anandi;
//method overiding 
//we have to extend the class

class Employee_s{
	public void work() {
		System.out.println("Parent class work method");
	}
	
}
class Developer extends Employee_s{
	public void work() {
		System.out.println("Child class work method");
		super.work();
		
	}
}


public class PolymorphismDemo4 {
public static void main(String[] args) {
	//Employee e = new Employee();
	//e.work();
	Developer d = new Developer();
	d.work();
}
}
