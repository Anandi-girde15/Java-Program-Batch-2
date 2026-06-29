package Task1;

import java.util.LinkedList;

public class LinkedListDemo2 {
	public static void main(String[] args) {
		LinkedList<String> Mobile = new LinkedList<String>();
		Mobile.add("Iphone");
		Mobile.add("Samsung");
		Mobile.add("Motorola");
		Mobile.add("Oppo");
		System.out.println("Mobile Displayed :" + Mobile.peekFirst()+Mobile.peekLast() );
		
		System.out.println(Mobile);
		
	}

}
