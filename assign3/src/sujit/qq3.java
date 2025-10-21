package sujit;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class qq3 {
 public static void main(String [] args) throws IOException {
	 BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	 System.out.print("Enter your name: ");
	 String name=br.readLine();
	 System.out.print("Enter your age: ");
	 int age=Integer.parseInt(br.readLine());
	 System.out.print("Hello,"+name+"! You are "+age+" years old.");
	 
	 
 }
}

