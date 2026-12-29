package in.co.rays.basics;

public class RandomIntegerNumbers {
public static void main(String[] args) {
	//Generate 5 random integer number
	for(int i = 1; i<=5; i++) {
		int num = (int)(Math.random()*100) + 1;
		System.out.println(num);
	}
}
}
