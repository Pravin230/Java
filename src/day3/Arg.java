package day3;

public class Arg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] a=args[0].split(",");
		String name=a[0];
		int age=Integer.parseInt(a[1]);
		long phonenumber=Long.parseLong(a[2]);
		char intial=a[3].charAt(0);
		boolean gender=Boolean.parseBoolean(a[4]);
		
		System.out.println(name+" "+age+" "+phonenumber+" "+intial+" "+gender);
		

	}

}
