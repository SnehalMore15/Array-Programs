package com.Array;

//Find the Second Smallest Element
public class Question28 {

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

		int min = a[0];
		boolean found = false;
		int second = 0;

		for (int i = 1; i < a.length; i++) {
			if (a[i] != min) {
				second = a[i];
				found = true;
				break;
			}
		}

		if (found) {
			System.out.println("Second Smallest: " + second);
		} else {
			System.out.println("Not Found");
		}
	}
}
