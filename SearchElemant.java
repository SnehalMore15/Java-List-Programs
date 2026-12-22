package com.collectionframework;

import java.util.ArrayList;

public class SearchElemant {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		if (al.contains(30)) {
			System.out.println("Element found");
		} else {
			System.out.println("Element not found");
		}
	}
}