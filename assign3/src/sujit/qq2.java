package sujit;

import java.util.Scanner;

public class qq2 {
	public static void main(String args[])
	{
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter numerator: ");
		 a=sc.nextInt();
		System.out.print("Enter denominator: ");
		 b=sc.nextInt();
		 try {
			 int c=a/b;
				System.out.print(c);
			 
		 }
		 catch (ArithmeticException e) {
			System.out.print("Division by zero is not possible.");
		}
		
	}

}
