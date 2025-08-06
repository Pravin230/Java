package oop3;
interface Scooter {
	public String getbrand(String brand);
}
interface Scooty extends Scooter {
	public int getprice(int price) ;
} 
interface beauty extends Scooty {
	public int getcc(int cc);
}
class Superscooty implements beauty {
	public String getbrand(String brand) {
		return brand;
	}
	public int getprice(int price) {
		return price;
	} 
	public int getcc(int cc) {
		return cc;
	}
	public String getname(String name) {
		return name;
	}
}
public class UseScooter {

	public static void main(String[] args) {
		Superscooty s=new Superscooty();
      System.out.println(s.getbrand("ASDFGHJ")+s.getprice(87655)+s.getcc(800)+s.getname("WERTYUIO"));
	}

}

public class UseTelevision {
	  public static void main(String [] args) {
	    String brand=args[0];
	    int price=Integer.parseInt(args[1]);
	    int deliveryCharge=Integer.parseInt(args[2]);
	    String access=args[3];
	    String cool=args[4];
	    
	    
	    Television d=new Television();
	    System.out.println("BRAND= "+d.gettrain(brand)+", PRICE= "+d.getspeed(price)+", NETPRICE METHOD= "+d.getNetPrice(price,deliveryCharge)+", WIFI= "+d.wifiAccess(access)+", AUTOCOOLING= "+d.autoCooling(cool));
	  }
	}



	interface SmartTelevision {
	  public String wifiAccess(String access);
	  public String autoCooling(String cool);
	}
	class Television implements SmartTelevision {
	  public String wifiAccess(String access) {
	    return access;
	  }
	  public String autocooling(String cool) {
	    return cool;
	  }
	  public String gettrain(String brand) {
	    return brand;
	  }
	  public int getspeed(int price) {
	    return price;
	  }
	  public String getNetPrice(int price,int deliveryCharge) {
	    int netprice=price+deliveryCharge;
	    if(netprice>50000) {
	      return "HEAVY";
	    } else {
	      return "BELOW 50000";
	    }
	}                       
	} public class UseCity {
		  public static void main(String [] args) {
			    String brand=args[0];
			    int price=Integer.parseInt(args[1]);
			    Boolean proccessor=Boolean.parseBoolean(args[2]);
			    Boolean touch=Boolean.parseBoolean(args[3]);
			    Boolean access=Boolean.parseBoolean(args[4]);
			    
			    
			    City d=new City();
			    System.out.println("NAME= "+d.gettrain(brand)+", POPULATION= "+d.getspeed(price)+", TOURISTPLACE= "+d.getpro(proccessor)+", TYPE= "+d.findSizeofCity(price)+", METRO= "+d.metroFacility(touch)+",AIRPORT= "+d.airportAccess(access));
			  }
			}



			interface SmartCity {
			  public boolean metroFacility(Boolean touch);
			  public boolean airportAcces(Boolean access);
			}
			class City implements SmartCity {
			  public boolean metroFacility(Boolean touch) {
			    return touch;
			  }
			  public boolean airportAcces(Boolean access) {
			    return access;
			  }
			  public String gettrain(String brand) {
			    return brand;
			  }
			  public int getspeed(int price) {
			    return price;
			  }
			  public boolean getpro(Boolean proccessor) {
			    return proccessor;
			  }
			  public String findSizeofCity(int price) {
			    if(price>10000000) {
			      return "BIG CITY";
			    } else {
			      return "SMALL CITY";
			    }
			}                       
			} 
			public class UseGpay {
				  public static void main(String [] args) {
				    String name=args[0];
				    int speed=Integer.parseInt(args[1]);
				    String proccessor=args[2];
				  String cash=args[3];
				   Boolean isDoor=Boolean.parseBoolean(args[4]);
				    Boolean isPilot=Boolean.parseBoolean(args[5]);
				    Gpay a=new Gpay();
				    
				    System.out.println("BRAND: "+a.trainName(name)+", UPICODE: "+a.speed(speed)+", BANKNAME: "+a.proccessor(proccessor)+", TRANSACTION: "+a.transaction(cash)+", VOICECALL: "+a.voiceCall(isDoor)+", VIDEOCALL: "+a.videoCall(isPilot));
				  }
				}

				interface WhatsApp {
				  public boolean voiceCall(Boolean isDoor);
				  public boolean videoCall(Boolean isPilot);
				  }
				class Gpay implements WhatsApp {
				  public boolean voiceCall(Boolean isDoor) {
				    return isDoor;
				  }
				  public boolean videoCall(Boolean isPilot) {
				    return isPilot;
				  }
				  public String trainName(String name) {
				    return name;
				  }
				  public String speed(String speed) {
				    return speed;
				  }
				  public String proccessor(String proccessor) {
				    return proccessor;
				  }
				  public String transaction(String cash) {
				   return cash;
				  }
				  
				}
				