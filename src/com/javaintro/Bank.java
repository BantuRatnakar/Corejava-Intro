package com.javaintro;

public class Bank {
	static long Accno=399764715;
	{
		Accno=Accno+1;
	}
	String BankName;
	String Accholder;
	double AccBal;
	String ifsccode;
	String Branch;
	public static void main(String[] args) {
	    Bank b = new Bank();
	    System.out.print("*************AccHolder 1 **************");
		b.BankName="StateBank";
		b.Accholder="Ratnakar";
		b.AccBal=1000.0;
		b.ifsccode="SBIN0020584";
		b.Branch ="Cherla";
		System.out.println("BankName:" + b.BankName);
		System.out.println("Accholder:" + b.Accholder);
		System.out.println("AccNo:" + b.Accno);
		System.out.println("AccBal:" + b.AccBal);
		System.out.println("IfscCode:" + b.ifsccode);
		System.out.println("Branch:" + b.BankName);
		System.out.print("*************AccHolder 2 **************");
		Bank b2 = new Bank();
		b2.BankName="StateBank";
		b2.Accholder="Sunil Gavaskar";
		b2.AccBal=2000.0;
		b2.ifsccode="SBIN0020584";
		b2.Branch ="Cherla";
		System.out.println("BankName:" + b2.BankName);
		System.out.println("Accholder:" + b2.Accholder);
		System.out.println("AccNo:" + b2.Accno);
		System.out.println("AccBal:" + b2.AccBal);
		System.out.println("IfscCode:" + b2.ifsccode);
		System.out.println("Branch:" + b2.BankName);
		System.out.print("*************AccHolder 3**************");
		Bank b3 = new Bank();
		b3.BankName="StateBank";
		b3.Accholder="Chandra Mouli";
		b3.AccBal=10000.0;
		b3.ifsccode="SBIN0020584";
		b3.Branch ="Cherla";
		System.out.println("BankName:" + b3.BankName);
		System.out.println("Accholder:" + b3.Accholder);
		System.out.println("AccNo:" + b3.Accno);
		System.out.println("AccBal:" + b3.AccBal);
		System.out.println("IfscCode:" + b3.ifsccode);
		System.out.println("Branch:" + b3.BankName);
	}

}
