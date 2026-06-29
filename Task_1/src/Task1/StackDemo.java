package Task1;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> books = new Stack<String>();
		
		//add books
		books.push("C++");
		books.push("Java");
		books.push("Python");
		System.out.println("Book in Stack:" + books);
		
		//top book
		System.out.println("Top Book:" + books.peek());
		
		//Remove books
		System.out.println("Removed Book:" + books.pop());
		System.out.println("Removed Book:" + books.pop());
		
		//Remaining Books
		System.out.println("Remaining Book:" + books );
		
	}

}
