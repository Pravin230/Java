package collection2;

import java.util.HashMap;
public class UsePen {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    String [] c=args[2].split(",");
    int f=Integer.parseInt(c[0]);
    int g=Integer.parseInt(c[1]);
    int h=Integer.parseInt(c[2]);
    
    Pen p1=new Pen(Float.parseFloat(a[0]),b[0]); 
    Pen p2=new Pen(Float.parseFloat(a[1]),b[1]);
    Pen p3=new Pen(Float.parseFloat(a[2]),b[2]);
    
    HashMap <Integer,Pen> penDetail=new HashMap<>();
    
    penDetail.put(f,p1);
    penDetail.put(g,p2);
    penDetail.put(h,p3);
    
    for(Integer X:penDetail.keySet()) {
      System.out.println(X +"="+penDetail.get(X));
    }
  }
}
class Pen {
  float price;
  String model;
public void setprice(float price) { 
  this.price=price;
}
  public float getprice() {
    return price;
  }
  public void setmodel(String model) {
    this.model=model;
  }
  public String getmodel() {
    return model;
  }
  public Pen(float price,String model) {
    this.price=price;
    this.model=model;
  }
  public String toString() {
    return price+" "+model;
  }
}


