package myPack2;

import myPack1.Calculator;

public class CalculatorTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculator calc = new Calculator();
		System.out.println("Sum= "+calc.add(10,20));
		System.out.println("Product= "+calc.multiply(10,20));
	}

}
