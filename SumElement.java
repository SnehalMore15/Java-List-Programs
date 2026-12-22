package com.collectionframework;

import java.util.ArrayList;

public class SumElement {
	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		int sum = 0;

		for (Integer num : al) {
			sum = sum + num;
		}

		System.out.println("Sum of elements: " + sum);
	}
}