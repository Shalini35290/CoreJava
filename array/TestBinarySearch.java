package in.co.rays.array;

public class TestBinarySearch {

	
	public static void main(String[] args) {
		
		int[] a = {10,20,30,40,50};
		int key = 40, low = 0, high = a.length-1, mid;
		
		for(int i = 0; i<=a.length; i++) {
			mid = (low + high) / 2;
			
			if(a[mid] == key) {
				System.out.println("Element found at position " +mid);
				break;
			} else if(key> a[mid]) {
				low = mid + 1;
				
			}else {
				high = mid - 1;
			}
		}
		
		
	}
}
