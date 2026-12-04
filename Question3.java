package com.Array;
//Write a program to find the sum of all elements in an integer  array.

public class Question3 {
	public static void main(String[] args) {

		int arr[] = { 34, 54, 12, 67, 54 };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			sum = sum + arr[i];

		}

		System.out.println("Sum = " + sum);

	}

}
