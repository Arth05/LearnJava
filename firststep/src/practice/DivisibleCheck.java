package practice;

public class DivisibleCheck {

	
	public void check(int num) {
		
		if(num > 0) {
			
			if(num%3 == 0 && num%5 == 0) {
				System.out.println(num+ " is divisible by 3 and 5");
			}
			
			else {
				System.out.println(num+ " is not divisible by 3 and 5");
			}
		}
		
		else {
			System.out.println("Invalid Number");
		}
		
	}
	
	
	public static void main(String[] args) {
		
	DivisibleCheck dc = new DivisibleCheck();
	dc.check(15);
		
	} 
	
}
