package com.testng.training;

import org.testng.annotations.Test;

public class TestCaseGrouping {
	@Test(groups="Regression")
	public void testCaseOne() {
		System.out.println("I am in testCaseOne - And in Regression Group");
	}
	
	@Test(groups="Regression")
	public void testCaseTwo() {
		System.out.println("I am in testCaseTwo - And in Regression Group");
	}
	@Test(groups="Smoke Test")
	public void testCaseThree() {
		System.out.println("I am in testCaseThree - And in Smoke Test Group");
	}
	
	@Test(groups={"Regression", "Sanity"})
	public void testCaseFour() {
		System.out.println("I am in testCaseOne - And in Regression & Sanity Group");
	}
}
