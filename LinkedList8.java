package com.collectionframework;

import java.util.LinkedList;

public class LinkedList8 {
	public static void main(String[] args) {

		LinkedList<String> ll = new LinkedList<>();

		ll.add("Red");
		ll.add("Blue");
		ll.add("Green");
		ll.add("Yellow");

		System.out.println(ll.get(2));
	}
}