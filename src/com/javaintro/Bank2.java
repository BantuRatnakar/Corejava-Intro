package com.javaintro;

public class Bank2 {
	static long Accno = 399764714;
	{
		Accno = Accno + 1;
	}
	String BankName;
	String Accholder;
	double AccBal;
	String ifsccode;
	String Branch;

	void show() {
		System.out.print("**********Account details*********");
		System.out.println("BankName:" + BankName);
		System.out.println("Accholder:" +Accholder);
		System.out.println("AccNo:" + Accno);
		System.out.println("AccBal:" + AccBal);
		System.out.println("IfscCode:" + ifsccode);
		System.out.println("Branch:" + Branch);
		System.out.print("**********Account details*********");
	}

	public static void main(String[] args) {
		Bank2 b = new Bank2();
		b.BankName="StateBank";
		b.Accholder="Ratnakar";
		b.AccBal=1000.0;
		b.ifsccode="SBIN0020584";
		b.Branch ="Cherla";
		b.show();
		Bank2 b2 = new Bank2();
		b2.BankName="StateBank";
		b2.Accholder="Aditya";
		b2.AccBal=100000.0;
		b2.ifsccode="SBIN0020584";
		b2.Branch ="Cherla";
		b2.show();
		Bank2 b3 = new Bank2();
		b3.BankName="StateBank";
		b3.Accholder="Mouli";
		b3.AccBal=100000.0;
		b3.ifsccode="SBIN0020584";
		b3.Branch ="Cherla";
		b3.show();
		Bank2 b4 = new Bank2();
		b4.BankName="StateBank";
		b4.Accholder="Sunil";
		b4.AccBal=100000.0;
		b4.ifsccode="SBIN0020584";
		b4.Branch ="Cherla";
		b4.show();
	}

}
