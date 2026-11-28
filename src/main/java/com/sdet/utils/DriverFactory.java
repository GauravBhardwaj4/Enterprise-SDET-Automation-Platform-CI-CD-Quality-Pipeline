
package com.sdet.utils;

import org.openqa.selenium.WebDriver;

public final class DriverFactory {

    // Each thread maintains its own WebDriver reference
    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    // Prevent creating instances of this utility class
    private DriverFactory() {
    }

    // Retrieve the current thread's WebDriver
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Assign WebDriver to the current thread
    public static void setDriver(WebDriver instance) {
        if (instance == null) {
            throw new IllegalArgumentException(
                    "WebDriver instance cannot be null"
            );
        }

        driver.set(instance);
    }

    // Close the browser and remove the thread reference
    public static void quitDriver() {

        WebDriver currentDriver = driver.get();

        try {
            if (currentDriver != null) {
                currentDriver.quit();
            }
        } finally {
            driver.remove();
        }
    }
}
