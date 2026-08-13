
package com.javaintro;

import java.util.*;

public class Prime {
	public static void main(String[] args) {
		Scanner var = new Scanner(System.in);
		System.out.println("Enter the start num and end num of the range to find prime numbers");
		System.out.print("Enter the start num:");
		int n = var.nextInt();
		System.out.print("Enter the End num:");
		int m = var.nextInt();
		System.out.print("Prime numbers are:");
		for (int j = n; j <= m; j++) {
			int num = j;
			boolean b = true;
			if (num <= 1) {
				System.out.print("");
			} else {
				for (int i = 2; i * i <= num; i++) {
					if (num % i == 0) {
						b = false;
						break;
					}
				}
				if (b) {
					System.out.print(j + " ");
				}
			}
		}
	}
}
