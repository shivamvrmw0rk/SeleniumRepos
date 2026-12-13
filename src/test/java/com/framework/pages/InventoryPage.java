package com.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addBackpackBtn;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElement addBikeLightBtn;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "title")
    private WebElement pageTitle;

    public InventoryPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Add Backpack to cart")
    public InventoryPage addBackpackToCart() {
        click(addBackpackBtn);
        return this;
    }

    @Step("Add Bike Light to cart")
    public InventoryPage addBikeLightToCart() {
        click(addBikeLightBtn);
        return this;
    }

    @Step("Get cart count")
    public String getCartCount() {
        // Wait for badge to appear/update before reading it
        wait.until(ExpectedConditions.visibilityOf(cartBadge));
        return cartBadge.getText();
    }

    @Step("Open Cart")
    public InventoryPage openCart() {
        click(cartIcon);
        return this;
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public boolean isOnInventoryPage() {
        return getCurrentUrl().contains("inventory.html");
    }

    @Step("Wait for cart count to be {expected}")
    public void waitForCartCount(String expected) {
        wait.until(d -> cartBadge.getText().equals(expected));
    }

}

