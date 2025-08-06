package day5;

public class FibonociesSeries {

	public static void main(String [] args) {
		// TODO Auto-generated method stub
		int n=0;
		int n1=1;
		int n2=0;
		for(int i=1;i<=10;i++) {
			n2=n+n1;
			System.out.println(n);
			n=n1;
			n1=n2;
		}

	}

}
