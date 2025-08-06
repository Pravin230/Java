package exception;

public class Cibil extends Exception {
	
	public Cibil(String message) {
		super(message);
	}
}
class Eligible {
	public static void main (String [] args) throws Cibil {
		int score=50;
		try {
			if(score>800) {
				throw new Cibil("ELIGIBLE");
			}
				else if(score>=600&&score<=800) {
					System.out.println("restricted some loans");
				} else if (score<600) {
					System.out.println("not eligible");
				}
		}        catch(Cibil c) {
					System.out.println(c.getMessage());
				}
	}
}
		

