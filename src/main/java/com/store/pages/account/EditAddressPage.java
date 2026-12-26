package com.store.pages.account;

import com.store.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

// The site uses the same form to edit an address and to add a new one
public class EditAddressPage extends BasePage {
    public EditAddressPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "AddressFrm_firstname")
    WebElement firstNameField;
    @FindBy(id = "AddressFrm_lastname")
    WebElement lastNameField;
    @FindBy(id = "AddressFrm_postcode")
    WebElement zipCodeField;
    @FindBy(id = "AddressFrm_address_1")
    WebElement addressField;
    @FindBy(id = "AddressFrm_city")
    WebElement cityField;
    @FindBy(id = "AddressFrm_country_id")
    WebElement countryDropdown;
    @FindBy(id = "AddressFrm_zone_id")
    WebElement regionDropdown;

    public EditAddressPage enterFullName(String firstName, String lastName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        return this;
    }

    public EditAddressPage enterAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(addressField));
        type(addressField, address);
        return this;
    }

    public EditAddressPage enterCity(String city) {
        wait.until(ExpectedConditions.visibilityOf(cityField));
        type(cityField, city);
        return this;
    }

    public EditAddressPage enterZipCode(String zipCode) {
        wait.until(ExpectedConditions.visibilityOf(zipCodeField));
        type(zipCodeField, zipCode);
        return this;
    }

    By regionOptions = By.cssSelector("#AddressFrm_zone_id option");

    public EditAddressPage selectCountry(String country) {
        // The regions of the saved country are loaded after the page is opened.
        // We wait for them first, so they can not replace the regions of the new country later
        wait.until(ExpectedConditions.presenceOfElementLocated(regionOptions));
        new Select(countryDropdown).selectByVisibleText(country);
        return this;
    }

    public EditAddressPage selectRegion(String region) {
        // The region list is loaded again after the country is changed
        wait.until(ExpectedConditions.textToBePresentInElement(regionDropdown, region));
        new Select(regionDropdown).selectByVisibleText(region);
        return this;
    }

    @FindBy(css = "#AddressFrm button[title='Continue']")
    WebElement continueButton;

    public AddressBookPage clickOnContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton))
                .click();
        return new AddressBookPage(driver);
    }
}
