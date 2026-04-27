package practice2;

public class LargestDigit {

	public void findLargest(int num) {
		
		int max = 0;
		int digit;
		
		while(num > 0) {
			
			digit = num % 10;
			
			max = (digit > max) ? digit : max;
			
			num = num / 10;
			
		}
		
		System.out.println("Largest digit = "+max);
	}
	
	
	
	public static void main(String[] args) {
		
		LargestDigit ld = new LargestDigit();
		ld.findLargest(152739);
	}
}
