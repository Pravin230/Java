package java8;
interface Calculation1{
	public int math(int [] a);
}
class myclass{
    int findmax(int[]x) {
		int max=x[0];
		for(int i=0;i<x.length;i++) {
			if(x[i]>max) {
				max=x[i];
			}
		}
		return max;
	}
}
public class UseCalculation1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     myclass m=new myclass();
     int [] b= {12,25,47,49};
     Calculation1 max=m::findmax;
     System.out.println(max.math(b));
	}
	}
