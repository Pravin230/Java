package day3;

 

public class Day33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name=args[0];
		int age=Integer.parseInt(args[1]);
		long phonenumber=Long.parseLong(args[2]);
		char intial=args[3].charAt(0);
		boolean gender=Boolean.parseBoolean(args[4]);
		
		System.out.println(name+" "+phonenumber+" "+intial+" "+gender);
		

	}

}
