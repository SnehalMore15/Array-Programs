package com.Array;

//Write a program to check whether a given number exists in the array or not.

public class Question8 {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int num = 30;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == num) {
				System.out.println("exist");
				return;
			}
		}
		System.out.println("Not exist");
	}
}

//import java.util.Scanner;
//public class Question8 {
// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int[] arr = {10, 20, 30, 40, 50};
//     System.out.println("Enter number to search:");
//     int num = sc.nextInt();
//     boolean found = false;
//     for (int i = 0; i < arr.length; i++) {
//         if (arr[i] == num) {
//             found = true;
//             break;
//         }
//     }
//     if (found) {
//         System.out.println("Number exist");
//     } else {
//         System.out.println("Number Not exist");
//     }
//     sc.close();
// }
//}