package com.anandi;

//multiple inheritance
class grandfather{
	public void plot() {
		System.out.println("5 cr");
	}
}
class father extends grandfather{
	public void car() {
		System.out.println("Skoda");
	}
	
}
public class Son extends father {
	public static void main(String[] args) {
		Son sanu = new Son();
		sanu.plot();
		sanu.car();
	}

}
