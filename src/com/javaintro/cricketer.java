package com.javaintro;

public class cricketer {
	static int countryId;
	static String countryName;
	int jersyNo;
	String cricketerName;
	public static void main(String[] args) {
		cricketer rh = new cricketer();
		countryId=91;
		countryName="India";
		System.out.println("******Object 1 Info******");
		rh.jersyNo=45;
		rh.cricketerName="Rohith Sharma";
		System.out.println("countryId:" + countryId);
		System.out.println("countryName:" + countryName);
		System.out.println("JersyNo:"+rh.jersyNo);
		System.out.println("CricketerName:" +rh.cricketerName);	
		System.out.println("**********************************");
		System.out.println("******Object 2 Info******");
		cricketer vk = new cricketer();
		vk.jersyNo=18;
		vk.cricketerName="Virat kohli";
		System.out.println("countryId:" + countryId);
		System.out.println("countryName:" + countryName);
		System.out.println("JersyNo:"+vk.jersyNo);
		System.out.println("CricketerName:" +vk.cricketerName);	
		System.out.print("************************************");
		System.out.println("******Object 3 Info******");
		cricketer Rj = new cricketer();
		Rj.jersyNo= 8;
		Rj.cricketerName="Ravinder Jadeja";
		System.out.println("countryId:" + countryId);
		System.out.println("countryName:" + countryName);
		System.out.println("JersyNo:"+ Rj.jersyNo);
		System.out.println("CricketerName:" +Rj.cricketerName);	
		System.out.println("**********************************");
		System.out.println("******Object 4 Info******");
		cricketer Msd = new cricketer();
		Msd.jersyNo= 8;
		Msd.cricketerName="Mahindar Singh Dhoni";
		System.out.println("countryId:" + countryId);
		System.out.println("countryName:" + countryName);
		System.out.println("JersyNo:"+ Msd.jersyNo);
		System.out.println("CricketerName:" +Msd.cricketerName);	
		System.out.println("**********************************");
		System.out.println("******Object 5 Info******");
		countryId=1;
		countryName="WestIndies";
		cricketer Cg = new cricketer();
		Cg.jersyNo= 333;
		Cg.cricketerName="Chirrs Gayle ";
		System.out.println("countryId:" + countryId);
		System.out.println("countryName:" + countryName);
		System.out.println("JersyNo:"+ Cg.jersyNo);
		System.out.println("CricketerName:" +Cg.cricketerName);	
		System.out.println("**********************************");
	}

}
