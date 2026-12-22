package com.collectionframework;

//Add elements at the first and last positions in LinkedList.

import java.util.LinkedList;

public class LinkedList2 {
	public static void main(String[] args) {

		LinkedList<Integer> ll = new LinkedList<>();

		ll.add(10);
		ll.add(20);
		ll.add(30);

		ll.addFirst(5);
		ll.addLast(40);

		System.out.println(ll);
	}
}
