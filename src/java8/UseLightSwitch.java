package java8;

public class UseLightSwitch implements LightSwitch {
	  public static void main(String [] args) {
	    Boolean isSwitchOn=Boolean.parseBoolean(args[0]);
	    UseLightSwitch l= new UseLightSwitch();
	    System.out.println(l.findLightIsOn(isSwitchOn));
	  }
	}

	interface LightSwitch {
	 public default String findLightIsOn(Boolean isSwitchOn) {
	    if(isSwitchOn) {
	      return "LiGHT IS ON ";
	    } else {
	      return "LIGHT IS OFF";
	    }
	  }
	}