package exception;

public class Arrayindexoutex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("main starts");
int [] a= {12,26,38};
try {
int b=a[12];
}
catch(ArrayIndexOutOfBoundsException ae) {
	 
	System.out.println(ae.getMessage());
}
finally {
	System.out.println("finnally");
}
System.out.println("main ends");

	}
}
