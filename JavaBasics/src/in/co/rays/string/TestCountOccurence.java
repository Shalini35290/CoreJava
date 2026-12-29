package in.co.rays.string;

public class TestCountOccurence {
	
	public static void main(String[] args) {
		
		String str = "Programming";
		 char c = 'm';
		 
		 int count = 0;
		 
		 for(int i = 0; i <= str.length()-1; i++) {
			 
			 if(str.charAt(i) == c) {
				 count++;
				 
			 }
			 
		 }
		 System.out.println(str);
		 System.out.println(c);
		 System.out.println(count);
	}

}
