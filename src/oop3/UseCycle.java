package oop3;//Hybrid IN multiple in multilevell inheritance
interface Cycle {
	public String getbrand(String brand);
	}
interface ElectricCycle {
	public int getprice(int price);
}
class PaddleCycle implements Cycle,ElectricCycle {
	public String getbrand(String brand) {
     return brand;
}
	public int getprice(int price) {
		return price;
	}
}
class Lightcycle extends PaddleCycle {
	public String getname(String name) {
		return name;
	}
}
class Weightcycle extends Lightcycle {	
}
public class UseCycle {
public static void main(String[] args) {
		Weightcycle l=new Weightcycle();
		System.out.println(l.getbrand("ASFGHK")+l.getprice(8000)+l.getname("KELL"));

}
}
interface HighVarientCar {
	  public String getSunroof(String isDoor);
	  public String getPowerWindow(String isPilot);
	  }
	class Gpay implements WhatsApp {
	  public String getSunroof(String isDoor) {
	    return isDoor;
	  }
	  public String getPowerWindow(String isPilot) {
	    return isPilot;
	  }
	  public String trainName(String name) {
	    return name;
	  }
	  public int speed(int speed) {
	    return speed;
	  }
	  public int proccessor(int tax) {
	    return tax;
	  }
	  public int taxAmounnt(int speed,int tax) {
	   return (speed*(tax/100));
	  }
	  
	}
public class UseLowVareintCar {
  public static void main(String [] args) {
    String name=args[0];
    int speed=Integer.parseInt(args[1]);
    int tax=Integer.parseInt(args[2]);
   String isDoor=args[3];
    String isPilot=args[4];
    LowVarientCar a=new LowVarientCar();
    
    System.out.println("BRAND: "+a.trainName(name)+", PRICE: "+a.speed(speed)+", TAX PERCENTAGE: "+a.proccessor(tax)+", TAX AMOUNT: "+a.taxAmount(speed,tax)+", SUNROOF: "+a.getSunroof(isDoor)+", POWER WINDOW: "+a.getPowerWindow(isPilot));
  }
}

interface HighVarientCar {
  public String getSunroof(String isDoor);
  public String getPowerWindow(String isPilot);
  }
class LowVarientCar implements HighVarientCar {
  public String getSunroof(String isDoor) {
    return isDoor;
  }
  public String getPowerWindow(String isPilot) {
    return isPilot;
  }
  public String trainName(String name) {
    return name;
  }
  public int speed(int speed) {
    return speed;
  }
  public int proccessor(int tax) {
    return tax;
  }
  public int taxAmount(int speed,int tax) {
   return  speed*(tax/100);
   
  }
  
}
public class UseFan {
  public static void main(String [] args) {
    String name=args[0];
    int speed=Integer.parseInt(args[1]);
    int tax=Integer.parseInt(args[2]);
   Boolean isDoor=Boolean.parseBoolean(args[3]);
    Boolean isPilot=Boolean.parseBoolean(args[4]);
    Fan a=new Fan();
    
    System.out.println("BRAND= "+a.trainName(name)+", PRICE= "+a.speed(speed)+", WARRANTY= "+a.proccessor(tax)+", QUALITY= "+a.findQuality(tax)+", WIFI= "+a.wifiAccess(isDoor)+", TOURCH= "+a.isTourchfacility(isPilot));
  }
}

interface SmartFan {
  public boolean wifiAccess(Boolean isDoor);
  public boolean isTourchfacility(Boolean isPilot);
  }
class Fan implements SmartFan {
  public boolean wifiAccess(Boolean isDoor) {
    return isDoor;
  }
  public boolean Tourchfacility(Boolean isPilot) {
    return isPilot;
  }
  public String trainName(String name) {
    return name;
  }
  public int speed(int speed) {
    return speed;
  }
  public int proccessor(int tax) {
    return tax;
  }
  public String findQuality(int tax) {
    if(tax>2) {
      return "HIGH QUALITY";
    } else {
     return "LOW QUALITY";
    }
}
}