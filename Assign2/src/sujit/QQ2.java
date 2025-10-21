package sujit;

public class QQ2 {
//	1 Defining the 'public static void main' 
	public static void main(String [] args) {
		
	/*	public -> In here public refers to as the access specifier , We can access the class from anywhere . 	
     The main() has to be public as, if it is non-public, then it’s not allowed to be executed by any program.*/
		
	/* static ->It allows main to be called without having to instantiate any object. When java runtime starts,
	there is no object of the class present. If the main method won’t be static, JVM would not be able to call
	it because there is no object of the class is present. */
		
	/* void ->It is the return type of the main method. 
	  The return type “void” specify that method doesn’t have a return value.  */
	
	/* main() -> It specifies that it is the entry point of the program. It’s fixed and when we start a java 
	 program,it is the main() that the JVM looks for as the starting point of the java program. Remember,
	 it is an identifier, not a keyword.*/
		
		System.out.print("Hello,World!");
	}

}

