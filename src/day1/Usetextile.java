package day1;

public class Usetextile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Textile a1=new Textile();
		a1.brand="otto";
		a1.price=1000;
		a1.emp_nam="hasan";
		a1.discountpercentage=40;
		a1.netprice=a1.price-(a1.price*a1.discountpercentage/100);
		System.out.println(a1.netprice);
		Textile a2=new Textile();
		a2.brand="trash";
		a2.price=2450;
		a2.emp_nam="selva";
		a2.discountpercentage=47;
		a2.netprice=a2.price-(a2.price*a2.discountpercentage/100);
		System.out.println(a2.netprice);
		Textile a3=new Textile();
		a3.brand="tok";
		a3.price=5674;
		a3.emp_nam="ashok";
		a3.discountpercentage=38;
		a3.netprice=a3.price-(a3.price*a3.discountpercentage/100);
		System.out.println(a3.netprice);
		
		
		
		
		
		

	}

}
