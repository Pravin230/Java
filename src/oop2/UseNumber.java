package oop2;
class Evennumber {
	public void getEven(int [] a) {
		for (Integer x:a) {
			if(x%2==0) {
				System.out.println(x);
			}
		}
	} }
	class addnumber extends Evennumber {
		public void getEven(int [] b) {
			for(Integer x:b) {
				if(x%2==1) {
             System.out.println(x);
             
				}
				
			}
		}
	
}
public class UseNumber {

	public static void main(String[] args) {
		addnumber a=new addnumber();
		int [] b= {10,20,40,45};
		a.getEven(b);
	}

}public class UseLowVarientCar {
  public static void main(String [] args) {
    String brand=args[0];
    int price=Integer.parseInt(args[1]);
    int weight=Integer.parseInt(args[2]);
    Boolean a=Boolean.parseBoolean(args[3]);
    Boolean b=Boolean.parseBoolean(args[4]);
    LowVarientCar k=new LowVarientCar();
    System.out.println("BRAND: "+k.brand(brand)+", PRICE: "+k.price(price)+", TAX PERCENTAGE: "+k.getDiscountPrice(weight)+", TAX AMOUNT: "+k.taxAmount(price,weight)+", SUNROOF: "+k.getSunroof(a)+", POWER WINDOW: "+k.getPowerWindow(b));
  }
  }
interface HightVarientCar {
  public boolean getPowerWindow(Boolean a);
  public boolean getSunroof(Boolean b);
}
class LowVarientCar implements HightVarientCar {
  public boolean getPowerWindow(Boolean a) {
    return a;
  }
  public boolean getSunroof(Boolean b) {
    return b;
  }
  public String brand(String brand) {
    return brand;
  }
  public int price (int price) {
    return price;
  }
  public int getDiscountPrice(int weight) {
    return weight;
  }
  public int taxAmount(int price,int weight) {
   return price*weight/100;
  }
}public class UsePaypal {
  public static void main(String [] args) {
    String brand=args[0];
    String price=args[1];
    String weight=args[2];
    String c=args[3];
    Boolean a=Boolean.parseBoolean(args[4]);
    Boolean b=Boolean.parseBoolean(args[5]);
    Paypal k=new Paypal ();
    System.out.println("ACHOLDERNAME: "+k.brand(brand)+", UPICODE: "+k.price(price)+", BANKNAME: "+k.getDiscountPrice(weight)+", TRANSACTION: "+k.transaction(c)+", VOICECALL: "+k.voiceCall(a)+", VIDEOCALL: "+k.videoCall(b));
  }
  }
interface WhatsApp {
  public boolean voiceCall(Boolean a);
  public boolean videoCall(Boolean b);
}
class Paypal implements WhatsApp {
  public boolean voiceCall(Boolean a) {
    return a;
  }
  public boolean videoCall(Boolean b) {
    return b;
  }
  public String brand(String brand) {
    return brand;
  }
  public String price (String price) {
    return price;
  }
  public String getDiscountPrice(String weight) {
    return weight;
  }
  public String transaction(String c) {
    return c;
  }
}
