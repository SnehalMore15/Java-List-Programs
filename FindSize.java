package com.collectionframework;

import java.util.ArrayList;

public class FindSize {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		System.out.println("Size of ArrayList: " + al.size());
	}
}