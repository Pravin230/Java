package oop1;
public class UsePrinter {
  public static void main(String [] args) {
    
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    
    Cartridge cartridge=new Cartridge(a[0],Integer.parseInt(a[1]),a[2]);
    Printer p=new Printer(b[0],Integer.parseInt(b[1]),Boolean.parseBoolean(b[2]),cartridge);
  System.out.println(p);
 
  }
}

class Cartridge {
  private String brand;
  private int price;
  private String color;
  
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
  public void setcolor(String color) {
    this.color=color;
  }
  public String getcolor() {
    return color;
  }
  public Cartridge(String brand,int price,String color) {
    this.brand=brand;
    this.price=price;
    this.color=color;
  }
  public String toString() {
    return ", Brand: "+brand+", Price: "+price+", Color: "+color;
  }
}
class Printer {
  private String brand;
  private int price;
  private boolean isColorPrinter;
  private Cartridge c;
  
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
  public void setisColorPrinter(boolean isColorPrinter) {
    this.isColorPrinter=isColorPrinter;
  }
  public boolean getisColorPrinter() {
    return isColorPrinter;
  }
  public void setCartridge(Cartridge c) {
    this.c=c;
  }
  public Cartridge getc() {
    return c;
  }
public Printer(String brand,int price,boolean isColorPrinter,Cartridge c) {
  this.brand=brand;
    this.price=price;
    this.isColorPrinter=isColorPrinter;
    this.c=c;
}
  public String toString() {
    return "Brand: "+brand+", Price: "+price+", isColorPrinter: "+isColorPrinter+c;
  }
}
    
    
    
    
    
    
    
    