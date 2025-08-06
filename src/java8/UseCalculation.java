package java8;
interface Calculation{
	public int math(int a,int b);
	
}
public class UseCalculation {
public static void main(String[] args) {
    Calculation add=(x,y)->x+y;
    System.out.println(add.math(5,6));
    Calculation sub=(a,b)->a-b;
    System.out.println(sub.math(5,9));
    Calculation max=(c,d)->{
    	if(c>d) {
    		return c;
    	} else {
    		return d;
    	}
    }; 
    System.out.println(max.math(4,7));
	}
}
