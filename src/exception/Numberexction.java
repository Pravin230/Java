package exception;

public class Numberexction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main starts");
		String a="13,29";
		try {
			int b=Integer.parseInt(a);
		}
		catch(NumberFormatException ne) {
			System.out.println(ne.getMessage());
		}
       finally {
    	   System.out.print("finally executes");
       }
		System.out.println("main ends");
	}

}
