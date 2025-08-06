package collection;
 import java.util.ArrayList;
import java.util.HashMap;
public class UseVan {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    String [] c=args[2].split(",");
    Van van1=new Van(a[0],a[1],Integer.parseInt(a[2]),Integer.parseInt(a[3]));
    Van van2=new Van(b[0],b[1],Integer.parseInt(b[2]),Integer.parseInt(b[3]));
    Van van3=new Van(c[0],b[1],Integer.parseInt(c[1]),Integer.parseInt(c[3]));
    
    ArrayList<Van>vans=new ArrayList<>();
    vans.add(van1);
    vans.add(van2);
    vans.add(van3);
    for(int i=0;i<vans.size();i++) {
      System.out.println(vans);
    }
  }
}
class Van {
  String brand;
  String model;
  int cc;
  int price;
public void setbrand(String brand) {
  this.brand=brand;
}
  public String getbrand() {
    return brand;
  }
  public void setmodel(String model) {
    this.model=model;
  }
  public String getmodel() {
    return model;
  }
  public void setcc(int cc) {
    this.cc=cc;
  }
  public int getcc() {
    return cc;
  }
  public void setprice(int price) {
    this.price=price;
  }
  public int getprice() {
    return price;
  }
  public Van(String brand,String model,int cc,int price) {
    this.brand=brand;
    this.model=model;
    this.cc=cc;
    this.price=price;
  }
  public String toString() {
    return brand+model+cc+price;
  }
}
