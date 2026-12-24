package com.collectionframework;

import java.util.LinkedList;

public class LinkedList5 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);

		if (ll.contains(30)) {
			System.out.println("Element found");
		} else {
			System.out.println("Element not found");
		}
	}
}
