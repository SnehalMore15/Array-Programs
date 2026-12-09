package com.Array;

//Check Whether a 1D Array is a Palindrome
public class Question30 {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 20, 10 };

		int start = 0;
		int end = a.length - 1;

		boolean palindrome = true;

		while (start < end) {
			if (a[start] != a[end]) {
				palindrome = false;
				break;
			}

			start++;
			end--;
		}

		if (palindrome) {
			System.out.println("Palindrome Array");
		} else {
			System.out.println("Not Palindrome Array");
		}
	}
}
