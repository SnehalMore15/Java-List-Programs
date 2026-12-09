package com.collectionframework;

//Write a Java program to find the size of a List and print the first and last element.

import java.util.ArrayList;

public class ListExample {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		System.out.println("List: " + list);

		System.out.println("Size: " + list.size());

		System.out.println("First Element: " + list.get(0));

		System.out.println("Last Element: " + list.get(list.size() - 1));
	}
}
