package com.javaintro;

public class SumOfDigit {

	public static void main(String[] args) {
           int rem;
           int sum =0;
           int num=123;
           int temp=num;
           while(num!=0) {
        	   rem=num%10;
        	   sum=sum+rem;
        	   num=num/10;	   
           }
           System.out.print(sum);
	}

}
