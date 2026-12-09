package com.Array;

//Find the Second Largest Element
public class Question27 {

	public static void main(String[] args) {
		int a[] = { 10, 50, 20, 80, 30 };

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}

		int max = a[a.length - 1];
		boolean found = false;
		int second = 0;

		for (int i = a.length - 2; i >= 0; i--) {
			if (a[i] != max) {
				second = a[i];
				found = true;
				break;
			}
		}

		if (found) {
			System.out.println("Second Largest: " + second);
		} else {
			System.out.println("Not Found");
		}
	}
}
