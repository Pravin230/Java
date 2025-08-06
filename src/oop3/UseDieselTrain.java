package oop3;

abstract class ElectricTrain {
	  public Boolean autoDoorClose(Boolean isDoor) {
	    return isDoor;
	  }
	  public abstract Boolean autoPilot(Boolean isPilot);
	 }


    class DieselTrain extends ElectricTrain {
    	public Boolean autoDoorClose(Boolean isDoor) {                            
    		return isDoor;
    	}
		 public Boolean autoPilot(Boolean isPilot) {
			 return isPilot;
		 }
	  public String trainName(String name) {
	    return name;
	  }
	  public int speed(int speed) {
	    return speed;
	  }
	  public int trainNo(int trainNo) {
	    return trainNo;
	  }
	  public String getMileage(int speed,int mileage) {
	    if(speed>200) {
	    return "mileage-2";
	  } else {
	      return "mileage";
	    }
	  }
	}
    public class UseDieselTrain {                         
	  public static void main(String [] args) {
	     String name=args[0];
	    int speed=Integer.parseInt(args[1]);
	    int deliveryCharge=Integer.parseInt(args[2]);
	    String isDoor=args[3];
	     String isPilot=args[4];
	    Television a=new Television();
	    
	    System.out.println("BRAND= "+a.trainName(name)+", PRICE= "+a.speed(speed)+", NETPRICE METHOD= "+a.getNetPrice(speed,deliveryCharge)+", WIFI= "+a.autoPilot(isPilot)+", AUTOCOOLING= "+a.autoCooling(isDoor));
	  }
	}
	