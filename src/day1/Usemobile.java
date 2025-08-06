package day1;

public class Usemobile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile a1=new Mobile();
		a1.brand="oneplus";
		a1.color="blue";
		a1.price=45000;
		a1.waterresistant=true;
		a1.modelnumber=98564254184l;
	
		Mobile a2=new Mobile();
		a2.brand="nothing";
		a2.color="aqua blue";
		a2.price=3000;
		a2.waterresistant=false;
		a2.modelnumber=24576732l;
	
		System.out.println(a1.brand+" "+a1.color+" "+a1.price+" "+a1.waterresistant);
		System.out.println(a1.modelnumber);

		System.out.println(a2.brand+" "+a2.color);
		
		System.out.println(a2.waterresistant);
		
		System.out.println(a2.modelnumber);
		
		System.out.println(a2.price);
		
		
		

	}

}
