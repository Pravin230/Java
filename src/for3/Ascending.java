package for3;

public class Ascending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {15,19,21,17,98,20,8};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;;
					
				}
			}
		}
		for(int x:a) {
			System.out.print(x);
		}
		

	}

}
