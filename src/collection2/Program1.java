package collection2;
import java.util.HashMap;

public class Program1 {
	
	public static void main(String[] args) {
		HashMap<Integer,String> lms=new HashMap<>();
		lms.put(1644,"ram");
		lms.put(1455, "ravi");
		lms.put(1355, "raja");
		lms.put(1645, "madhan");
		System.out.println(lms.get(1455));
		System.out.println(lms);
		lms.remove(1644);
		System.out.println(lms);
		lms.put(1544,"madhan");
		System.out.println(lms);
		System.out.println(lms.values());
		System.out.println(lms.keySet());
		lms.forEach((x,y)->System.out.println(x+" "+y));
		lms.values().forEach(x->System.out.println(x));
		lms.keySet().forEach(y->System.out.println(y+" "+lms.get(y)));
		for(String x:lms.values()) {
			System.out.println(x);
		}
		for(Integer y:lms.keySet()) {
			System.out.println(y+" "+lms.get(y));
		}
	}
public class Sample {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    int num1=Integer.parseInt(a[0]);
    int num2=Integer.parseInt(a[1]);
    int num3=Integer.parseInt(a[2]);
    
    String [] b=args[1].split(",");
    String var1=b[0];
    String var2=b[1];
    String var3=b[2];
    
    HashMap<Integer,String>phone=new HashMap<>();
    phone.put(num1,var1);
    phone.put(num2,var2);
    phone.put(num3,var3);
    phone.forEach((x,y)->
                  System.out.println(x+" "+y));
  }
}
}