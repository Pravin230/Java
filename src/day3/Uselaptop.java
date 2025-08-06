package day3;

public class Uselaptop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] a=args[0].split(",");
		Laptop l1=new Laptop();
		l1.brand=a[0];
		l1.color=a[1];
		l1.price=Integer.parseInt(a[2]);
		l1.warranty=true;
		l1.tax=Integer.parseInt(a[4]);
		l1.taxprice=l1.price*l1.tax/100;
		l1.netprice=l1.price+l1.taxprice;
		
		
		String[] b=args[1].split(",");
		Laptop l2=new Laptop();
		l2.brand=b[0];
		l2.color=b[1];
		l2.price=Integer.parseInt(b[2]);
		l2.warranty=false;
		l2.tax=Integer.parseInt(a[4]);
		l2.taxprice=l2.price*l1.tax/100;
		l2.netprice=l2.price+l2.taxprice;
		
System.out.println(l1.brand+" "+l1.color+" "+l1.price+" "+l1.tax+" "+l1.warranty+" "+l1.taxprice+" "+l1.netprice);
System.out.println(l2.brand+" "+l2.color+" "+l2.price+" "+l2.tax+" "+l2.warranty+" "+l2.taxprice+" "+l2.netprice);

	}

}
class Laptop{
	String brand;
	String color;
	int price;
	boolean warranty;
	int tax;
	int taxprice;
	int netprice;
}