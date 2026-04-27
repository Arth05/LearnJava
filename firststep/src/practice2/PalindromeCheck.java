package practice2;

public class PalindromeCheck {

	public void checkNumber(int num) {
		int reverse = 0;
		int temp = num;
		int digit;
		
		while(num > 0) {
			
			digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num/10;
		}
		
		if(temp == reverse) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
	}
	
	
	public static void main(String[] args) {
		
		PalindromeCheck pc = new PalindromeCheck();
		pc.checkNumber(123);
	}
}
