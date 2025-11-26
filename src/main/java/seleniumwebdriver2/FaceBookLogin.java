package seleniumwebdriver2;

import org.testng.annotations.Test;

public class FaceBookLogin {
	
	@Test
	public void loginWithValidCredential() {
		
		System.out.println("Hi, I am successfully Logged-in");	
	}
	@Test
	public void loginWithInvallidCredentials() {
		
		System.out.println("Hi, I am not able to Log-in");
	}

}
