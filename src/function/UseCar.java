package function;

class Car {
	String brand;
	String model;
	int price;
	Boolean ispetrol;
	
public static void getall(Car[]c) {
	for(int i=0;i<c.length;i++) {
		System.out.println(c[i].brand+c[i].model+c[i].price+c[i].ispetrol);
		
	}
}
public static void gettotal(Car[]c) {
	int total=0;
	for(int i=0;i<c.length;i++) {
	total=total+c[i].price;	
	}
	System.out.println(total);
}
}
public class UseCar {

	public static void main(String[] args)  {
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
       
	    Car[]c= {car1,car2,car3};
	    Car.getall(c);
	    Car.gettotal(c);
	    
	}

}

