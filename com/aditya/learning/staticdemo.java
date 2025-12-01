package com.aditya.learning;
class MyClass
{
	int m;//instance or non-static variable
	static int n;//class or static variable
	
	void pp()
	{
		m=10;
		n=20;
	}
	
	static void qqq()//class or static method
	{
		n=40;
	}
	void display()
	{
		System.out.println("m="+m+" "+"n="+n);
	}
}
public class staticdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyClass mc1 = new MyClass();
		mc1.pp();
		mc1.display();//m=10 n=20
		MyClass mc2= new MyClass();
		mc2.display();//m=
		mc2.qqq();
		mc2.display();
	}

}
