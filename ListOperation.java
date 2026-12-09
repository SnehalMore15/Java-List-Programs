package com.collectionframework;

//Write a Java program to add, update and remove elements from a List.

import java.util.ArrayList;

public class ListOperation {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		System.out.println("Original List: " + list);

		list.add(60);
		System.out.println("After Adding: " + list);

		list.set(2, 35);
		System.out.println("After Updating: " + list);

		list.remove(3);
		System.out.println("After Removing: " + list);
	}
}
