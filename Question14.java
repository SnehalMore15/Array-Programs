package com.Array;

//Write a program to find the sum of all elements in a 1D array.

public class Question14 {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 40, 50 };

		int sum = 0;

		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}

		System.out.println("Sum: " + sum);
	}
}
