package function;

class Prime {
	public void isPrime(int n) {
		boolean isPrime = true;
		for (int i = 2; i < n; i++) {
			
			if (n % i == 0) {
				isPrime = false;
				
			}
		}
		if (isPrime == true) {
			System.out.println("primeNumber");
		} else {
			System.out.println("not prime Number");
		}

	}
}

public class UsePrime {
	public static void main(String[] args) {
		int number = 6;
		Prime checker = new Prime();
		checker.isPrime(number);
	}
}
