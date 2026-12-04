package com.Array;
//Write a program to find the smallest number in an array.

public class Question6 {
	public static void main(String[] args) {
		int arr[] = { 64, 6, 34, 2, 45, 45, 54, 5, 33, };
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];

			}
		}
		System.out.println("Smallest number = " + min);

	}

}
