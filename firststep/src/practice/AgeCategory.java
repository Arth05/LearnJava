package practice;

public class AgeCategory {
	
	
	public void boy(int age) {
		
		
		if(age > 0) {
			
			
			if(age < 13) {
				System.out.println("The Boy is a Child");	
			}
			
			else if(age < 20) {
				System.out.println("The Boy is a Teenager");
			}
			
			else {
				System.out.println("The Boy is an Adult");
			}
			
		}
		
		else {
			
			System.out.println("Invalid Age");
		}
			
	}
	
	
	
	
	
	public static void main(String[] args) {
		
		AgeCategory growth = new AgeCategory();
		growth.boy(5);
			
	}
	
}
