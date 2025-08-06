package basetest;

public class Useaccountholder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Accountholder a1=new Accountholder();
		a1.name="mano";
		a1.age=26;
		a1.gender="male";
		a1.accountnumber=4556747689842l;
		a1.monthlyincome=21000;
		a1.savingpercentage=18;
		a1.savingamount=(2000/100*18);
		
		Accountholder a2=new Accountholder();
		a2.name="savithri";
		a2.age=25;
		a2.gender="female";
		a2.accountnumber=28330485612584l;
		a2.monthlyincome=20000;
		a2.savingpercentage=20;
		a2.savingamount=(20000/100*20);
		
		
		
		System.out.println(a1.name+" "+a1.savingamount);
		System.out.println(a2.name+" "+a2.savingamount);
		
		
		
		
		
		
		
		

	}

}
