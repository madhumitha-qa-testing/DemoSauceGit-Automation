package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {
	
	@Test
	public void VerifyCartPage() {
		
		String productadded = "Sauce Labs Bike Light";
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.Login("standard_user", "secret_sauce");
		
		 ProductsPage products = new ProductsPage(driver);

	        
	        String title = products.getPageTitle();
	        Assert.assertEquals(title, "Products");

	        
	        System.out.println("product list: ");
	        products.getAllProductList().forEach(System.out::println);
	        
	       products.addProductByName(productadded);
	       
	       Assert.assertEquals(products.getCartCount(), "1");

	        products.ClickCart();
	        
	        CartPage cartpage = new CartPage(driver);
	        String Carttittle = cartpage.VerifyCartTittle();
	        Assert.assertEquals(Carttittle, "Your Cart");
	        
	        Assert.assertTrue(cartpage.isProductonCart(productadded));
	        
	}

}
