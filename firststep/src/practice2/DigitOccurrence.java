package practice2;

public class DigitOccurrence {

	public void countNumber(int num, int target){
		
		int count = 0;
		int digit;
		
		while(num>0) {
			
			digit = num % 10;
			count = (digit == target) ? count + 1 : count;
			
				num = num / 10;
		}
		
		System.out.println(target+ " Occurred = " +count+ " times");
		
	}
	
	public static void main(String[] args) {
		
		DigitOccurrence  dc = new DigitOccurrence();
		dc.countNumber(1333345, 3);
	}
	
	
}
