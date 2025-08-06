package function;

class Maximum {
	public void getmax(int[]a) {
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(max<a[i]) {
				max=a[i];
			}
		}
		System.out.println(max);
		
	}
}


public class UseMaximum {

	public static void main(String[] args) {
		int [] b= {12,34,2,55,11} ;
		Maximum m=new Maximum () ;
		 m.getmax(b);
		
	
	}


}


