package day3;

public class Usemarker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] a=args[0].split(",");
		Marker m1=new Marker();
		m1.brand=a[0];
		m1.color=a[1];
		m1.price=Integer.parseInt(a[2]);
		m1.tax=Integer.parseInt(a[3]);
		m1.taxprice=m1.price*m1.tax/100;
		m1.netprice=m1.price+m1.taxprice;
		
		System.out.println("brand="+m1.brand);
		
		

	}

}
class Marker{
	String brand;
	String color;
	int price;
	int tax;
	int taxprice;
	int netprice;
	
}