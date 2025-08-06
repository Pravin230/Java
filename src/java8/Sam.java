package java8;

interface Bank {
	public int rateinterest(int amt);
	public static long accountnumber(long a) {
		return a;
	}
	public default String branch() {
		return "perungudi";
	}
}
class CubBank implements Bank{
	public int rateinterest(int x) {
		return x*10/100;
	}
	public String branch() {
		return"kandanchavadi";
	}	
}

public class Sam {
	public static void main(String [] args) {
		CubBank c=new CubBank();
		System.out.println(c.rateinterest(100));
		System.out.println(c.branch());
		System.out.println(Bank.accountnumber(123456789));
	}

}

