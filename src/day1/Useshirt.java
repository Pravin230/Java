package day1;

public class Useshirt {

	public static void main(String[] args) {
		Shirt b1=new Shirt();
		b1.brand="polo";
		b1.price=2000;
		b1.color="teal";
		b1.reusable=true;
		Shirt b2=new Shirt();
		b2.brand="wave";
		b2.price=2500;
		b2.color="white";
		b2.reusable=false;
		System.out.println(b1.brand+ b1.price+b1.color+b1.reusable);
		System.out.println(b2.brand+b2.price+b2.color+b2.reusable);
		
		
		

	}

}
