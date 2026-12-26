package com.store.pages.registrationAndLogin;

import com.store.pages.BasePage;
import com.store.pages.HomePage;
import com.store.pages.account.AccountPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public HomePage login(String email, String password) {
        fillInLoginForm(email, password);
        // The login is finished only when the My Account page is opened, so we wait for its title here
        clickOnLoginButtonOnLoginForm()
                .verifyAccountPageTitle();
        return new HomePage(driver);
    }
    @FindBy(id = "loginFrm_loginname")
    WebElement loginEmailField;
    @FindBy(id = "loginFrm_password")
    WebElement loginPasswordField;
    public LoginPage fillInLoginForm(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(loginEmailField)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(loginPasswordField)).sendKeys(password);
        return this;
    }
    @FindBy(css = "#loginFrm button[title='Login']")
    WebElement loginButton;
    public AccountPage clickOnLoginButtonOnLoginForm() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
        return new AccountPage(driver);

    }
    @FindBy(css = ".alert-error")
    WebElement loginErrorMessage;
    public LoginPage verifyLoginErrorMessage(String expectedMessage) {
        wait.until(ExpectedConditions.visibilityOf(loginErrorMessage));
        String actualMessage = loginErrorMessage.getText().trim();
        // The alert also contains the close button "×", so the text is checked with contains
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected login error '" + expectedMessage + "' but found '" + actualMessage + "'");
        return this;
    }
}
