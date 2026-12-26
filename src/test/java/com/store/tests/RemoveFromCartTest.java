package com.store.tests;

import com.store.pages.HomePage;
import com.store.pages.cart.ShoppingCartPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends TestBase {
    String productName = "Eye master";

    @BeforeMethod
    public void precondition() {
        // The minimum order quantity of this product is 2, so the site adds 2 items at once
        new HomePage(driver)
                .hoverOnSkincareMenu()
                .selectEyesSubcategory()
                .selectProductByName(productName)
                .clickOnAddToCartButton()
                .verifyProductInCart(productName, "2");
    }

    @Test
    public void removeSingleProductFromCartTest() {
        new ShoppingCartPage(driver)
                .removeProductFromCart(productName)
                .verifyEmptyCartMessage()
                .verifyNumberOfProductsInCart(0)
                .verifyHeaderCartItemsCount("0")
                .verifyHeaderCartTotal("$0.00");
    }
}
