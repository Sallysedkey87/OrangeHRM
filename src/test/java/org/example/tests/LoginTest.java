package org.example.tests;

import org.example.core.BaseTest;
import org.example.listeners.TestListener;
import org.example.pages.LoginPage;
import org.example.utils.TestConfig;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class})
public class LoginTest extends BaseTest {

    @Test
    public void loginHappyPath() {
        TestConfig cfg = new TestConfig();
        LoginPage login = new LoginPage(driver, cfg.baseUrl());
        login.open();
        login.enterUsername(cfg.username());
        login.enterPassword(cfg.password());
        login.clickLogin();

        boolean atDashboard = login.isAtDashboard();
        Assert.assertTrue(atDashboard, "User should be at dashboard after successful login");
    }
}
