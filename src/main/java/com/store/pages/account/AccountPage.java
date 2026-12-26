package com.store.pages.account;

import com.store.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.regex.Pattern;

public class AccountPage extends BasePage {
    public AccountPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//p[text()='Congratulations! Your new account has been successfully created!']")
    WebElement successMessage;
    public AccountPage verifyAccountPage() {
        Assert.assertTrue(shouldHaveText(successMessage,"Congratulations! Your new account has been successfully created!",05));
        return this;
    }
    By myAccountTitle = By.cssSelector("h1.heading1 .maintext");
    public AccountPage verifyAccountPageTitle() {
        // The login page has the same title element, so we wait for the text and not only for the element.
        // The title is displayed in upper case by CSS, so the case is ignored
        Pattern expectedTitle = Pattern.compile("^\\s*My Account\\s*$", Pattern.CASE_INSENSITIVE);
        Assert.assertTrue(wait.until(ExpectedConditions.textMatches(myAccountTitle, expectedTitle)));
        return this;
    }
    @FindBy(css = "ul.nav-dash a[href*='account/address']")
    WebElement addressBookLink;
    public AddressBookPage clickOnAddressBookLink() {
        wait.until(ExpectedConditions.elementToBeClickable(addressBookLink))
                .click();
        return new AddressBookPage(driver);
    }
}
