package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test
    public void verifyProductsPageAndAddToCart() {

        // login first
        LoginPage login = new LoginPage(driver);
        login.Login("standard_user", "secret_sauce");

        // products page actions
        ProductsPage products = new ProductsPage(driver);

        // verify page title
        String title = products.getPageTitle();
        Assert.assertEquals(title, "Products");

        
        System.out.println("product list: ");
        products.getAllProductList().forEach(System.out::println);
        
        // add item to cart
       products.addProductByName("Sauce Labs Bike Light");
       
       Assert.assertEquals(products.getCartCount(), "1");

        // click cart icon
        products.ClickCart();

        System.out.println("Products page test passed");
    }
}
