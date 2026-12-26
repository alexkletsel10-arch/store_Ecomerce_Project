package com.store.tests;

import Data.TestData;
import com.store.pages.HomePage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.Arrays;

public class TestBase {
    WebDriver driver;
    public Logger logger = org.slf4j.LoggerFactory.getLogger(TestBase.class);;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://automationteststore.com/");
        driver.manage().window().maximize();

    }
    public void loginAsRegisteredUser() {
        // Every test starts in a new browser, so the user is always logged out here
        new HomePage(driver)
                .clickOnMyAccountButton()
                .selectLoginButton()
                .login(TestData.LOGIN_NAME, TestData.PASSWORD);
    }

    @BeforeMethod
    public void startTest(Method method, Object[]p){
        logger.info("Start test" + method.getName() + Arrays.asList(p));
    }
    @AfterMethod
    public void stopTest(ITestResult result) {
        if (result.isSuccess()) {
            logger.info("PASSED" + result.getMethod().getMethodName());
        } else {
            logger.error("FAILED" + result.getMethod().getMethodName() + "Screenshot path: " + takeScreenShot() );
        }
        logger.info("Stop test");
        logger.info("********************************************************");

    }

    public String takeScreenShot() {
        File tmp = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File screenshot = new File("screenshots/screen-" + System.currentTimeMillis() + ".png");


        try {
            screenshot.getParentFile().mkdirs();
            Files.copy(tmp.toPath(), screenshot.toPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return screenshot.getAbsolutePath();

    }
    @AfterMethod(enabled = false)
    public void stop(){
        driver.quit();



    }
}
