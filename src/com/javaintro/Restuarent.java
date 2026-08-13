package com.javaintro;

public class Restuarent {
	int tableId;
	int Tseats;
	boolean reserved =true;
	static String ResName="Mehfil";
	void reseveTable() {
		if(reserved) {
			System.out.println("TableNo "+tableId+" reserved for you");
		}
	}
	void CancelReservation() {
		System.out.println("TableNo "+tableId+" cancelation is also available  for you");	
	}
	void displayTableDetails() {
		System.out.println("tableId:"+tableId);
		System.out.println("Tseats:"+Tseats);
		reseveTable();
		ChangedRestuarentName();
		CancelReservation();
		
	}
	void ChangedRestuarentName() {
		ResName="PistaHouse";
	}
	public static void main(String []args) {
		 Restuarent r =new Restuarent();
		 r.tableId=101;
		 r.Tseats=4;
		 r.displayTableDetails();	
	}

}
