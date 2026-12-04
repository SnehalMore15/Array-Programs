package com.Array;

//Write a program to count even numbers in an array.

public class Question7 {
	public static void main(String[] args) {
		int arr[] = { 2, 56, 4, 67, 43, 23, 56, 7, 1 };
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				count++;

			}

		}
		System.out.println("count of even numbers = " + count);

	}

}


