package oop1;
class Apple {
	int unit;
	String method;
	
}

class Fruit {
	int price;
	String color;
	int date;
	Apple apple;
	
}

public class UseFruit {

	public static void main(String[] args) {
     
		Apple a=new Apple();
		a.unit=10;
		a.method="usable";
		
		Fruit f=new Fruit();
		f.price=400;
		f.color="red";
		f.date=12;
		f.apple=a;
		
		System.out.println(f.price+" "+f.color+" "+f.date+" "+f.apple.unit+" "+f.apple.method);
		

	}

}
