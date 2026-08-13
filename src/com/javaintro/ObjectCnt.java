package com.javaintro;

public class ObjectCnt {
	static int num=0;
	{
		num=num+1;
	}
	
	public static void main(String[] args) {
		ObjectCnt var = new ObjectCnt();
		ObjectCnt var2 = new ObjectCnt();
		ObjectCnt var3 = new ObjectCnt();
		System.out.print(num);
	}

}
