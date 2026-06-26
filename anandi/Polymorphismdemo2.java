package com.anandi;

//method overiding
class Women{
	void work() {
		System.out.println("women is working");
	}
}
class Teacher extends Women {
 void work() {
	 System.out.println("Women is teaching !");
  }
	
 }

public class Polymorphismdemo2 {
	public static void main(String[] args) {
		Women w = new Women();
		w.work();
		Teacher t = new Teacher();
		t.work();
	}

}
