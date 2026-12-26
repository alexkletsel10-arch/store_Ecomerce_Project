package com.store.tests;

import com.store.pages.HomePage;
import com.store.pages.product.CategoryPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddToCartTest extends TestBase {
    @BeforeMethod
    public void precondition() {
        new HomePage(driver)
                .hoverOnApparelAndAccessoriesMenu()
                .selectShoesSubcategory()
                .verifyCategoryTitle("Shoes");
    }

    @Test
    public void addHighHeelShoesToCartTest() {
        String productName = "Womens high heel point toe stiletto sandals ankle strap court shoes";

        new CategoryPage(driver)
                .selectProductByName(productName)
                .clickOnAddToCartButton()
                .verifyShoppingCartPageTitle()
                .verifyProductInCart(productName, "1")
                .verifyHeaderCartItemsCount("1");
    }

    @Test
    public void addTwoDifferentShoesToCartTest() {
        String firstProductName = "Fiorella Purple Peep Toes";
        String secondProductName = "Ruby Shoo Womens Jada T-Bar";

        new CategoryPage(driver)
                .selectProductByName(firstProductName)
                .clickOnAddToCartButton()
                .verifyShoppingCartPageTitle();

        // After adding the first product the cart page is opened, so we go back to Shoes through the header menu
        new HomePage(driver)
                .hoverOnApparelAndAccessoriesMenu()
                .selectShoesSubcategory()
                .selectProductByName(secondProductName)
                .clickOnAddToCartButton()
                .verifyShoppingCartPageTitle()
                .verifyNumberOfProductsInCart(2)
                .verifyProductInCart(firstProductName, "1")
                .verifyProductInCart(secondProductName, "1")
                .verifyHeaderCartItemsCount("2");
    }

    @Test
    public void addProductsFromDifferentCategoriesToCartTest() {
        String tShirtName = "Casual 3/4 Sleeve Baseball T-Shirt";
        String bodyWashName = "Dove Men +Care Body Wash";

        new HomePage(driver)
                .hoverOnApparelAndAccessoriesMenu()
                .selectTShirtsSubcategory()
                .selectProductByName(tShirtName)
                .clickOnAddToCartButton();

        new HomePage(driver)
                .hoverOnMenMenu()
                .selectBodyAndShowerSubcategory()
                .selectProductByName(bodyWashName)
                .clickOnAddToCartButton()
                .verifyShoppingCartPageTitle()
                .verifyNumberOfProductsInCart(2)
                .verifyProductInCart(tShirtName, "1")
                .verifyProductInCart(bodyWashName, "1")
                .verifyHeaderCartItemsCount("2");
    }
}
