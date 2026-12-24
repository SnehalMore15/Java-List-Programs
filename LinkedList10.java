package com.collectionframework;

import java.util.LinkedList;

public class LinkedList10 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);

		System.out.println("Before clear: " + ll);

		ll.clear();

		System.out.println("After clear: " + ll);
	}
}