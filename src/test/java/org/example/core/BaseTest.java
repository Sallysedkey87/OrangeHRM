package org.example.core;

import org.example.core.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browserName = System.getProperty("BROWSER", "chrome").toUpperCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("HEADLESS", "true"));

        DriverFactory.Browser browser = DriverFactory.Browser.CHROME;
        try {
            browser = DriverFactory.Browser.valueOf(browserName);
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown browser: " + browserName + ", defaulting to CHROME");
        }

        try {
            driver = DriverFactory.createInstance(browser, headless);
        } catch (Throwable t) {
            // If driver cannot be created (version mismatch, missing binary), skip the test rather than failing build
            String msg = "WebDriver start failed: " + t.getMessage() + ". Skipping tests — ensure a compatible browser is installed or set BROWSER to a working browser.";
            System.err.println(msg);
            throw new SkipException(msg);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        try {
            driver.manage().window().maximize();
        } catch (Exception ignore) {
            // some headless drivers may not support window operations
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
