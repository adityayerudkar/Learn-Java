package com.aditya.learning;
class Employeehard
{
	int empNum;
	String empName;
	double empSalary;
	
	void setEmpDetail(int eno, String ename, double salary)
	{
		empNum = eno;
		empName = ename;// Without hard coded data
		empSalary =salary;
	}
	void disEmpDetail()
	{
		System.out.println("Emp number = " + empNum);
		System.out.println("Emp Name = "+empName);
		System.out.println("Emp Salary = "+empSalary);
	}
}

public class EmployeeTestWithOutHardCodedData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
		Employeehard e1 = new Employeehard();
		e1.setEmpDetail(101,"Ramu",6000.0);
		e1.disEmpDetail();
		Employeehard e2 = new Employeehard();
		e2.setEmpDetail(102, "Raja", 7980.0);
		e2.disEmpDetail();
	

	}

}
