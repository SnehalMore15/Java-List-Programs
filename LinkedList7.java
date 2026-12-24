package com.collectionframework;

import java.util.LinkedList;

public class LinkedList7 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);

		System.out.println("First Element: " + ll.getFirst());
		System.out.println("Last Element: " + ll.getLast());
	}
}