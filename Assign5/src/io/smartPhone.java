package io;

public class smartPhone {
	String modelName;
	int price;
	String color;
	public smartPhone(String modelName, int price, String color) {
		
		this.modelName = modelName;
		this.price = price;
		this.color = color;
	}
	@Override
	public String toString() {
		return this.modelName+" "+this.color+" "+this.price ;
		
	}
	

}
