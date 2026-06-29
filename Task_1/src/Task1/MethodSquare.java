package Task1;

public class MethodSquare {
	int square(int n ) {
		return n*n;
	}
	public static void main(String[] args) {
		MethodSquare obj = new MethodSquare ();
		int result = obj.square(5);
		System.out.println("square of 5 id " + result);
	}

}
