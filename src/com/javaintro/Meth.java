package com.javaintro;
     
public class Meth {
	static Meth m = new Meth();
	static void method1() {
		System.out.println("m1 called");
		method2();
		}
	static void method2() {
		System.out.println("m2 called");
		m.method3();
	}
	void method3() {
		System.out.println("m3 called");
	}
	void method4() {
		System.out.print("m3 called");
		m.method3();
	}
	

	public static void main(String[] args) {
		System.out.println("Main method started!");
		method1();
		System.out.println("Main method Ended!");
	}

}
