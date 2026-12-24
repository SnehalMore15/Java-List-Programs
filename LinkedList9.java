package com.collectionframework;

import java.util.LinkedList;

public class LinkedList9 {
	public static void main(String[] args) {

		LinkedList<String> ll = new LinkedList<>();

		ll.add("Java");
		ll.add("Python");
		ll.add("C++");
		ll.add("SQL");

		ll.set(1, "React");

		System.out.println(ll);
	}
}