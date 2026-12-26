package com.store.pages.product;

import com.store.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class CategoryPage extends BasePage {
    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1.heading1 .maintext")
    WebElement categoryTitle;

    public CategoryPage verifyCategoryTitle(String expectedTitle) {
        wait.until(ExpectedConditions.visibilityOf(categoryTitle));
        String actualTitle = categoryTitle.getText().trim();
        // The title is displayed in upper case by CSS, so the case is ignored
        Assert.assertTrue(actualTitle.equalsIgnoreCase(expectedTitle),
                "Expected category title '" + expectedTitle + "' but found '" + actualTitle + "'");
        return this;
    }

    // The page renders the products twice (grid view and list view), so only the grid view is used
    @FindBy(css = ".thumbnails.grid a.prdocutname")
    List<WebElement> productNameLinks;

    public ProductPage selectProductByName(String productName) {
        wait.until(ExpectedConditions.visibilityOfAllElements(productNameLinks));

        for (WebElement productLink : productNameLinks) {
            if (productLink.getText().trim().equalsIgnoreCase(productName)) {
                productLink.click();
                return new ProductPage(driver);
            }
        }

        Assert.fail("Product '" + productName + "' was not found on the category page");
        return null;
    }
}
