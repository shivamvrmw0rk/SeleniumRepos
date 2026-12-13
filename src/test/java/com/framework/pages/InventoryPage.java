package com.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // ================= Locators =================
    private By backpackAddBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By bikeLightAddBtn = By.id("add-to-cart-sauce-labs-bike-light");
    private By backpackRemoveBtn = By.id("remove-sauce-labs-backpack");
    private By bikeLightRemoveBtn = By.id("remove-sauce-labs-bike-light");

    private By cartBadgeBy = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");
    private By inventoryContainer = By.id("inventory_container");
    private By inventoryItem = By.className("inventory_item");
    private By productTitle = By.className("inventory_item_name");

    // ================= Actions =================

    @Step("Check if on Inventory Page")
    public boolean isOnInventoryPage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Check inventory page is displayed")
    public boolean isInventoryDisplayed() {
        return isOnInventoryPage();
    }

    @Step("Get inventory items count")
    public int getInventoryItemsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        return driver.findElements(inventoryItem).size();
    }

    @Step("Add Backpack to cart")
    public InventoryPage addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackAddBtn)).click();
        // PROOF add succeeded - button must change to Remove
        wait.until(ExpectedConditions.visibilityOfElementLocated(backpackRemoveBtn));
        return this;
    }

    @Step("Add Bike Light to cart")
    public InventoryPage addBikeLightToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(bikeLightAddBtn)).click();
        // PROOF add succeeded - button must change to Remove
        wait.until(ExpectedConditions.visibilityOfElementLocated(bikeLightRemoveBtn));
        return this;
    }

    @Step("Remove Backpack from cart")
    public InventoryPage removeBackpackFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackRemoveBtn)).click();
        return this;
    }

    @Step("Remove Bike Light from cart")
    public InventoryPage removeBikeLightFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(bikeLightRemoveBtn)).click();
        return this;
    }

    @Step("Get cart count")
    public String getCartCount() {
        return driver.findElement(cartBadgeBy).getText();
    }

    @Step("Wait for cart count to be {expected}")
    public void waitForCartCount(String expected) {
        wait.until(d -> {
            try {
                WebElement badge = driver.findElement(cartBadgeBy);
                return badge.getText().equals(expected);
            } catch (Exception e) {
                return false;
            }
        });
    }

    @Step("Check if cart badge is displayed")
    public boolean isCartBadgeDisplayed() {
        try {
            return driver.findElement(cartBadgeBy).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Click cart icon")
    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    @Step("Get first product title")
    public String getFirstProductTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return driver.findElements(productTitle).get(0).getText();
    }
}