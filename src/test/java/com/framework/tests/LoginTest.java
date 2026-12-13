package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;
import com.framework.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Valid Login Test")
    @Description("Login with valid credentials from config.properties")
    @Severity(SeverityLevel.CRITICAL)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open(ConfigReader.get("base.url"))
                .login(ConfigReader.get("valid.username"), ConfigReader.get("valid.password"));

        Assert.assertEquals(loginPage.getCurrentUrl(),
                ConfigReader.get("inventory.url"), "Login failed!");
    }

    @Test(description = "Invalid Login Test")
    @Description("Login with invalid credentials should show error")
    @Severity(SeverityLevel.NORMAL)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open(ConfigReader.get("base.url"))
                .login(ConfigReader.get("invalid.username"), ConfigReader.get("invalid.password"));

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not displayed");
    }
}