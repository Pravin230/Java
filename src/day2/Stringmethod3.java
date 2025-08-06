package day2;

public class Stringmethod3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="Javaprograming";
		int a1=a.indexOf("p");
		int a2=a.indexOf("m");
		int a3=a.indexOf("x");
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		
		String c="Kodaikonal";
		char c1=c.charAt(3);
		char firstchar=c.charAt(0);
		char lastchar=c.charAt(c.length()-1);
		System.out.println(c1);
		System.out.println(firstchar);
		System.out.println(lastchar);
		
		String d="javalanguage";
        String d1=d.substring(2,4);
		String d2=d.substring(5);
	    System.out.println(d1);
	    System.out.println(d2);
	    
		
		
	}

}
