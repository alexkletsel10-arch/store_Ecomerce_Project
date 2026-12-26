package com.store.tests;

import com.store.pages.HomePage;
import com.store.pages.product.CategoryPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddProductQuantityToCartTest extends TestBase {
    @BeforeMethod
    public void precondition() {
        new HomePage(driver)
                .hoverOnMenMenu()
                .selectPreShaveSubcategory()
                .verifyCategoryTitle("Pre-Shave & Shaving");
    }

    @Test
    public void addTwoShavingCreamsToCartTest() {
        String productName = "Shaving cream";
        String quantity = "2";

        new CategoryPage(driver)
                .selectProductByName(productName)
                .enterQuantity(quantity)
                .clickOnAddToCartButton()
                .verifyShoppingCartPageTitle()
                .verifyNumberOfProductsInCart(1)
                .verifyProductInCart(productName, quantity)
                .verifyHeaderCartItemsCount(quantity);
    }

    @Test
    public void changeShavingCreamQuantityInCartTest() {
        String productName = "Shaving cream";
        String newQuantity = "5";

        // One Shaving cream costs $98.00, so 5 items cost $490.00
        new CategoryPage(driver)
                .selectProductByName(productName)
                .clickOnAddToCartButton()
                .verifyProductInCart(productName, "1")
                .changeProductQuantity(productName, newQuantity)
                .verifyNumberOfProductsInCart(1)
                .verifyProductInCart(productName, newQuantity)
                .verifyHeaderCartItemsCount(newQuantity)
                .verifyHeaderCartTotal("$490.00");
    }
}
