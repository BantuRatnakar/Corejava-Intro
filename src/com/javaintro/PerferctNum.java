package com.javaintro;
import java.util.*;
public class PerferctNum {
	public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter a number:");
     int num =sc.nextInt();
     int temp=num;
     int sum=0;
     for(int i =1;i<=num/2;i++) {
    	     if(num%i == 0) {
    	     	sum+=i;
    	     }
     }
     if(sum == num) {
    	 System.out.print(temp + " is a prefect number");
     }
     else {
    	 System.out.print("not a prefect");
     }
	}
}
