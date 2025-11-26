package seleniumwebdriver2;

import org.testng.annotations.*; //Importo cualquier anotación presente

public class SampleTest {
	
	@BeforeSuite
	public void beforeSuiteMethod() {
		
		//La lógica de negocio debe estar aquí
		System.out.println("Executing Before Test Suite");
		
	}
	
	@AfterSuite
	public void afterSuiteMethod() {
		System.out.println("Executing After Test Suite");
	}
}
