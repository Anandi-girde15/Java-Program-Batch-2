package Task1;
import java.util.*;
public class NumberChecker {
	void checkEvenOdd(int num) {
		if(num % 2==0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}
	
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter:");
		int num = sc.nextInt();
		NumberChecker obj = new NumberChecker();
		obj.checkEvenOdd(num);
	}

}
