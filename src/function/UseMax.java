package function;

class Max {
	public void getmax(String [] a) {
		String max=a[0];
		for(int i=0;i<a.length;i++) {
			if(max.length()<a[i].length()) {
				max=a[i];
			}
			
		}
		System.out.println(max);
	}
}



public class UseMax {

	public static void main(String[] args) {
		String [] b= {"variant","late","called","function"};
		Max m=new Max();
		m.getmax(b);
	}

}
