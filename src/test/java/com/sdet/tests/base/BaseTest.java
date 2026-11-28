
package com.sdet.tests.base;

import com.sdet.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        // Initialize Chrome browser
        WebDriver driver = new ChromeDriver();

        // Store WebDriver in DriverFactory
        DriverFactory.setDriver(driver);

        // Maximize browser window
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        // Close browser and clean up driver
        DriverFactory.quitDriver();
    }
}
