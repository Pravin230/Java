package exception;

public class Arithmeticexcepion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     System.out.println("main method starts");
     int a=10;
     int b=0;
     try {
     int c=a/b;
     }
     catch(ArithmeticException ae) {
    	System.out.println(ae.getMessage());
    	 ae.printStackTrace();
    	 System.out.println(ae);
    	 //System.out.println("catched");
    	  }
     finally {
    	 System.out.println("finnaly executes");
     }
     System.out.println("Main ends");
		}
}
