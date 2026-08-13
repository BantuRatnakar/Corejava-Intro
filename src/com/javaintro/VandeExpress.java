package com.javaintro;

public class VandeExpress {
	String Pname;
	int age;
	String Source;
	String Destination;
	int noOfTickets;
	static int price =500;
	static int totalTickets=0;
	static String s ="welcome to vande Bharath Express thank you choosing us";
	static String s2="Vande Bharath";
	void Cal() {
		int totalAmount=price*noOfTickets;
		System.out.println("total Price:"+totalAmount);
		System.out.println("your tickets Successfully booked");
		System.out.println("***************************");
	}
	void bookTicket() {
		totalTickets+=noOfTickets;
		
	}
	void displayBookingDetails() {
		System.out.println(s);
		System.out.println("Train Name:"+s2);
		System.out.println("PassengerName:"+Pname);
		System.out.println("PassengerAge:"+ age);
		System.out.println("Source:"+Source);
		System.out.println("Destination:"+Destination);
		System.out.println("No of Tickets:"+noOfTickets);
		
	}
	void ticketCounter() {
		System.out.println("The tickets booked by the all passengers:"+totalTickets);
		int totalAmount=price*totalTickets;
		System.out.println("Total amount collected:" + totalAmount);
	}

	public static void main(String[] args) {
		VandeExpress v = new VandeExpress();
		v.Pname="Ratnakar";
		v.age=22;
		v.Source="Bhadrachalam";
		v.Destination="Hyderabad";
		v.noOfTickets =5;
		v.displayBookingDetails();
		v.Cal();
		v.bookTicket();
		VandeExpress v2 = new VandeExpress();
		v2.Pname="Mouli";
		v2.age=22;
		v2.Source="Rajamundry";
		v2.Destination="Hyderabad";
		v2.noOfTickets =3;
		v2.displayBookingDetails();
		v2.Cal();
		v2.bookTicket();
		v2.ticketCounter();
	}

}
