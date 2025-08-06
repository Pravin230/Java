package basetest;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="tata";
		String b="at,at";
		String k="A";
		
		String c=a.toUpperCase();
		String d=b.toLowerCase();
		String e=a.concat(d);
		int f=e.length();
		boolean g=a.equals(b);
		boolean h=a.equalsIgnoreCase(c);
		boolean i=a.startsWith(k);
		boolean j=a.endsWith(k);
		boolean l=b.contains(k);
		int m=b.indexOf("t");
		char n=a.charAt(2);
		String o=b.substring(0,3);
		char [] p=c.toCharArray();
		String [] q=b.split(",");
		
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
		System.out.println(g);
		System.out.println(h);
		System.out.println(i);
		System.out.println(j);
		System.out.println(l);
		System.out.println(m);
		System.out.println(n);
		System.out.println(o);
		System.out.println(p[1]);
		System.out.println(q[0]);
	}

}
