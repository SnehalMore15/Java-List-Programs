package com.collectionframework;

//Write a Java program to sort a List of integers in ascending order.

import java.util.ArrayList;
import java.util.Collections;

public class ListSorting {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(50);
		list.add(10);
		list.add(40);
		list.add(20);
		list.add(30);

		System.out.println("Before Sorting: " + list);

		Collections.sort(list);

		System.out.println("After Sorting: " + list);
	}
}
