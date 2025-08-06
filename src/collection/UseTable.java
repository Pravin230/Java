package collection;

import java.util.ArrayList;
public class UseTable {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    
    Table table1=new Table(a[0],Integer.parseInt(a[1]),Boolean.parseBoolean(a[2]));
    Table table2=new Table(b[0],Integer.parseInt(b[1]),Boolean.parseBoolean(b[2]));
    
    
    ArrayList<Table>tables=new ArrayList<>();
    tables.add(table1);
    tables.add(table2);
    for(int i=0;i<tables.size();i++) {
      if(tables.get(i).getprice()>12000) {
      
      System.out.println(tables.get(i).getprice()+" is greater than 12000");
  }  }
  }
}
 class Table {
  String brand;
  int price;
  Boolean material;
  
public void setbrand(String brand) {
  this.brand=brand;
}
  public String getbrand() {
    return brand;
  }
  public void setprice(int price) {
    this.price=price;
  }
  public int getprice() {
    return price;
  }
  public void setmaterial(Boolean material) {
    this.material=material;
  }
  public Boolean getmaterial() {
    return material;
  }
  public Table(String brand,int price,Boolean material) {
    this.brand=brand;
    this.price=price;
    this.material=material;
  }
  public String toString() {
    return brand+price+material;
  }
}
   