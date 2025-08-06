package basetest;

public class Usepen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pen a1=new Pen();
        a1.brand="camlin";
        a1.price=10;
        a1.color="green";
        a1.tipwidth=3.01f;
       
        
        Pen b1=new Pen();
        b1.brand="reynold";
        b1.price=10;
        b1.color="teal";
        b1.tipwidth=0.05f;
        
        Pen c1=new Pen();
        c1.brand="brand";
        c1.price=20;
        c1.color="blue";
        c1.tipwidth=0.04f;
        
        float totalprice=(a1.price+b1.price+c1.price);
        float averageprice=(totalprice/3);
        System.out.println(averageprice);
        
        
        
	}

}
