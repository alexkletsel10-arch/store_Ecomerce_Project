package com.store.pages;

import com.store.pages.product.CategoryPage;
import com.store.pages.registrationAndLogin.LoginPage;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }
    @FindBy(linkText = "Login")
    WebElement loginLink;

    public LoginPage selectLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();

        return new LoginPage(driver);
    }
    @FindBy(css = ".ico-logout")
    WebElement logoutButton;
    public HomePage clickOnLogOutLinkIfPresent() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return this;
    }
    @FindBy(css = ".header a[href='/login']")
    List<WebElement> loginLinks;

    @FindBy(css = ".header a[href='/logout']")
    List<WebElement> logoutLinks;
    public boolean isLoginLinkPresent() {
        return loginLinks.size() > 0;
    }

    public boolean isLogoutLinkPresent() {
        return logoutLinks.size() > 0;
    }

    public HomePage clickLogOutLinkIfPresent() {
        if (isLogoutLinkPresent()) {
            logoutLinks.get(0).click();
        }
        return this;
    }
    @FindBy(xpath = "//span[text()='Account']")
    WebElement myAccount;
    public HomePage clickOnMyAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(myAccount));

        new Actions(driver)
                .moveToElement(myAccount)
                .perform();

        return this;
    }
    @FindBy(linkText = "Login")
    WebElement loginLinkInMyAccountHeader;
    public LoginPage selectLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLinkInMyAccountHeader))
                .click();
        return new LoginPage(driver);
    }
    @FindBy(css = "ul.categorymenu a[href$='path=68']")
    WebElement apparelAndAccessoriesMenu;
    @FindBy(css = "ul.categorymenu a[href$='path=68_69']")
    WebElement shoesSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=68_70']")
    WebElement tShirtsSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=58']")
    WebElement menMenu;
    @FindBy(css = "ul.categorymenu a[href$='path=58_63']")
    WebElement bodyAndShowerSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=58_61']")
    WebElement preShaveSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=43']")
    WebElement skincareMenu;
    @FindBy(css = "ul.categorymenu a[href$='path=43_47']")
    WebElement eyesSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=43_48']")
    WebElement handsAndNailsSubcategoryLink;
    @FindBy(css = "ul.categorymenu a[href$='path=49']")
    WebElement fragranceMenu;
    @FindBy(css = "ul.categorymenu a[href$='path=49_51']")
    WebElement fragranceMenSubcategoryLink;

    // Sometimes the dropdown does not open after the first hover, so the hover is repeated up to 3 times
    private void hoverOnMenuUntilDropdownOpens(WebElement menu, WebElement subcategoryLink) {
        wait.until(ExpectedConditions.visibilityOf(menu));

        for (int attempt = 1; attempt <= 3; attempt++) {
            new Actions(driver)
                    .moveToElement(menu)
                    .perform();
            try {
                new WebDriverWait(driver, Duration.ofSeconds(3))
                        .until(ExpectedConditions.visibilityOf(subcategoryLink));
                return;
            } catch (TimeoutException exception) {
                logger.info("Dropdown menu did not open, hover attempt " + attempt);
            }
        }
    }

    public HomePage hoverOnApparelAndAccessoriesMenu() {
        hoverOnMenuUntilDropdownOpens(apparelAndAccessoriesMenu, shoesSubcategoryLink);
        return this;
    }

    public HomePage hoverOnMenMenu() {
        hoverOnMenuUntilDropdownOpens(menMenu, bodyAndShowerSubcategoryLink);
        return this;
    }

    public HomePage hoverOnSkincareMenu() {
        hoverOnMenuUntilDropdownOpens(skincareMenu, eyesSubcategoryLink);
        return this;
    }

    public HomePage hoverOnFragranceMenu() {
        hoverOnMenuUntilDropdownOpens(fragranceMenu, fragranceMenSubcategoryLink);
        return this;
    }

    public CategoryPage selectShoesSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(shoesSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectTShirtsSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(tShirtsSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectBodyAndShowerSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(bodyAndShowerSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectPreShaveSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(preShaveSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectEyesSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(eyesSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectHandsAndNailsSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(handsAndNailsSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    public CategoryPage selectFragranceMenSubcategory() {
        wait.until(ExpectedConditions.elementToBeClickable(fragranceMenSubcategoryLink))
                .click();
        return new CategoryPage(driver);
    }

    @FindBy(id = "filter_keyword")
    WebElement searchField;
    @FindBy(css = "#search_form .button-in-search")
    WebElement searchButton;

    // The search results page has the same product grid as a category page, so CategoryPage is reused
    public CategoryPage searchProduct(String searchText) {
        wait.until(ExpectedConditions.elementToBeClickable(searchField));
        type(searchField, searchText);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton))
                .click();
        wait.until(ExpectedConditions.urlContains("product/search"));
        return new CategoryPage(driver);
    }
}
