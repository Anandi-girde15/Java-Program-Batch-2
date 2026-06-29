package Task1;

import java.util.Stack;

public class Stacktask2 {
	public static void main(String[] args) {
		Stack<String>Plates = new Stack<String>();
		Plates.push("5");
		Plates.push("4");
		Plates.push("3");
		Plates.push("8");
		
		System.out.println("Plates removed:" + Plates.pop());
		System.out.println("Plates removed:" + Plates.pop());
		System.out.println(Plates);
		
	}
}
