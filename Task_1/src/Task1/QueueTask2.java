package Task1;
import java.util.LinkedList;
import java.util.Queue;

public class QueueTask2 {
public static void main(String[] args) {
	Queue<String>QueueTask2 = new LinkedList<>();
	QueueTask2.add("Anandi");
	QueueTask2.add("sanu");
	QueueTask2.add("bhoomi");
	QueueTask2.add("darshani");
	QueueTask2.add("kalyani");
	
	System.out.println("Total no. of passenger :"+ QueueTask2.size());
	System.out.println(QueueTask2.poll());
	System.out.println(QueueTask2);
}
}
