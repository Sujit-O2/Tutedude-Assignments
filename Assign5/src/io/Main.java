package io;

public class Main {
	public static void main(String args[]) {
		
		
		smartPhone sm1=new smartPhone("Iphone 13",75000, "red");
		smartPhone sm2=new smartPhone("Iphone 12",60000, "blue");
		smartPhone sm3=new smartPhone("galaxy flip3", 85000, "black");
		smartPhone sm4=new smartPhone("galaxy fol 3", 150000, "white");
		
		Employee e1=new Employee("Rudra", 1);
		Employee e2=new Employee("Sujit", 2);
		Employee e3=new Employee("Jagan", 3);
		
		
		Customer c1=new Customer("A", 80000);
		Customer c2=new Customer("B", 90000);
		Customer c3=new Customer("C", 40000);
		c1.buy(sm1);
		e1.sellPhone(c1, sm1);
		System.out.println();
		c2.buy(sm4);
		e3.sellPhone(c2, sm4);
		System.out.println();
		c3.buy(sm2);
		e2.sellPhone(c3, sm2);
		
		
	}

}
