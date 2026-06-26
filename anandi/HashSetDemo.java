
package com.anandi;

import java.util.HashSet;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet<String> names = new HashSet<String>();
		
		names.add("Anandi");
		names.add("Bhoomi");
		names.add("Sanu");
		names.add("Harshita");
		names.add("Anandi");
		System.out.println(names);
	}

}
