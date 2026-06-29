package Task1;

import java.util.*;

public class Bonustask {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter marks");
		int marks = sc.nextInt();
		
		if (marks>=90) {
			System.out.println("grade A");
		}else if(marks>=75) {
			System.out.println("grade B");
		}else if(marks>=50) {
			System.out.println("grade C");
		}else {
			System.out.println("Fail");
		}
		}

}
