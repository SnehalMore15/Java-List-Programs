package com.collectionframework;

//Write a Java program to remove duplicate elements from a List.

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(20);
		list.add(40);
		list.add(10);
		list.add(50);

		System.out.println("Original List: " + list);

		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>(list);

		list.clear();

		list.addAll(set);

		System.out.println("After Removing Duplicates: " + list);
	}

}
