package com.store.tests;

import com.store.pages.HomePage;
import com.store.pages.cart.ShoppingCartPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RemoveSeveralProductsFromCartTest extends TestBase {
    String skincareProductName = "Absolute Anti-Age Spot Replenishing Unifying TreatmentSPF 15";
    String fragranceProductName = "Armani Eau de Toilette Spray";

    @BeforeMethod
    public void precondition() {
        new HomePage(driver)
                .hoverOnSkincareMenu()
                .selectHandsAndNailsSubcategory()
                .selectProductByName(skincareProductName)
                .clickOnAddToCartButton();

        new HomePage(driver)
                .hoverOnFragranceMenu()
                .selectFragranceMenSubcategory()
                .selectProductByName(fragranceProductName)
                .clickOnAddToCartButton()
                .verifyProductInCart(skincareProductName, "1")
                .verifyProductInCart(fragranceProductName, "1");
    }

    @Test
    public void removeTwoProductsFromDifferentCategoriesTest() {
        new ShoppingCartPage(driver)
                .removeProductFromCart(skincareProductName)
                .removeProductFromCart(fragranceProductName)
                .verifyEmptyCartMessage()
                .verifyNumberOfProductsInCart(0)
                .verifyHeaderCartItemsCount("0")
                .verifyHeaderCartTotal("$0.00");
    }
}
