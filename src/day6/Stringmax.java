package day6;

public class Stringmax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] a=new String[5];
		a[0]="can";
		a[1]="contain";
		a[2]="rocket";
		a[3]="vision";
		a[4]="quick";
		String max=a[0];
		for(int i=0;i<a.length;i++) {
			if(max.length()<a[i].length()) {
				max=a[i];
		}

	}
		System.out.println(max);

	}
	}
