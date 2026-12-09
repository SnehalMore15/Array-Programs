package com.Array;

//Remove Duplicate Elements
public class Question25 {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 20, 40, 10 };

		int b[] = new int[a.length];

		int count = 0;

		for (int i = 0; i < a.length; i++) {
			boolean found = false;

			for (int j = 0; j < count; j++) {
				if (a[i] == b[j]) {
					found = true;
					break;
				}
			}

			if (!found) {
				b[count] = a[i];
				count++;
			}
		}

		for (int i = 0; i < count; i++) {
			System.out.println(b[i]);
		}
	}
}
