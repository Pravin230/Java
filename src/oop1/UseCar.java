package oop1;
class Engine{
	int cc;
	int year;
	
}

class Car {
	String brand;
	String color;
	int price;
	Engine engine;
}
public class UseCar {

	public static void main(String[] args) {
		Engine E=new Engine();
		E.cc=12000;
		E.year=1950;
		
		Car c=new Car();
		c.brand="BMW";
		c.color="teal";
		c.price=145000;
		c.engine=E;
		System.out.println(c.brand+" "+c.color+" "+c.price+" "+c.engine.cc+" "+c.engine.year);
	}

}
