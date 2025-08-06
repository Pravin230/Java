package basetest;

public class Usecar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Car car1=new Car();
    car1.brand="bmw";
    car1.model="XVI";
    car1.price=400000;
    car1.ispetrol=true;
    
    Car car2=new Car();
    car2.brand="tata";
    car2.model="IX";
    car2.price=300000;
    car2.ispetrol=true;
    
    Car car3=new Car();
    car3.brand="Swift";
    car3.model="X2V";
    car3.price=200000;
    car3.ispetrol=true;
    
    int a=car1.brand.length();
    int totalprice=(car1.price+car2.price+car3.price);
    String brandnames=car1.brand.toUpperCase();
    System.out.println(a);
    System.out.println(totalprice);
   System.out.println(brandnames);
   
    
    
	}

}
