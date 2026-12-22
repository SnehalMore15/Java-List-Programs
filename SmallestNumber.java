package com.collectionframework;

import java.util.ArrayList;

public class SmallestNumber {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(25);
		al.add(80);
		al.add(15);
		al.add(95);
		al.add(40);

		int min = al.get(0);

		for (Integer num : al) {
			if (num < min) {
				min = num;
			}
		}

		System.out.println("Smallest number: " + min);
	}
}