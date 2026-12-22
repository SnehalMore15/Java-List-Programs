package com.collectionframework;

import java.util.ArrayList;

public class PrintElement {
	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<>();

		al.add("Java");
		al.add("Python");
		al.add("SQL");
		al.add("HTML");
		al.add("CSS");

		for (String language : al) {
			System.out.println(language);
		}
	}
}