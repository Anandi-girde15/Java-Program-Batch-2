package com.anandi;

public class Method {

	public void siri(String name) {//parameter
		System.out.println("hey How are U?");
		System.out.println(name);
	}
	public static void main(String[] args) {
		Method obj =new Method();
		obj.siri("Anandi");//argument
		obj.siri("Anandi");
	}
}
