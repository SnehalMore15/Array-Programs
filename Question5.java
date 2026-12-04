package com.Array;

//Write a program to find the largest number in an array.

public class Question5 {
	public static void main(String[] args) {
		int arr[] = { 85, 67, 2, 78, 3, 45, 56, 34, };

		int max = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];

			}
		}
		System.out.println("Largest number = " + max);

	}

}
