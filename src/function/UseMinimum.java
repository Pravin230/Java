package function;

class Minimum {

	public void getmin(int[]a)  {
		int min=a[0];
		for(int i=0;i<a.length;i++) {
			if(min>a[i]) {
				min=a[i];
			}
		}
  System.out.println(min);
	}

}

public class UseMinimum {
	public static void main(String[]args) {
     int [] b={20,78,48,93,78};
     Minimum c=new Minimum();
     c.getmin(b);
     
		
     }	
}

