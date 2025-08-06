package oop3;

public class UseElectricTrain {
	  public static void main(String [] args) {
	    String trainName=args[0];
	    int speed=Integer.parseInt(args[1]);
	    int trainNo=Integer.parseInt(args[2]);
	    Boolean autoPilot=Boolean.parseBoolean(args[3]);
	    Boolean autoDoorClose=Boolean.parseBoolean(args[4]);
	    
	    
	    DieselTrain d=new DieselTrain();
	    System.out.println(d.gettrainName(trainName));
	  }
	}



	interface ElectricTrain {
	  public boolean autoPilot(Boolean ispilot);
	  public boolean autoDoorClose(Boolean isdoor);
	}
	class DieselTrain implements ElectricTrain {
	  public boolean autoPilot(Boolean ispilot) {
	    return ispilot;
	  }
	  public boolean autoDoorClose(Boolean isdoor) {
	    return isdoor;
	  }
	  public String gettrainName(String trainName) {
	    return trainName;
	  }
	  public int getspeed(int speed) {
	    return speed;
	  }
	  public int gettrainNo(int trainNo) {
	    return trainNo;
	  }
	  public int getMileage(int speed) {
	    if(speed>200) {
	      return 6;
	    } else {
	      return 10;
	    }
	}                       
	} 