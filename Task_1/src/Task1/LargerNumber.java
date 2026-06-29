package Task1;

public class LargerNumber {
	int findLargest(int a,int b) {
		if(a>b) {
			return a;
		}else {
			return b;
		}
	}
	public static void main(String[] args) {
		LargerNumber obj = new LargerNumber();
		int result = obj.findLargest(10, 20);
		System.out.println("Largest Number is :"+ result);
	}

}
