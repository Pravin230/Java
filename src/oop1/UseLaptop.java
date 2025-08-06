package oop1;

public class UseLaptop {

	public static void main(String[] args) {
    battery b1=new battery(2500,23,"2000mah");
    laptop l=new laptop("dell","blue",1500,b1);
    System.out.println(l);
	}
}
class battery {
	private int storage;
	private int id;
	private String mah;
public battery(int storage,int id,String mah) {
	this.storage=storage;
	this.id=id;
	this.mah=mah;
}
public String toString() {
	return storage+" "+id+" "+mah;
}
}
class laptop{
	private String name;
	private String color;
	private int price;
	private battery b;
	public laptop(String name,String color,int price,battery b) {
		this.name=name;
		this.color=color;
		this.price=price;
		this.b=b;
	}
	public String toString() {
		return name+" "+color+" "+price+" "+b;
	}
}
