package com.javaintro;

public class courier {
	String customer_Name;
	int courier_Id;
	String source;
	String destination;
	int weight;
	int deliveryAmount;
	static int totalcouriers;
	static int totalweight;
	static int totalAmountCollected;
	static int priceperkg = 100;
	static String s = "Welcome to Quickship Courier!";

	void bookcourier() {
		deliveryAmount = priceperkg * weight;
		totalcouriers++;
		totalweight += weight;
		totalAmountCollected += deliveryAmount;
		System.out.println(s);
		System.out.println("Courier Booked Succesfully!");
	}

	void displayCourierDetatils() {
		System.out.println("customer_Name:" + customer_Name);
		System.out.println("courier_Id:" + courier_Id);
		System.out.println("source:" + source);
		System.out.println("destination:" + destination);
		System.out.println("deliveryAmount:" + deliveryAmount);
		System.out.println("*********************************");
	}

	void displayTodayscollection() {
		System.out.println("Total Couriers Booked:" + totalcouriers);
		System.out.println(" Total Weight:" + totalweight);
		System.out.println(" Total Amount Collected:" + totalAmountCollected);
	}

	public static void main(String[] args) {
		courier c = new courier();
		c.customer_Name = "Ratnakar";
		c.courier_Id = 101;
		c.source = "Bhadarachalam";
		c.destination = "Hyderabad";
		c.weight = 5;
		c.bookcourier();
		c.displayCourierDetatils();
		courier c2 = new courier();
		c2.customer_Name = "NagaRaj";
		c2.courier_Id = 102;
		c2.source = "warngal";
		c2.destination = "Hyderabad";
		c2.weight = 10;
		c2.bookcourier();
		c2.displayCourierDetatils();
		c2.displayTodayscollection();
	}

}
