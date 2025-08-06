package collection;

	import java.util.ArrayList;
	public class sub {
	  public static void main(String [] args) {
	    String [] a=args[0].split(",");
	    int b=Integer.parseInt(a[0]);
	    int c=Integer.parseInt(a[1]);
	    int d=Integer.parseInt(a[2]);
	    
	    ArrayList<Integer>nums=new ArrayList<>();
	    nums.add(b);
	    nums.add(c);
	    nums.add(d);
	    for(int x:nums) {
	      System.out.println(x);
	    }
	  }
	  }
	 
