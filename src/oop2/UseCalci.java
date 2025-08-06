package oop2;
class Calci {
	public int getAdd(int a,int b) {
       int c=a+b;
		return c;
	}
	 
	public String getAdd(String a,String b) {
		String c=a.concat(b);
		return c;
	}
	public void getAdd(int [] a) {
		int total =0;
		for(Integer x:a) {
			total=total+x;
		}
		System.out.println(total);
		
	}
	
}
public class UseCalci {

	public static void main(String[] args) {
		Calci c=new Calci();
		System.out.println(c.getAdd(23,45));
		System.out.println(c.getAdd("kathi","lake"));
		int [] b= {10,20,30,40};
		c.getAdd(b);
		

	}

}
