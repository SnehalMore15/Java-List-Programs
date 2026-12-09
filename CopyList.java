package com.collectionframework;

//Write a Java program to copy all elements from one List to another List.

import java.util.ArrayList;

public class CopyList {
	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<Integer>();

		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		list1.add(50);

		ArrayList<Integer> list2 = new ArrayList<Integer>();

		list2.addAll(list1);

		System.out.println("First List: " + list1);

		System.out.println("Second List: " + list2);
	}
}
