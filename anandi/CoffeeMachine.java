package com.anandi;
//MultiThreading

class BoilWater extends Thread{
	public void run() {
		System.out.println();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Water is Ready");
	}
}
class BoilMilk extends Thread{
	public void run() {
		System.out.println("Boiling Milk");
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println();
	}
	
}
class GrindCoffee extends Thread{
	public void run() {
		System.out.println("Grinding Coffee Bean...");
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Coffee Powder is Ready.\n");
	}
}

public class CoffeeMachine {
	public static void main(String[] args) {
		
		BoilWater water = new BoilWater();
		BoilMilk milk = new BoilMilk();
		GrindCoffee coffee = new GrindCoffee();
		
		water.start();
		
	    try {
	    	water.join();
		} catch (Exception e) {
			e.printStackTrace();
		
		}
	    milk.start();
	    try {
	    	milk.join();
	    } catch(InterruptedException e) {
	    	e.printStackTrace();
	    }
	    coffee.start();
	    
	    try {
			coffee.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	    System.out.println("Coffee is Ready!");
		
	}

}

