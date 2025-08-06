package collection2;

import java.util.HashMap;

public class UsePopulation {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
   
    int f=Integer.parseInt(b[0]);
    int g=Integer.parseInt(b[1]);
    int h=Integer.parseInt(b[2]);
    int j=Integer.parseInt(b[3]);
    
    
    Population p1=new Population(a[0]); 
    Population p2=new Population(a[1]);
    Population p3=new Population(a[2]);
    Population p4=new Population(a[3]);
    
    HashMap <Integer,Population> empDetail=new HashMap<>();
    
    empDetail.put(f,p1);
    empDetail.put(g,p2);
    empDetail.put(h,p3);
    empDetail.put(j,p4);
    for(Population x:empDetail.values()) {
      System.out.println(x.getbrand());
    }
  }
}
class Population {
  String brand;
  public void setbrand(String brand) {
    this.brand=brand;
  }
  public String getbrand() {
    return brand;
  } 
  public Population(String brand) {
    this.brand=brand;
  }
}
  