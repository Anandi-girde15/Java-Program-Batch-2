package com.anandi;

class Employee1{
	private int employeeId;
	private String name;
	private int salary;
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
}

public class Encapsulation {
public static void main(String[] args) {
	
Employee1 e = new Employee1();
	e.setEmployeeId(5);
	e.setName("Anandi");
	e.setSalary(100000000);
	
	System.out.println(e.getEmployeeId());
	System.out.println(e.getName());
	System.out.println(e.getSalary());
}
}
