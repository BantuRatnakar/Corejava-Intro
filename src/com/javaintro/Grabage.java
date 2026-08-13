package com.javaintro;

public class Grabage {
	 static void Method() {
		Grabage g4 = new Grabage();
	}

	public static void main(String []Args) {
		Grabage g = new Grabage();
		Grabage g2 = new Grabage();
		Grabage g3 = new Grabage();
		new Grabage();
		Method();
		g=null;
		g2=null;
		g3=g2;
		System.gc();
	    }

	        protected void finalize() throws Throwable {
			System.out.println("finalize block called");
		}

}
