package in.co.rays.basics;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		int n = 12321;
		int revNo = 0;
		int temp = n;
		
		while(temp>0) {
			int remainder = temp % 10;
			revNo = revNo * 10 + remainder;
			temp = temp / 10;
			
		}
		
		System.out.println(n);
		System.out.println(revNo);
		
		if(n == revNo) {
			System.out.println("Palindrome number");
		}
		else {
			System.out.println("Not a palindrome number");
		}
	}
}
