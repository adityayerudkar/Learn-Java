package com.aditya.learning;

class Employee
{
	int empNum;
	String empName;
	double empSalary;
	
	void setEmpDetails()
	{
		empNum = 101;
		empName = "Ramu";// hard coded data
		empSalary =6000.0;
	}
	void disEmpDetails()
	{
		System.out.println("Emp number = " + empNum);
		System.out.println("Emp Name = "+empName);
		System.out.println("Emp Salary = "+empSalary);
	}
}

public class EmployeeTestWithHardcodeddata {

	public static void main(String[] args) {
		Employee e1 =new Employee();
		e1.setEmpDetails();
		e1.disEmpDetails();

	}

}
