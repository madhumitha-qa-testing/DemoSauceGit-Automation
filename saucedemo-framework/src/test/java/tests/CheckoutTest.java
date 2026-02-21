package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckOutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completePurchaseFlowTest() {

        // ---------- Login ----------
        LoginPage login = new LoginPage(driver);
        login.Login("standard_user", "secret_sauce");

        // ---------- Add product ----------
        ProductsPage products = new ProductsPage(driver);
        products.addProductByName("Sauce Labs Backpack");
        products.ClickCart();

        // ---------- Cart ----------
        CartPage cart = new CartPage(driver);
        cart.clickOnCheckOut();

        // ---------- Checkout ----------
        CheckOutPage checkout = new CheckOutPage(driver);
        checkout.enterUserdetails("Madhu", "QA", "600001");
        checkout.clickOnContinue();
        checkout.clickFinish();

        // ---------- Verification ----------
        String actualMsg = checkout.getSuccessMessage();
        System.out.println("Success message = " + actualMsg);

        Assert.assertEquals(actualMsg, "Thank you for your order!");

        System.out.println("Checkout flow passed ✅");
    }
}