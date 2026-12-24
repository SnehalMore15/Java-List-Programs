package com.collectionframework;

import java.util.LinkedList;
import java.util.Collections;

public class ArrayList4 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);

		System.out.println("Before Reverse: " + ll);

		Collections.reverse(ll);

		System.out.println("After Reverse: " + ll);
	}
}
