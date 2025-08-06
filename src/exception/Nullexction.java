package exception;

public class Nullexction {
public static void main(String [] args) {
	System.out.println("main starts");
	String a=null;
	
	try {
		String b=a.toUpperCase();
	}
	catch(NullPointerException ne) {
		System.out.println(ne.getMessage());
	}
	finally {
		System.out.println("finally executes");
	} System.out.println("main ends");
	
	
	String c="24,13";
	int d=Integer.parseInt(c);
	System.out.println(d);
}
}
