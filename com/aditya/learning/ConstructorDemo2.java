package com.aditya.learning;
class Book
{
	int bookId;
	String bookName;
	Book(int bookId, String bookName) //parameter constructor
	{
		this.bookId = bookId;
		this.bookName = bookName;
	}
	
	void display()
	{
		System.out.println("Book Id: "+bookId);
		System.out.println("Book Name: "+bookName);
	}
}
public class ConstructorDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b1 =  new Book(101,"Learn Spring");
		b1.display();
		Book b2 = new Book(102,"Learn Java");
		b2.display();

	}

}
