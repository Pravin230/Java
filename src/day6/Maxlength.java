package day6;

public class Maxlength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int [] n= {12,16,18,34,56,78,53,59};
     int max=n[0];
     for(int i=0;i<n.length;i++) {
    	 if(max<n[i]) {
    		 max=n[i];
    		 
    	 }
     }
     System.out.println(max);
	}

}
