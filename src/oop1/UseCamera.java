package oop1;
public class UseCamera {

	public static void main(String[] args) {
    lense l=new lense(45,"short");
    Camera c=new Camera("latest",45000,"teal",l);
    System.out.println(c);
    
	}

}

class lense{
	private int mm;
	private String name;

public lense(int mm,String name) {
	this.mm=mm;
	this.name=name;
}
public String toString() {
	return mm+" "+name;
}
}
class Camera{
	private String model;
	private int price;
	private String color;
	private lense b;
public Camera(String model,int price,String color,lense b) {
	this.model=model;
	this.price=price;
	this.color=color;
	this.b=b;
}
public String toString() {
	return model+" "+price+" "+color+" "+b;
}
}


