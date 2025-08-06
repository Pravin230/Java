package function;

class  calci {

	public void getadd(int a,int b)  {
		int c=a+b;
		System.out.println(c);

	}
	public void getsub() {
		int a=19;
		int b=15;
		int c=a-b;
	System.out.println(c);     
		
	}
	public int getmulti(int a,int b) {
		return a*b;
		
	}
	public int getdiv() {
		int a=8;
		int b=6;
		return a/b;
		
	}
	
	

}
public class usecalci{
	public static void main (String[] args) {
		calci c=new calci();
		c.getadd(12,32);
		c.getsub();
		System.out.println(c.getmulti(2,3));
		System.out.println(c.getdiv());
	}
	
}
