package collection;

import java.util.ArrayList;

public class Array {
	
	  public static void main(String [] args) {
		    String [] a=args[0].split(",");

		    ArrayList<String>words=new ArrayList<>();
		    words.add(a[0]);
		    words.add(a[1]);
		    words.add(a[2]);
		 for (int i=0;i<words.size();i++) {
		      System.out.println(words.get(i));
		    }
		  }
		  }
	  
