package day6;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a=new int[5];
       a[0]=11;
       a[1]=12;
       a[2]=13;
       a[3]=14;
       a[4]=15;
       int sum=0;
       for(int i=0;i<a.length;i++) {
    	   sum+=a[i];
       }
    	   System.out.println(sum); 
       }
	

}
