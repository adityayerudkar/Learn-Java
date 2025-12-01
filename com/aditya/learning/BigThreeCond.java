package com.aditya.learning;

import java.util.Scanner;

public class BigThreeCond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter threee numbers");
		int n1 = s.nextInt();
		int n2 = s.nextInt();
		int n3 = s.nextInt();
		int big = (n1 > n2 && n1 > n3 && n1 > n3) ? n1:(n2 > n3)? n2:n3;
		System.out.println("Big= "+big);
	}

}
