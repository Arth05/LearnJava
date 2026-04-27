package practice2;

public class DigitCount {
     
	public void countDigits(int num) {
		
		int count = 0;
		
		while(num > 0) {
			
		count ++;
		num = num/10;
		}
		System.out.println(count);
	}
	
	public static void main(String[] args) {
		
		DigitCount dc = new DigitCount();
		dc.countDigits(100000);
		
	}
	
}
