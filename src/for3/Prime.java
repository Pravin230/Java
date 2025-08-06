package for3;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    for(int i=1;i<=15;i++) {
    	boolean isprime=true;
    	for(int j=2;j<i;j++) {
    		if(i%j==0) {
    			isprime=false;
    		}
    		
    		}
    	if(isprime==true) {
    		System.out.println(i);
    	}
    }
	}

}
