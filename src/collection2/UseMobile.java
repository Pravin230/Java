package collection2;
import java.util.HashMap;

public class UseMobile {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
   
    int f=Integer.parseInt(a[0]);
    int g=Integer.parseInt(a[1]);
    int h=Integer.parseInt(a[2]);
    int j=Integer.parseInt(a[3]);
    int k=Integer.parseInt(a[4]);
    
    
    Mobile p1=new Mobile(b[0]); 
    Mobile p2=new Mobile(b[1]);
    Mobile p3=new Mobile(b[2]);
    Mobile p4=new Mobile(b[3]);
    Mobile p5=new Mobile(b[4]);
    
    HashMap <Integer,Mobile> empDetail=new HashMap<>();
    
    empDetail.put(f,p1);
    empDetail.put(g,p2);
    empDetail.put(h,p3);
    empDetail.put(j,p4);
    empDetail.put(k,p5);
    
    for(Mobile x:empDetail.values()) {
      System.out.println(x);
    }
  }
}
class Mobile {
  String brand;
  public void setbrand(String brand) {
    this.brand=brand;
  }
  public String getbrand() {
    return brand;
  } 
  public Mobile(String brand) {
    this.brand=brand;
  }
  public String toString() {
    return brand;
  }
}
  