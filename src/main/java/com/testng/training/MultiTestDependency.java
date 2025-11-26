package com.testng.training;

import org.testng.Assert;
import org.testng.annotations.Test;
/*IF WE ARE CREATING THE TEST SUITS IN THE REST API OR THE SELENIUM TEST CASES, 
*THEN THE TEST CASES WILL NOT BE DEPENDENT ON EACH OTHER, MAKING THIS FUNCTIONALITY NOT SO USEFUL.
*THIS IS DUE TO THE FAC THAT TEST CASES SHOULD BE WRITTEN SO THAT THEY DO NOT DEPEND ON EACH OTHER
*SO THAT YOU CAN EXECUTE THE TEST IN THE MULTITHREADING ENVIRONMENT
*If this were the case, one would NOT BE ABLE TO CONSUME RESOURCES. THEREFORE, NOT BE ABLE TO
 *EXECUTE SUCH TEST THEREFORE BOUNDING OR LIMITATING TEST EXECUTION*/
public class MultiTestDependency {
	
	@Test
	public void start() {
		System.out.println("Starting the server");
	}
	
	@Test (dependsOnMethods="start") //This is to establish dependency on the previous test
	public void init() {
		System.out.println("Initializing the data for processing");
	}
	
	@Test (dependsOnMethods="init")
	public void process() {
		Assert.assertTrue(false); //this is a failure on purpose
		System.out.println("Processing the data!");
	}
	
	@Test (dependsOnMethods={"process", "init"})
	public void stop() {
		System.out.println("Stopping the server");
	}

}
