package com.store.pages.cart;

import com.store.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class ShoppingCartPage extends BasePage {
    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1.heading1 .maintext")
    WebElement shoppingCartTitle;

    public ShoppingCartPage verifyShoppingCartPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(shoppingCartTitle));
        String actualTitle = shoppingCartTitle.getText().trim();
        // The title can be displayed in upper case by CSS, so the case is ignored
        Assert.assertTrue(actualTitle.equalsIgnoreCase("Shopping Cart"),
                "Expected 'Shopping Cart' page title but found '" + actualTitle + "'");
        return this;
    }

    // The header row of the cart table has only th cells, so tr[td] selects only product rows
    @FindBy(xpath = "//div[contains(@class,'cart-info') and contains(@class,'product-list')]//tr[td]")
    List<WebElement> cartProductRows;

    private WebElement findProductRow(String productName) {
        for (WebElement row : cartProductRows) {
            String rowName = row.findElement(By.cssSelector("td.align_left a")).getText().trim();
            if (rowName.equalsIgnoreCase(productName)) {
                return row;
            }
        }

        Assert.fail("Product '" + productName + "' was not found in the shopping cart");
        return null;
    }

    public ShoppingCartPage verifyProductInCart(String expectedName, String expectedQuantity) {
        WebElement productRow = findProductRow(expectedName);

        String actualQuantity = productRow.findElement(By.cssSelector("input[name^='quantity']")).getAttribute("value");
        Assert.assertEquals(actualQuantity, expectedQuantity, "Wrong quantity of the product in the cart");
        return this;
    }

    public ShoppingCartPage verifyNumberOfProductsInCart(int expectedNumber) {
        Assert.assertEquals(cartProductRows.size(), expectedNumber, "Wrong number of different products in the cart");
        return this;
    }

    @FindBy(css = "ul.topcart span.label-orange")
    WebElement headerCartItemsCounter;

    public ShoppingCartPage verifyHeaderCartItemsCount(String expectedCount) {
        wait.until(ExpectedConditions.visibilityOf(headerCartItemsCounter));
        Assert.assertEquals(headerCartItemsCounter.getText().trim(), expectedCount, "Wrong items count in the header cart");
        return this;
    }

    public ShoppingCartPage removeProductFromCart(String productName) {
        WebElement productRow = findProductRow(productName);
        productRow.findElement(By.cssSelector("a[href*='remove=']")).click();
        // The page is reloaded after the removal, so we wait until the old row disappears
        wait.until(ExpectedConditions.stalenessOf(productRow));
        return this;
    }

    @FindBy(id = "cart_update")
    WebElement updateCartButton;

    public ShoppingCartPage changeProductQuantity(String productName, String newQuantity) {
        WebElement productRow = findProductRow(productName);
        WebElement quantityField = productRow.findElement(By.cssSelector("input[name^='quantity']"));
        type(quantityField, newQuantity);
        wait.until(ExpectedConditions.elementToBeClickable(updateCartButton))
                .click();
        // The page is reloaded after the update, so we wait until the old row disappears
        wait.until(ExpectedConditions.stalenessOf(productRow));
        return this;
    }

    @FindBy(css = "div.contentpanel")
    WebElement cartContent;

    public ShoppingCartPage verifyEmptyCartMessage() {
        wait.until(ExpectedConditions.visibilityOf(cartContent));
        String actualText = cartContent.getText().trim();
        Assert.assertTrue(actualText.contains("Your shopping cart is empty!"),
                "Expected the empty cart message but found '" + actualText + "'");
        return this;
    }

    @FindBy(css = "ul.topcart span.cart_total")
    WebElement headerCartTotal;

    public ShoppingCartPage verifyHeaderCartTotal(String expectedTotal) {
        wait.until(ExpectedConditions.visibilityOf(headerCartTotal));
        Assert.assertEquals(headerCartTotal.getText().trim(), expectedTotal, "Wrong total price in the header cart");
        return this;
    }
}
