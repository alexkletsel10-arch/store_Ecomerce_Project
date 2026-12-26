package com.store.pages.account;

import com.store.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.regex.Pattern;

public class AddressBookPage extends BasePage {
    public AddressBookPage(WebDriver driver) {
        super(driver);
    }

    By addressBookTitle = By.cssSelector("h1.heading1 .maintext");

    public AddressBookPage verifyAddressBookPageTitle() {
        // The account page has the same title element, so we wait for the text and not only for the element.
        // The title can be displayed in upper case by CSS, so the case is ignored
        Pattern expectedTitle = Pattern.compile("^\\s*Address Book\\s*$", Pattern.CASE_INSENSITIVE);
        Assert.assertTrue(wait.until(ExpectedConditions.textMatches(addressBookTitle, expectedTitle)));
        return this;
    }

    // If the account has several addresses, the first one is used
    @FindBy(css = ".contentpanel .genericbox button[title='Edit']")
    WebElement firstAddressEditButton;

    public EditAddressPage clickOnEditFirstAddressButton() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddressEditButton))
                .click();
        return new EditAddressPage(driver);
    }

    @FindBy(css = ".contentpanel a[href*='account/address/insert']")
    WebElement newAddressButton;

    public EditAddressPage clickOnNewAddressButton() {
        wait.until(ExpectedConditions.elementToBeClickable(newAddressButton))
                .click();
        return new EditAddressPage(driver);
    }

    @FindBy(css = ".alert-success")
    WebElement successMessage;

    public AddressBookPage verifySuccessMessage(String expectedMessage) {
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        String actualMessage = successMessage.getText().trim();
        // The alert also contains the close button "×", so the text is checked with contains
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected message '" + expectedMessage + "' but found '" + actualMessage + "'");
        return this;
    }
}
