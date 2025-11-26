package com.testng.training;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {
	@Test
	public void testCaseOne() {
		SoftAssert softAssert= new SoftAssert();
		System.out.println("*** Test Case One Started ***");
		softAssert.assertEquals(5, 5, "First hard assert failed");
		System.out.println("soft assert success...");
		softAssert.assertTrue("Hello".equals("hello"), "Second hard assert failed");
		System.out.println("*** Test case one executed successfully ***");
		softAssert.assertAll();
		
	}

	@Test (priority = 1)
	public void testCaseTwo() {
		SoftAssert softAssert= new SoftAssert();
		System.out.println("*** Test Case Two Started ***");		
		softAssert.assertEquals("Hello", "Hello", "First soft assert failed");
		System.out.println("soft assert success... ");
		softAssert.assertTrue(false, "Second soft assert failed");
		System.out.println("***test case two executed successfully***");
		softAssert.assertAll();
	}
	
	@Test (priority = 2)
	public void testCaseThree() {
		SoftAssert softAssert = new SoftAssert();
		System.out.println("*** Test Case Three Started ***");
		softAssert.assertEquals(5, 5, "First hard assert failed");
		System.out.println("hard assert success ....");
		Assert.assertTrue("Hello".equals("Hello"), "Second hard assert failed");
		System.out.println("*** test case Three executed successfully ***");
	}

}
