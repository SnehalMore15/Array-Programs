package com.Array;

//Write a program to print array elements in reverse order.

public class Question9 {
	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i]);
		}
	}
}