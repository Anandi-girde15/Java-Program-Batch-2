
package com.anandi;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> names = new LinkedHashSet<String>();
		
		names.add("Anandi");
		names.add("Bhoomi");
		names.add("Sanu");
		names.add("Harshita");
		names.add("Anandi");
		System.out.println(names);
	}

}

