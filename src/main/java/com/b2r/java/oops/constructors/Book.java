/**
 * 
 */
package com.b2r.java.oops.constructors;

public class Book {

	String title;
	String author;
	double price;
	public Book(String author, double price) {
		this.author = author;
		this.price = price;
		
	}

	public Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
		
	}

	public Book() {
		this.title = "Default Title";
		this.author = "Default Author";
		this.price = 0.0;
		
	}

	void display() {
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
		System.out.println("Price: " + price);
	}

	public static void main(String[] args) {
		Book book1 = new Book("Author 1", 19.99);
		Book book2 = new Book("Title 1", "Author 2", 29.99);
		Book book3 = new Book();

		book1.display();
		book2.display();
		book3.display();

	}

}
