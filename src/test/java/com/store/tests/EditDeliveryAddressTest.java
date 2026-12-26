package com.store.tests;

import com.store.pages.account.AccountPage;
import com.store.pages.account.AddressBookPage;
import com.store.pages.utility.DataProviders;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// The site has no "England" in the country list, so the test data uses "United Kingdom"
public class EditDeliveryAddressTest extends TestBase {
    @BeforeMethod
    public void precondition() {
        loginAsRegisteredUser();

        new AccountPage(driver)
                .clickOnAddressBookLink()
                .verifyAddressBookPageTitle();
    }

    @Test(dataProvider = "editDeliveryAddressCsv", dataProviderClass = DataProviders.class)
    public void editDeliveryAddressTest(String address, String city, String country, String region) {
        new AddressBookPage(driver)
                .clickOnEditFirstAddressButton()
                .enterAddress(address)
                .enterCity(city)
                .selectCountry(country)
                .selectRegion(region)
                .clickOnContinueButton()
                .verifySuccessMessage("Your address has been successfully updated");
    }

    @Test(dataProvider = "newDeliveryAddressCsv", dataProviderClass = DataProviders.class)
    public void addNewDeliveryAddressTest(String firstName, String lastName, String address, String city,
                                          String zipCode, String country, String region) {
        new AddressBookPage(driver)
                .clickOnNewAddressButton()
                .enterFullName(firstName, lastName)
                .enterAddress(address)
                .enterCity(city)
                .enterZipCode(zipCode)
                .selectCountry(country)
                .selectRegion(region)
                .clickOnContinueButton()
                .verifySuccessMessage("Your address has been successfully inserted");
    }
}
