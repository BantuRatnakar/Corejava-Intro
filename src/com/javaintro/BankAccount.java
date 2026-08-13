package com.javaintro;

public class BankAccount {
	static String bankname;
	int AccNumBal=12000;
	int Amount;
	
	void deposit() {
		AccNumBal += Amount;
		System.out.println("AccBal after deposit:"+ AccNumBal);
	}
	void withhdraw() {
		AccNumBal -= Amount;
		System.out.println("AccBal afer withdrawn:"+ AccNumBal);
	}
	void checkBal() {
		System.out.println("Available Balance:" +AccNumBal);
	}

	public static void main(String[] args) {
          BankAccount b = new BankAccount();
          b.Amount=1200;
          b.deposit();
          b.Amount=7000;
          b.withhdraw();
          b.checkBal();
          
	}

}
