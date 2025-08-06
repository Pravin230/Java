package basetest;

public class Lmsday3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String a="WORLD,WIDE,WONDER";
        String[] b=a.split(",");
        int length=b[0].length(); 
        String c=b[0].toUpperCase();
        System.out.println(b[0]);
        System.out.println(b[1]);
        System.out.println(b[2]);
        System.out.println(length);
        System.out.println(c);
        System.out.println(b[0]+b[1]+b[2]+"PROGRAM");
        
	}

}
