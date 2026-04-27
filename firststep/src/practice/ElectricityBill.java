package practice;

public class ElectricityBill {

	
	public void bill(int units) {
		
		int rates, total;
		
		if (units >= 0) {
			
			if(units <= 100) {
				System.out.println("The rate is $5 per unit");
				rates = 5;
			}
			
			else if(units <= 300) {
				System.out.println("The rate is $7 per unit");
				rates = 7;
			}
			
			else {
				System.out.println("The rate is $10 per unit");
				rates = 10;
			}
			
			total = units * rates;
			System.out.println("Total Bill = " +total);
		}
		else {
			
			System.out.println("Invalid Units");
		}
		
		
	} 
	
	
	
	
	public static void main (String[] args) {
		
		ElectricityBill amnt = new ElectricityBill();
		amnt.bill(0);
		
	}
	
	
	
}
