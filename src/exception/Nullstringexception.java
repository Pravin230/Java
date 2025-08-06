package exception;

public class Nullstringexception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   System.out.println("starts");
   String a="varun";
   try {
	   char x=a.charAt(5);
   }
   catch(NullPointerException ne) {
	   System.out.println(ne);
	    }
     catch(StringIndexOutOfBoundsException se) {
    	 System.out.println(se);
     }
   finally {
	   System.out.println("finally");
   }
   System.out.println("end");
	}

}
