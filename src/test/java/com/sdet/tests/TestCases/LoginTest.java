
package com.sdet.tests.TestCases;

import com.sdet.pageobjects.LoginPage;
import com.sdet.tests.base.BaseTest;
import com.sdet.utils.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPageNavigation() {

        // Get WebDriver from DriverFactory
        WebDriver driver = DriverFactory.getDriver();

        // Open Automation Exercise
        driver.get("https://automationexercise.com/");

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Click Signup / Login
        loginPage.clickSignupLogin();

        // Verify navigation
        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                actualUrl.contains("/login"),
                "Failed to navigate to the Login page"
        );
    }
}
