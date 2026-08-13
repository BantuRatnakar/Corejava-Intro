package com.javaintro;
import java.util.*;
public class Sample {
	Integer Sid;
	String S;
	String G;
	String B;
	String c;
	void s() {
		System.out.println("Student Id:"+Sid);
		System.out.println("Student Name:"+S);
		System.out.println("Student Gender:"+G);
		System.out.println("Student Branch:"+B);
		System.out.println("Student CollegeName:"+ c);  
		System.out.println("***************************************");
	}
	public static void main(String args[]) {
		Sample s =new Sample();
		 s.Sid=101;
		 s.S="Aditya";
		 s.G="Male";
		 s.B="Java";
		 s.c="Vcube";
		 Sample s2 =new Sample();
		 s2.Sid=102;
		 s2.S="Sunil";
		 s2.G="Male";
		 s2.B="Java";
		 s2.c="Vcube";
		 s.s();
		 s2.s();
		 
	}

}
