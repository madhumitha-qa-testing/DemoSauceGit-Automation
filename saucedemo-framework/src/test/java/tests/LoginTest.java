package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestDataProvider;

public class LoginTest extends BaseTest {
	
	@Test(dataProvider = "logindata",dataProviderClass = TestDataProvider.class)
	public void loginTestDataDriven(String user, String pass, boolean isValid) {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.Login(user, pass);
		if(isValid) {
			Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));//inventory
			System.out.println("Valid Login test is passed " + user);
		}
		else {
			String error = loginpage.getErrorText();
			Assert.assertTrue(error.length() > 0 , "Error message missing");
			System.out.println("Invalid login verified for: " + user);
		}
		
		
	}
	
	
	

}
