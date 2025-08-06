package day2;

public class Stringmethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="Thankyou";
		boolean a1=a.equals("Thankyou");
		boolean a2=a.equals("THANKYOU");
		System.out.println(a1);
		System.out.println(a2);
		
		String b="Thankyou";
		boolean b1=b.equalsIgnoreCase("THANKYOU");
		boolean b2=b.equalsIgnoreCase("thank");
		System.out.println(b1);
		System.out.println(b2);
		
		String c="thank";
		boolean c1=c.startsWith("t");
		boolean c2=c.startsWith("T");
		System.out.println(c1);
		System.out.println(c2);
		
		String d="thank";
		boolean d1=d.endsWith("k");
		boolean d2=d.endsWith("K");
		System.out.println(d1);
		System.out.println(d2);
		
		String e="Thank";
		boolean e1=e.contains("a");
		boolean e2=e.contains("A");
		System.out.println(e1);
		System.out.println(e2);
		
		
		
		

	}

}
