package in.co.rays.string;

public class TestStringmethods {

	public static void main(String[] args) {
		
		String str = "Hello Java Programming";
		
		System.out.println("Length : " + str.length());
		System.out.println("7th character : " + str.charAt(6));
		System.out.println("Index Of Java : " + str.indexOf("Java"));
		System.out.println("Last Position of a :" + str.lastIndexOf("a"));
		System.out.println("a is replaced by l :" + str.replace("a", "l"));
		System.out.println("Lower name : " + str.toLowerCase());
		System.out.println("Upper name : " + str.toUpperCase()) ;
		System.out.println("last name : " + str.substring(10));
	}
}
