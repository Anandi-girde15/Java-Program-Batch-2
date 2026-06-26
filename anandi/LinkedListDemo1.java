package com.anandi;

import java.util.LinkedList;

public class LinkedListDemo1 {
	public static void main(String[] args) {
		LinkedList<String> Stations = new LinkedList<String>();
		Stations.add("Delhi");
		Stations.add("Mumbai");
		Stations.add("Goa");
		Stations.add("Hydrabad");
		Stations.add("Nagpur");
		System.out.println(Stations);
		
		System.out.println("Stations Removed :"+Stations.peek());
        Stations.remove(0);
		System.out.println(Stations);
	}

}
