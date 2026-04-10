package com.unittesting.unit;


import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestBankLoanService {
@Test
public void testcalcSimpleInterestAmountWithBigNumber() {
 BankLoanService service=new BankLoanService();
 float actual=service.calcService(10000000, 2, 12);
 float expected=2400000.0f;
 Assertions.assertEquals(expected,actual);
}
@Test
public void testcalcSimpleInterestAmountWithInvalidInputs() {
	 BankLoanService service=new BankLoanService();
	 
	 assertThrows(IllegalArgumentException.class,
			 ()->{
	 			service.calcService(0, 0, 0);
			 }
			 );
	}
//@Test
//public void testcalcSimpleInterestAmountWithInvalidInputs2() {
//	 BankLoanService service=new BankLoanService();
//	 
//	 Assertions.assertThrows(ArithmeticException.class,
//			 ()->{ service.calcService(0, 0, 0);
//			 
//			 } ,
//			 		"May Be Problem Shown"
//			
//			 
//			 );
//	}
@Test
public void testcalcSimpleInterestAmountWithInvalid3() {
 BankLoanService service=new BankLoanService();
 float actual=service.calcService(10000000, 2, 12);
 float expected=2400000.0f;
 Assertions.assertEquals(expected,actual,"May Be results are not matching ");
}

@Test
public void testcalcSimpleInterestAmountWithTimer() {
 BankLoanService service=new BankLoanService();
 Assertions.assertTimeout(Duration.ofMillis(20000),
		 ()->{
			 service.calcService(10000000, 2, 12);
		 }
		 
		 );
 
}
}




