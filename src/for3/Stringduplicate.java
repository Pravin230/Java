package for3;

public class Stringduplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String a="java is a fun and java is a program";
    String [] b=a.split("");
    for(int i=0;i<b.length;i++) {
    	int count=1;
    	for(int j=i+1;j<b.length;j++) {
    		if(b[i].equals(b[j])) {
    			b[j]="#";
    			count++;
    			}
    	}
    	if(count>1&&b[i]!="#") {
    		System.out.print(b[i]+" ");
    	}
    }
	}

}
