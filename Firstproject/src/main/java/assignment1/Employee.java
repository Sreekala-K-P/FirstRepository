package assignment1;

import java.util.Scanner;

public class Employee {
	double basic,deduction,bonus;
	
	public void getValues()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter basic pay:");
		basic=sc.nextDouble();
		System.out.println("enter deduction:");
		deduction=sc.nextDouble();
		System.out.println("enter bonus:");
		bonus=sc.nextDouble();
	}

}
