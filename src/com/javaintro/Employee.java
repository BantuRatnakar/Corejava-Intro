package com.javaintro;

public class Employee {
	String Ename;
	double Msalary;
	double MGST;
	double Mpf;
	double Mnetsal;
	double Agst;
	double Apf;
	double Asal;
	void calMPf()
	{
		Mpf=Msalary*0.02;
	}
	void calGst() {
		MGST=Msalary*0.03;
	}
	void mSalary() {
		Msalary=Msalary-Mpf-MGST;
	}
	void aGst() {
		Agst=MGST*12;
	}
	void aPF() {
		Apf=Mpf*12;
	}
	void calAsal() {
		Asal=Msalary *12;
	}
	void displayEdeatails() {
			System.out.println("Ename:"+ Ename);
			System.out.println("Msalary:"+ Msalary);
			System.out.println("MGST:"+ MGST);
			System.out.println("MPF:"+ Mpf);
			System.out.println("MNetsalary:"+ Mnetsal);
			System.out.println("AST:"+ Agst);
			System.out.println("calASal:"+ Asal);
	}
	public static void main(String[] args) {
		Employee e = new Employee();
		e.Ename="Ratnakar";
		e.Msalary=5000;
		e.calMPf();
		e.calGst();
		e.mSalary();
		e.aGst();
		e.aPF();
		e.calAsal();
		e.displayEdeatails();
	}

}
