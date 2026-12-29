package in.co.rays.basics;

public class TestSwitchCase {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		
		int choice = 4;
		
		switch (choice) {
		case 1: 
			
			System.out.println("Addition:" +(a + b));	
			break;
		
			case 2: 
				
				System.out.println("Substraction:"+( b - a));
				break;
				
			case 3:
				
				System.out.println("Multiplication:"+(a * b));
				break;
				
			case 4:
				System.out.println("Division:" +(b/a));
			
			break;
		
		default:
			System.out.println("declares null");
		}
		
	}

}
