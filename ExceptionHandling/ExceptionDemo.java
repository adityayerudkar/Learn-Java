package ExceptionHandling;

public class ExceptionDemo {

	public static void main(String[] args) {
		
		System.out.println("Main Method Start!!");
		
		int a =10;
		

		try {
		    System.out.println("Try block Start!!");
		    int result = 10/0;    
		    
		}
		catch(Exception e) {
			System.out.println("Exception Show ");
		}
		
		
		System.out.println("Main Method End!!");

	}

}
