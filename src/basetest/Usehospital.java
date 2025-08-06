package basetest;

public class Usehospital {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hospital hos1=new Hospital();
		hos1.name="APOLLO";
		hos1.location="CHENNAI";
        hos1.isavail24=true;
        
        Hospital hos2=new Hospital();
        hos2.name="KAUVERY";
        hos2.location="CHENNAI";
        hos2.isavail24=true;
        
        Hospital hos3=new Hospital();
        hos3.name="SIMS";
        hos3.location="CHENNAI";
        hos3.isavail24=true;
        
        int length=hos3.name.length();
        boolean equal=hos1.name.equalsIgnoreCase(hos2.name);
        System.out.println(length);
        System.out.println(equal);
        
        
	}

}
