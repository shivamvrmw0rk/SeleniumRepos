package com.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
    @FindBy(id = "user-name")
    private WebElement usernameField;
    @FindBy(id = "password")
    private WebElement passwordField;
    @FindBy(id = "login-button")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    @Step("Open Login Page: {url}")
    public LoginPage open(String url) {
        driver.get(url);
        return this;
    }
    @Step("Login with user: {username}")
    public LoginPage login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return this;
    }
    public String getCurrentUrl() {
        return super.getCurrentUrl();
    }
    public boolean isErrorDisplayed() {
        return driver.getPageSource().contains("Epic sadface");
    }
}