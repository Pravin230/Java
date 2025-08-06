package oop1;
public class UseSpeaker {
	  public static void main(String [] args) {
		   
		   // String [] b=args[0].split(",");
		    Speaker s=new Speaker(args[0],args[1],Integer.parseInt(args[2]),args[3],Boolean.parseBoolean(args[4]));
		   // a.setbrand(b[0]);
		    //a.setshape(b[1]);    
		    //a.setprice(Integer.parseInt(b[2]));
		    //a.setisBluetooth(Boolean.parseBoolean(b[3]));
		    System.out.println(s);
		    //System.out.println("Brand: "+a.getbrand()+", Shape: "+a.getshape()+", Price: "+a.getprice()+",Bluetooth: "+a.get);
		  }
		}
		class Speaker {
		  private String brand;
		  private String model;
		  private int price;
		  
		  private String shape;
		  private boolean isWireless;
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
		  public void setprice(int price) {
		    this.price=price;
		  }
		  public int getprice() {
		    return price;
		  }
		  public void Setshape(String shape) {
		    this.shape=shape;
		  }
		  public String getshape() {
		    return shape;
		  }
		  public void setisWireless(boolean isWireless) {
		    this.isWireless=isWireless;
		  }
		  public boolean getisWireless() {
		    return isWireless;
		  }
		  public Speaker(String brand,String model,int price,String shape,Boolean isWireless) {
		    this.brand=brand;
		    this.model=model;
		    this.price=price;
		    this.shape=shape;
		    this.isWireless=isWireless;
		  }
		  public String toString() {
		    return "Brand: "+ brand+", Model: "+model+", Price: "+price+", Shape: "+shape+", Is Wireless: "+isWireless;
		  }
		}
		  

