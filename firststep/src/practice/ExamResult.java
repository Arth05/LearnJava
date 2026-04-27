package practice;

public class ExamResult {

	
	public void result(int marks) {
		
		if(0 < marks && marks <= 100) {
			
		   if(marks >= 75) {
			  
			   if(marks >= 90) {
				   
				   System.out.println("Distinction");
			   }
			   
			   else {
				   
				   System.out.println("First Class");
			   }
			   	   
		   }
		   else {
			   System.out.println("PASS");
		   }
			
		}
		
		else {
			System.out.println("FAIL");
		}
	}
	
	
	public static void main(String[] args) {
		
		ExamResult er = new ExamResult();
		er.result(94);
		
	}
	
}
