package Task1;

import java.util.ArrayList;

public class Arraydemo2 {
	public static void main(String[] args) {
		ArrayList<Integer>Marks = new ArrayList<Integer>();
		Marks.add(85);
		Marks.add(65);
		Marks.add(55);
		Marks.add(95);
		Marks.add(87);
		System.out.println(Marks);
		
		//to update the marks
		Marks.set(2,75);
		System.out.println(Marks);
	}

}
