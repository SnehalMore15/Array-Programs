package com.Array;

//Write a program to find the average of elements in a 1D array.

public class Question15 {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 40, 50 };

		int sum = 0;

		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}

		double avg = (double) sum / a.length;

		System.out.println("Average: " + avg);
	}
}
