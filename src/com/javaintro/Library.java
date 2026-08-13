package com.javaintro;

public class Library {
	static String Lname="Vcube";
	static String Lincharge="Jeevan sir";
	int bookId;
	String bookName;
	String AuthorName;
	int AvlCopies;
	void displayBookDetails() {
		System.out.println("LibraryName:"+ Lname);
		System.out.println("Lincharge:"+ Lincharge);
		System.out.println("BookId: "+ bookId);
		System.out.println("BookName:"+ bookName);
		System.out.println("AuthorName:"+ AuthorName);
		System.out.println("AvailbleCopies:"+AvlCopies);
	}
	void IssueBook() {
		
		AvlCopies--;
		displayBookDetails();
		ChangedLibrarianName();
		
	}
	void ChangedLibrarianName() {
		Lincharge="Sunil";
	}
	public static void main(String []args) {
		Library l = new Library();
		l.bookId=101;
		l.bookName="Game";
		l.AuthorName="Ratnakar";
		l.AvlCopies=10;
		Library l2 = new Library();
		l2.bookId=102;
		l2.bookName="Rich";
		l2.AuthorName="Aditya";
		l2.AvlCopies=11;
		l.IssueBook();
		l2.IssueBook();
	}

}
