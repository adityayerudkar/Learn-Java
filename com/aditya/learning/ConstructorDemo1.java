package com.aditya.learning;
class Sample{
	int m;
	int n;
	Sample(int m, int n)//Constructors
	{
		this.m = m;
		this.n = n;
	}
	void display()
	{
		System.out.println("m="+m+" "+"n="+n);
	}
}
public class ConstructorDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sample s = new Sample(10,20);
		s.display();//10,20
	}

}
