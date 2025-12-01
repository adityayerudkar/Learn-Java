package com.aditya.learning;
abstract class Vehicle
{
	abstract void drive();
	void applyBreak()
	{
		System.out.println("Applying Break");
	}
}
class Car extends Vehicle
{
	void drive()
	{
		System.out.println("Driving a Car");
	}
	void changeGear()
	{
		System.out.println("Chnaging Gear");
	}
}
public class AbstractDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Vehicle v = new Vehicle();// error 
		Vehicle v = new Car();
		v.drive();
		v.applyBreak();
		//v.changeGear();//error
		Car c = new Car();
		c.changeGear();
	}

}
