package com.collectionframework;

// Convert a List into an Array and print the array elements.

import java.util.ArrayList;

public class ListToArray {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		Integer[] arr = list.toArray(new Integer[0]);

		System.out.println("Array Elements:");

		for (int num : arr) {
			System.out.println(num);
		}
	}
}
