package com.Array;

// Find Maximum Element in a 1D Array
public class Question16 {

	public static void main(String[] args) {
		int a[] = { 10, 50, 20, 80, 30 };

		int max = a[0];

		for (int i = 1; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}

		System.out.println("Maximum Element: " + max);
	}
}
