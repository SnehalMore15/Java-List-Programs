package com.collectionframework;

//Write a Java program to check whether a given element exists in a List or not.

import java.util.ArrayList;

public class ListSearch {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		int num = 30;

		if (list.contains(num)) {
			System.out.println("Element Found");
		} else {
			System.out.println("Element Not Found");
		}
	}
}
