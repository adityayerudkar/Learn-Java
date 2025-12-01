package ExceptionHandling;


class Library{
	int availableBooks =3;
	
	public void borrowBook(int booksRequested) {
	try {
		int[] books= {101,102,103};
		System.out.println("Book Request: "+ books[booksRequested]);
	}
	 catch(ArrayIndexOutOfBoundsException e) {
	   System.out.println("Exception Occurred, you requested a book that does not exits");	
	 }
	catch(NullPointerException e) {
	  System.out.println("NullPointer Exception");
	
	}
	finally {
		System.out.println("Finally Block");
	}
 }
	
	
}
public class LibraryDemo {

	public static void main(String[] args) {
		
		Library library = new Library();
		
		library.borrowBook(6);


	}

}
