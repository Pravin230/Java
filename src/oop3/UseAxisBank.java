package oop3;

abstract class RbiBank {
	public int getInterest(int principleAmount, int interestPercentage) {
    return (principleAmount * interestPercentage) / 100;
	}

	public abstract String loanEligibility(int age);
}

class AxisBank extends RbiBank {
	public String checkLocker() {
		return "available";
	}

	public String loanEligibility(int age) {
		return "hgsfhjsd";

  }
}

public class UseAxisBank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int principleAmount = Integer.parseInt(args[0]);
		int interestPercentage = Integer.parseInt(args[1]);
		int age = Integer.parseInt(args[2]);
		AxisBank a = new AxisBank();

		System.out.println("LOCKER: " + a.checkLocker() + ", INTEREST: "
				+ a.getInterest(principleAmount, interestPercentage) + ", ELIGIBILTY: " + a.loanEligibility(age));

	}

}



abstract class SmartTelevision {
  public String autoCooling(String isDoor) {
    return isDoor;
  }
  public abstract String wifiAccess(String isPilot);
 }
class Television extends SmartTelevision {
  public String autoPilot(String isPilot) {
    return isPilot;
  }
  public String trainName(String name) {
    return name;
  }
  public int speed(int speed) {
    return speed;
  }
  public String getNetPrice(int speed,int deliveryCharge) {
    int netprice=speed+deliveryCharge;
    if(netprice>50000) {
    return "HEAVY";
  } else {
      return "BELOW 50000";
    }
  }
}