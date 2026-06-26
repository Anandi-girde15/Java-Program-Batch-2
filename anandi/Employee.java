package com.anandi;

public class Employee {

	Employee(){
		System.out.println();
	}
	Employee(String name){
		System.out.println("Employee Name :" + name);
	}
	Employee(int age){
		System.out.println("salary :"+ age);
	}
	public static void main(String[] args) {
		Employee obj1 = new Employee();
		Employee obj2 = new Employee("Anandi");
		
		Employee obj3 = new Employee("Anandi");
		Employee obj4 = new Employee(1600000);
		
		
		
 }
}
