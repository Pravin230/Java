package for3;

public class Arraycompare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int [] num= {5,2,4,3,7,8,9};
  for(int i=0;i<num.length;i++) {
	  for(int j=i+0;j<num.length;j++) {
		  if(num[i]+num[j]==7) {
			  System.out.println(num[i]+" "+num[j]);
		  }
	  }
  }
	}

}
