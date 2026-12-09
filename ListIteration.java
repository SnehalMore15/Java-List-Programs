package com.collectionframework;

//Write a Java program to iterate a List using for-each loop.

import java.util.ArrayList;

public class ListIteration {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);

		for (int num : list) {
			System.out.println(num);
		}
	}
}
