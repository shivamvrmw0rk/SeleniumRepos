package com.framework.tests;

import com.framework.utils.DataProviderUtil;
import org.testng.annotations.DataProvider;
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

    @Test(dataProvider = "loginData", description = "Data-Driven Login Test")
    @Description("Login with multiple users from CSV")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginWithMultipleUsers(String username, String password, boolean shouldPass) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open(ConfigReader.get("base.url"))
                .login(username, password);

        if (shouldPass) {
            Assert.assertTrue(loginPage.getCurrentUrl().contains("inventory.html"),
                    "Login should pass for: " + username);
        } else {
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error should show for: " + username);
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return DataProviderUtil.getLoginData();
    }
}