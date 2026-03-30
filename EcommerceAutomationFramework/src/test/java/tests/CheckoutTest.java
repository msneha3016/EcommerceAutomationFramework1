package tests;   // ✅ MUST match testng.xml

import base.BaseTest;
import pages.*;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void orderTest(){

        System.out.println("Driver: " + driver); // Debug

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        CartPage cp = new CartPage(driver);
        cp.addProduct();
        cp.openCart();

        CheckoutPage ch = new CheckoutPage(driver);
        ch.completeCheckout();

        System.out.println("Order placed successfully");
    }
}