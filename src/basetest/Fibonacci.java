package basetest;

public class Fibonacci {
    public static void main(String[] args) {
    	int a=8;
    	int b=0;
    	int c=1,d=0;
    	for(int i=0;i<=a;i++) {
    		System.out.print(b+" ");
    		d=b+c;
    		b=c;
    		c=d;
        }
    }

{
int n = 10;
int first = 0, second = 1;

for (int i = 1; i <= n; i++) {
    System.out.print(first + " ");

    int next = first + second;
    first = second;
    second = next; }
}

}





