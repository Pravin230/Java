package collection2;

import java.util.HashMap;

public class UseMask {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
   
    String f=a[0];
    String g=a[1];
    String h=a[2];
    String j=a[3];
    String k=a[4];
    
    
    Mask p1=new Mask(Integer.parseInt(b[0])); 
    Mask p2=new Mask(Integer.parseInt(b[1]));
    Mask p3=new Mask(Integer.parseInt(b[2]));
    Mask p4=new Mask(Integer.parseInt(b[3]));
    Mask p5=new Mask(Integer.parseInt(b[4]));
    
    HashMap <String,Mask> empDetail=new HashMap<>();
    
    empDetail.put(f,p1);
    empDetail.put(g,p2);
    empDetail.put(h,p3);
    empDetail.put(j,p4);
    empDetail.put(k,p5);
    int max=0;
    for(Mask x:empDetail.values()) {
      if(max<x.getbrand()) {
        max=x.getbrand();
      } 
    } System.out.println(max+" is high price mask");
    
  }
}
class Mask {
  int brand;
  public void setbrand(int brand) {
    this.brand=brand;
  }
  public int getbrand() {
    return brand;
  } 
  public Mask(int brand) {
    this.brand=brand;
  }
}
  
