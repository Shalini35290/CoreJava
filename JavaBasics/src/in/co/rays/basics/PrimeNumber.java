package in.co.rays.basics;

public class PrimeNumber {

	public static void main(String[] args) {
		
		int n = 18;
		
		if(n <= 1) {
			System.out.println("NUMBER is not prime number");
			return;
		}
		
		boolean isPrime = true;
		for(int i =2; i<n; i++) {
			if(n%i == 0) {
				isPrime = false;
				break;
			}
		}
		
		if(isPrime) {
			System.out.println("Number is prime number");
		}else{
			System.out.println("Not a prime number");
		}
	}
}
