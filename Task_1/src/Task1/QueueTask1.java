package Task1;

import java.util.LinkedList;
import java.util.Queue;

public class QueueTask1 {
	public static void main(String[] args) {
		Queue<String>Queue_demo = new LinkedList<>();
		Queue_demo.add("Anandi");
		Queue_demo.add("Sanu");
		Queue_demo.add("Bhoomi");
		Queue_demo.add("Piyush");
		Queue_demo.add("darshani");
		
		System.out.println("First Customer: "+ Queue_demo.peek());
		System.out.println(Queue_demo.poll());
		System.out.println(Queue_demo);
	}

}
