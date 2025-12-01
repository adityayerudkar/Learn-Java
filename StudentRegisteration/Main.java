package StudentRegisteration;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		
		StudentService service = new StudentService();
		
		try {
		   System.out.println("Enter Student ID: ");
		   int id = input.nextInt();
		   
		   input.nextLine();
		   
		   System.out.println("Enter Student Name: ");
		   String name = input.nextLine();
		   
		   input.nextLine();
		   
		   System.out.println("Enter Student Age: ");
		   int age = input.nextInt();
		   
		   input.nextLine();
		   
		   System.out.println("Enter Course: ");
		   String course  = input.nextLine();
		   
		   	Student student = service.registerStudent(id, name, age, course);
		   	
		   	System.out.println("\nRegistration Sucessful!");
		   	System.out.println(student);		   
		   
		}catch(InvalidAgeExceptions e) {
			System.out.println("Registration Failed: "+e.getMessage());
		}
		
		System.out.println("\nThank you for using the student Registration System!");
		input.close();
	}

}
