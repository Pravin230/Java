package oop3;
interface Bike {
	public String getkrand(String brand);
}
 interface SuperBike {
	 public int getprice(int price);
 }
 class SportsBike implements Bike,SuperBike {
	 public String getkrand(String brand) {
		 return brand ;
	 }  public int getprice(int price) {
		 return price;
	 }
 }
	

public class UseBike {

	public static void main(String[] args) {
		SportsBike s=new SportsBike();
		System.out.println(s.getkrand("ASDFG")+s.getprice(456798));

	}

}
public class UseDieselTrain {
 
        String trainName = args[0];
        int speed = Integer.parseInt(args[1]);
        int trainNo = Integer.parseInt(args[2]);
        boolean isPilot = Boolean.parseBoolean(args[3]);
        boolean isDoor = Boolean.parseBoolean(args[4]);

        DieselTrain diesel = new DieselTrain(trainName, speed, trainNo);

        int mileage = diesel.getMileage(speed);
        boolean autoPilotStatus = diesel.autoPilot(isPilot);
        boolean autoDoorStatus = diesel.autoDoorClose(isDoor);

        System.out.println("TRAIN NAME: " + trainName + ", SPEED: " + speed + ", TRAIN NO: " + trainNo +
                ", MILEAGE: " + mileage + ", AUTOPILOT FUNCTION: " + autoPilotStatus +
                ", AUTOMATIC DOOR CLOSE: " + autoDoorStatus);
    }
}

interface ElectricTrain {
    public boolean autoPilot(boolean ispilot);
    public boolean autoDoorClose(boolean isdoor);
}

class DieselTrain implements ElectricTrain {
    String traineName;
    int speed;
    int trainNo;

    public DieselTrain(String traineName, int speed, int trainNo) {
        this.traineName = traineName;
        this.speed = speed;
        this.trainNo = trainNo;
    }

    public int getMileage(int speed) {
        if (speed > 200) {
            return 6;
        } else {
            return 10;
        }
    }

    public boolean autoPilot(boolean ispilot) {
        return ispilot;
    }

    public boolean autoDoorClose(boolean isdoor) {
        return isdoor;
    }
}

