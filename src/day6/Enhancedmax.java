package day6;

public class Enhancedmax {
  public static void main (String [] args) {
    String [] a= {"can","wednesday","world","fast"};
    String max=a[0];
    for(String x:a) {
    	if(max.length()<x.length()) {
    		max=x;
    		
    	}
    }
    System.out.println(max);
  }
}
