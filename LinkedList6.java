package com.collectionframework;

import java.util.LinkedList;
import java.util.Iterator;

public class LinkedList6 {
	public static void main(String[] args) {

		LinkedList<String> ll = new LinkedList<>();

		ll.add("Java");
		ll.add("Python");
		ll.add("SQL");
		ll.add("HTML");
		ll.add("CSS");

		Iterator<String> itr = ll.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
