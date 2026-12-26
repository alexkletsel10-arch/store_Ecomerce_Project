package com.store.pages.product;

import com.store.pages.BasePage;
import com.store.pages.cart.ShoppingCartPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class ProductPage extends BasePage {
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1.productname .bgnone")
    WebElement productName;

    public ProductPage verifyProductName(String expectedName) {
        wait.until(ExpectedConditions.visibilityOf(productName));
        String actualName = productName.getText().trim();
        // The product name can be displayed in upper case by CSS, so the case is ignored
        Assert.assertTrue(actualName.equalsIgnoreCase(expectedName),
                "Expected product name '" + expectedName + "' but found '" + actualName + "'");
        return this;
    }

    @FindBy(css = ".productpageprice .productfilneprice")
    WebElement productPrice;

    public ProductPage verifyProductPrice(String expectedPrice) {
        wait.until(ExpectedConditions.visibilityOf(productPrice));
        Assert.assertEquals(productPrice.getText().trim(), expectedPrice, "Wrong product price");
        return this;
    }

    @FindBy(id = "product_quantity")
    WebElement quantityField;

    public ProductPage enterQuantity(String quantity) {
        wait.until(ExpectedConditions.elementToBeClickable(quantityField));
        type(quantityField, quantity);
        return this;
    }

    @FindBy(css = "ul.productpagecart a.cart")
    WebElement addToCartButton;

    public ShoppingCartPage clickOnAddToCartButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton))
                .click();
        // The site opens the cart page after adding a product, so we wait for it here
        wait.until(ExpectedConditions.urlContains("checkout/cart"));
        return new ShoppingCartPage(driver);
    }
}
