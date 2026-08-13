package com.javaintro;
public class Pencil {
	static int user_amt=100;
	static void pencil() {
		  int P_cost= 7;
		   int nop=4;
		   System.out.println("no of pencils he wants to buy  "+ nop +" which costs " +(P_cost * nop));
		   int amt=(P_cost * nop);
		   int bal = user_amt -amt;
		   System.out.print("The remaing  balance amount after buying pencils:" + bal);
	}
   public static void main(String[] sunil) {
	  	  pencil();
   }
}
