package day6;

public class Intmax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {23,45,156,78,98};
		int max=0;
		for(int x:a) {
			if(max<x) {
				max=x;
				
			}
			
		}
		System.out.println(max);

	}

}
