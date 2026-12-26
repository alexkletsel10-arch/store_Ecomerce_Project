package com.store.tests;

import com.store.pages.HomePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchProductTest extends TestBase {
    @BeforeMethod
    public void precondition() {
        loginAsRegisteredUser();
    }

    @Test
    public void searchArmaniCodeSportTest() {
        // The site searches by the exact phrase: "Armani Sport" finds nothing, "Armani Code" finds 3 products
        String searchText = "Armani Code";
        String productName = "Armani Code Sport";

        new HomePage(driver)
                .searchProduct(searchText)
                .selectProductByName(productName)
                .verifyProductName(productName)
                .verifyProductPrice("$37.50");
    }
}
