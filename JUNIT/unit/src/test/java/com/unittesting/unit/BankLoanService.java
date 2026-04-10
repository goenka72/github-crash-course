package com.unittesting.unit;

public class BankLoanService {
	
	public float calcService(float amount,float rate,float time ){
	 System.out.println("Bank Loan Service");
	 if(amount<=0||rate<=0|| time<=0)
		throw new IllegalArgumentException("Invalid Inputs"); 
		try {
			Thread.sleep(10000);
		}
		catch(Exception e) {
			e.printStackTrace();
		
	 }
	 
	 return amount*rate*time/100.0f;

	}
}

