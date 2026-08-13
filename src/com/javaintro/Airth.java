package com.javaintro;

public class Airth {
	static Airth m = new Airth();
	static int a = 5;
	static int b = 10;

	static void add() {
		System.out.println("addition of 5 and 10 is:" + (a + b));
		sub();
	}

	static void sub() {
		System.out.println("Sub of 5 and 10 is:" + (a - b));
		m.mul();
	}

	void mul() {
		System.out.println("mul of 5 and 10 is:" + (a * b));
		m.div();
	}

	void div() {
		System.out.println("div of 5 and 10 is:" + (a / b));
	}

	public static void main(String[] args) {
		System.out.println("Main method started!");
		add();
		System.out.println("Main method Ended!");
	}

}
