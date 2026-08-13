package com.javaintro;

public class IOI {
	 IOI ref;
       public void finalize() throws Throwable{
    	   System.out.println("finalize block called") ;
    	   }
	public static void main(String[] args) {
		IOI I1 = new IOI();
		IOI I2 = new IOI();
		I1.ref=I2;
		I2.ref=I1;
		I1=null;
		I2=null;
		System.gc();
	}

}
