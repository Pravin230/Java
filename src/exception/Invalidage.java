package exception;

public class Invalidage extends Exception {
	public Invalidage(String message) {
		super(message);
	}
}
class vote {
	public static void main(String [] args) throws Invalidage {
		int age=17;
		try {
			
		if(age<18) {
			throw new Invalidage("age is less than");
		} else {
			System.out.println("good to go");
		}
		}
		catch(Invalidage ie) {
			System.out.println(ie.getMessage());
		}
			
	}
}
