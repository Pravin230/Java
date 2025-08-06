package function;

class Even {
	public void getcount(String []a) {
		String count=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i].length()==0) {
				
			}
		}
		System.out.println(count);
	}
}

public class UseEven {

	public static void main(String[] args) {
		String [] b= {"done","kitty","rocket","van"};
		Even e=new Even();
		e.getcount(b);

	}

}
