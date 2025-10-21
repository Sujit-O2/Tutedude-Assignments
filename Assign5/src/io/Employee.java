package io;

public class Employee {
String name;
int id;
public Employee(String name, int id) {
	this.name = name;
	this.id = id;
}
public void sellPhone(Customer cu,smartPhone sm) {
	if(cu.cash>=sm.price) {
		System.out.println("Sold the smartphone to the customer: "+cu);
	}
	else {
		emi(sm);
	}
}
public void emi(smartPhone sm) {
	double emi= (sm.price*1.0)/12.0;
	System.out.println("The 12-month emi for buying this smartphone will be: "+ emi);
	
}

}
