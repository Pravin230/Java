package oop2;
 class Fruit {
	 String name;
	 int price;
 }
 class apple extends Fruit{
	 int quantity;
	 Boolean Quality;
	 
 }
 class mango extends Fruit {
	 int total;
	 
 }
public class UseFruit {

	public static void main(String[] args) {
		mango m=new mango();
		m.name="apple";
		m.total=4500;
		m.price=4;
	apple a=new apple();
	a.name="orange";
	a.price=78;
	a.Quality=true;
System.out.println(m.name+m.total+a.name+a.price+a.Quality);
	}
}
