package day5;

public class Finduppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="OneSoft";
		String b=a.toUpperCase();
		 
		for(int i=0;i<a.length();i++) {          //for(int i=0;i<a.length();i++) {
			                                        //
			if(a.charAt(i)==b.charAt(i)) {
				System.out.println(a.charAt(i));
				
			}
		}
		

	}

}
