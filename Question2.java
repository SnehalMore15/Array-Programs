package com.Array;

import java.util.Scanner;

//Create an array of size 5. Take values from user using Scanner and display them.
public class Question2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter 5 numbers:");
		for (int i = 0; i < 5; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("You entered:");
		for (int i = 0; i < 5; i++) {
			System.out.println(arr[i]);
		}
		sc.close();
	}

}
