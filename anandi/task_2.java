package com.anandi;

public class task_2 {
	task_2(){
		System.out.println();
	}
	task_2(String name){
		System.out.println("Name :" + name);
	}
	task_2(int age){
		System.out.println("Age:" + age);
	}
	public static void main(String[] args) {
		task_2 obj = new task_2("Sohil");
		task_2 obj1 = new task_2("25");
		task_2 obj2 = new task_2("Ali");
		task_2 obj3 = new task_2("20");
	}

}
