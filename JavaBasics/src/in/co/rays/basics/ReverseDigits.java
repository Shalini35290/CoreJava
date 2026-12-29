package in.co.rays.basics;

public class ReverseDigits {

	public static void main(String[] args) {
		
		int n = 1234;
		int revNo = 0;
		
		while(n > 0) {
			int remainder = n % 10;  //get the last digits one by one - remainder
			revNo = revNo * 10 + remainder;
			n = n/10;  //get quotient
		}
		System.out.println("Reverse No. : "+revNo);
		
	}
}
