package com.collectionframework;

import java.util.LinkedList;

public class ArrayList3 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);

		System.out.println("Before removing: " + ll);

		ll.removeFirst();
		ll.removeLast();

		System.out.println("After removing: " + ll);
	}
}
