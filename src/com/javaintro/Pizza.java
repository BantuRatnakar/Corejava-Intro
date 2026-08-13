package com.javaintro;

public class Pizza {
	int items;
	double totalAmount;
	String orderPlaced;
	int Itemprize=100;
	static String website="Pizza hut";
	void addItem(){
		items=items+2;
		totalAmount+=300;
		System.out.println("Items Added Sucessfully");
		
	}
	void placeOrder() {
		orderPlaced="yes";
		System.out.println("order placed sucessfully");	
	}
	void displayCart() {
		System.out.println("website:"+website);
		System.out.println("Items:"+items);
		System.out.println("totalAmount:"+totalAmount);
		System.out.println("OrderPlaced:"+orderPlaced);
		changeWebsite();
		
	}
	static void changeWebsite() {
		website="dominos";
		
	}
	static void dispalyWebsite() {
		System.out.println("website"+website);
		
	}

	public static void main(String[] args) {
	
          Pizza shpkrt = new Pizza();
          shpkrt.items=3;
          shpkrt.totalAmount=shpkrt.items*shpkrt.Itemprize;
          Pizza shpkrt2 = new Pizza();
          shpkrt2.items=5;
          
	}

}
