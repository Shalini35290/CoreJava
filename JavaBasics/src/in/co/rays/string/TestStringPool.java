package in.co.rays.string;

public class TestStringPool {

	
	public static void main(String[] args) {
		
		String s1 = "Java";
		String s2 = "Java";
		
		System.out.println("String 1: " + s1);
		System.out.println("String 2: " + s2);
		
		System.out.println(s1 == s2);
		
	}
}
