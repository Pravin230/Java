package day5;

public class Primenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int num=18;
     boolean isprime =true;
     for (int i=2;i<num;i++)  {
    	 if(num%i==0) {
    		 isprime=false;
    		 
    	 }  
     }
     if(isprime==true) {
    	 System.out.println("primenumber");
     }
     else{
    	 System.out.println("not primenumber");
     }
     
	}

}
