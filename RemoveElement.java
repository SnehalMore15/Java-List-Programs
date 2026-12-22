package com.collectionframework;

import java.util.ArrayList;

public class RemoveElement {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		System.out.println("Before removing: " + al);

		al.remove(2);

		System.out.println("After removing: " + al);
	}
}