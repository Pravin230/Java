package oop3;
interface Car {
	public String getbrand(String brand);
	public int getprice(int price,int tax);
	
	} 
class SportsCar implements Car {
	public String getbrand(String brand) {
		return brand;
	
	} 
	public int getprice(int price,int tax)  {
		return price+tax;
	}  public int getcc(int cc) {
		return cc;
		
	}
}
public class UseCar {

	public static void main(String[] args) {
		SportsCar s=new SportsCar();
		System.out.println(s.getbrand("XYZ")+s.getprice(1000,10)+s.getcc(700));

	}

}
