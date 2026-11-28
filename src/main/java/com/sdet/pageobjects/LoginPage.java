
package com.sdet.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    // WebDriver instance
    private final WebDriver driver;

    // Locator for Signup / Login link
    private final By signupLoginLink =
            By.linkText("Signup / Login");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Signup / Login link
    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }
}
