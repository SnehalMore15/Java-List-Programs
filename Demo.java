package com.collectionframework;

import java.util.ArrayList;

public class Demo {
	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<>();

		al.add("Rahul");
		al.add("Sneha");
		al.add("Priya");
		al.add("Amit");
		al.add("Pooja");

		for (String name : al) {
			System.out.println(name);
		}
	}
}